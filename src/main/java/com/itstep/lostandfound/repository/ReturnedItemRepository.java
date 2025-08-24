package com.itstep.lostandfound.repository;

import com.itstep.lostandfound.entity.ReturnedItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReturnedItemRepository extends JpaRepository<ReturnedItem, Long> {

    List<ReturnedItem> findByOwnerId(Long ownerId);

    List<ReturnedItem> findByFinderId(Long finderId);

    @Query("SELECT r FROM ReturnedItem r WHERE r.title LIKE %:title%")
    List<ReturnedItem> findByTitleContaining(@Param("title") String title);

    @Query("SELECT r FROM ReturnedItem r WHERE r.location LIKE %:location%")
    List<ReturnedItem> findByLocationContaining(@Param("location") String location);

    List<ReturnedItem> findByCategory(String category);

    List<ReturnedItem> findByOriginalLostItemId(Long originalLostItemId);

    List<ReturnedItem> findByOriginalFoundItemId(Long originalFoundItemId);
}
