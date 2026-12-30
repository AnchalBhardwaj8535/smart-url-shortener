
async function shortenUrl() {

    const originalUrl = document.getElementById("originalUrl").value.trim();
    const customCode = document.getElementById("customCode").value.trim();

    const shortenBtn = document.getElementById("shortenBtn");
    const resultBox = document.getElementById("resultBox");
    const errorMessage = document.getElementById("errorMessage");

    // Reset previous messages
    errorMessage.textContent = "";
    resultBox.classList.add("hidden");

    // Check empty input
    if (!originalUrl) {
        errorMessage.textContent = "Please enter a URL.";
        return;
    }

    // Validate URL
    try {
        const url = new URL(originalUrl);

        if (url.protocol !== "http:" && url.protocol !== "https:") {
            errorMessage.textContent = "Please enter a valid HTTP or HTTPS URL.";
            return;
        }

    } catch (error) {
        errorMessage.textContent = "Please enter a valid URL.";
        return;
    }

    // Validate custom alias
    if (customCode && !/^[a-zA-Z0-9_-]{3,20}$/.test(customCode)) {
        errorMessage.textContent =
            "Custom alias must be 3-20 characters and contain only letters, numbers, hyphens or underscores.";
        return;
    }

    // Disable button while processing
    shortenBtn.disabled = true;
    shortenBtn.textContent = "Shortening...";

    try {

        const response = await fetch("/api/urls", {
            method: "POST",

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify({
                originalUrl: originalUrl,
                customCode: customCode
            })
        });

        if (!response.ok) {
            const message = await response.text();
            throw new Error(message || "Unable to shorten URL.");
        }

        const data = await response.json();

        // Display shortened URL
        document.getElementById("shortUrl").value = data.shortUrl;

        resultBox.classList.remove("hidden");

        // Refresh History and Dashboard
        loadHistory();
        loadStatistics();

    } catch (error) {

        errorMessage.textContent =
            error.message || "Something went wrong. Please try again.";

    } finally {

        shortenBtn.disabled = false;
        shortenBtn.textContent = "Shorten URL";

    }
}


// Copy shortened URL
async function copyUrl() {

    const shortUrl = document.getElementById("shortUrl").value;
    const copyBtn = document.getElementById("copyBtn");

    try {

        await navigator.clipboard.writeText(shortUrl);

        copyBtn.textContent = "Copied!";

        setTimeout(() => {
            copyBtn.textContent = "Copy";
        }, 2000);

    } catch (error) {

        document.getElementById("shortUrl").select();

        document.execCommand("copy");

        copyBtn.textContent = "Copied!";

        setTimeout(() => {
            copyBtn.textContent = "Copy";
        }, 2000);

    }
}


// Load URL History from Backend
async function loadHistory() {

    const historyBody = document.getElementById("historyBody");

    historyBody.innerHTML = `
        <tr>
            <td colspan="4">Loading history...</td>
        </tr>
    `;

    try {

        const response = await fetch("/api/urls");

        if (!response.ok) {
            throw new Error("Unable to load URL history.");
        }

        const urls = await response.json();

        if (urls.length === 0) {
            historyBody.innerHTML = `
                <tr>
                    <td colspan="4">No URLs created yet.</td>
                </tr>
            `;
            return;
        }

        historyBody.innerHTML = "";

        urls.forEach(url => {

            const shortUrl = window.location.origin + "/" + url.shortCode;

            const row = document.createElement("tr");

            const originalCell = document.createElement("td");
            const originalLink = document.createElement("a");
            originalLink.href = url.originalUrl;
            originalLink.textContent = url.originalUrl;
            originalLink.target = "_blank";
            originalLink.rel = "noopener noreferrer";
            originalCell.appendChild(originalLink);

            const shortCell = document.createElement("td");
            const shortLink = document.createElement("a");
            shortLink.href = shortUrl;
            shortLink.textContent = url.shortCode;
            shortLink.target = "_blank";
            shortLink.rel = "noopener noreferrer";
            shortCell.appendChild(shortLink);

            const clicksCell = document.createElement("td");
            clicksCell.textContent = url.clickCount;

            const dateCell = document.createElement("td");
            dateCell.textContent = url.createdAt
                ? new Date(url.createdAt).toLocaleString()
                : "N/A";

            row.appendChild(originalCell);
            row.appendChild(shortCell);
            row.appendChild(clicksCell);
            row.appendChild(dateCell);

            historyBody.appendChild(row);

        });

    } catch (error) {

        historyBody.innerHTML = `
            <tr>
                <td colspan="4">Failed to load URL history.</td>
            </tr>
        `;

        console.error(error);
    }
}


// Load Dashboard Statistics
async function loadStatistics() {

    try {

        const response = await fetch("/api/urls/stats");

        if (!response.ok) {
            throw new Error("Unable to load statistics.");
        }

        const stats = await response.json();

        document.getElementById("totalUrls").textContent =
            stats.totalUrls;

        document.getElementById("totalClicks").textContent =
            stats.totalClicks;

        document.getElementById("mostClickedCount").textContent =
            stats.mostClickedCount + " clicks";

        document.getElementById("mostClickedUrl").textContent =
            stats.mostClickedUrl;

    } catch (error) {

        console.error("Statistics Error:", error);

    }
}


// Load History and Statistics when website opens
document.addEventListener("DOMContentLoaded", () => {
    loadHistory();
    loadStatistics();
});
