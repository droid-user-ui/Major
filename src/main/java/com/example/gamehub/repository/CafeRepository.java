package com.example.gamehub.repository;

import com.example.gamehub.domain.Cafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CafeRepository extends JpaRepository<Cafe, Long> {

    @Query("SELECT c FROM Cafe c WHERE " +
            "(:name IS NULL OR c.name LIKE %:name%) AND " +
            "(:location IS NULL OR c.location LIKE %:location%)")
    List<Cafe> findByNameAndLocation(@Param("name") String name, @Param("location") String location);
}
