package com.itstep.lostandfound.repository;

import com.itstep.lostandfound.entity.LostItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LostItemRepository extends JpaRepository<LostItem, Long> {

    List<LostItem> findByUserId(Long userId);

    @Query("SELECT l FROM LostItem l WHERE l.title LIKE %:title%")
    List<LostItem> findByTitleContaining(@Param("title") String title);

    @Query("SELECT l FROM LostItem l WHERE l.location LIKE %:location%")
    List<LostItem> findByLocationContaining(@Param("location") String location);

    List<LostItem> findByCategory(String category);
}
