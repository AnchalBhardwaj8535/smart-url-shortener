
package com.smarturl.smarturl.repository;

import com.smarturl.smarturl.entity.Url;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;

import java.util.Optional;
import java.util.List;

@Repository
public interface UrlRepository extends JpaRepository<Url, Long> {

    Optional<Url> findByShortCode(String shortCode);
    Optional<Url> findFirstByOriginalUrlOrderByIdDesc(String originalUrl);

    boolean existsByShortCode(String shortCode);

    List<Url> findAllByOrderByClickCountDesc(Pageable pageable);
    

}

