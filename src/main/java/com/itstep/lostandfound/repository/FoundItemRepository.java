package com.itstep.lostandfound.repository;

import com.itstep.lostandfound.entity.FoundItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FoundItemRepository extends JpaRepository<FoundItem, Long> {

    List<FoundItem> findByUserId(Long userId);

    @Query("SELECT f FROM FoundItem f WHERE f.title LIKE %:title%")
    List<FoundItem> findByTitleContaining(@Param("title") String title);

    @Query("SELECT f FROM FoundItem f WHERE f.location LIKE %:location%")
    List<FoundItem> findByLocationContaining(@Param("location") String location);

    List<FoundItem> findByCategory(String category);
}
