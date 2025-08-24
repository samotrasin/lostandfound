package com.itstep.lostandfound.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "returned_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReturnedItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "returned_date")
    private String returnedDate;

    @Column(name = "created_date")
    private String createdDate;

    @Column(name = "updated_date")
    private String updatedDate;

    private String location;

    private String category;

    // Original owner (who lost the item)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", referencedColumnName = "id")
    private User owner;

    // Person who found and returned the item
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finder_id", referencedColumnName = "id")
    private User finder;

    // Reference to the original lost item
    @Column(name = "original_lost_item_id")
    private Long originalLostItemId;

    // Reference to the original found item
    @Column(name = "original_found_item_id")
    private Long originalFoundItemId;

    @PrePersist
    protected void onCreate() {
        createdDate = java.time.LocalDateTime.now().toString();
        updatedDate = createdDate;
        returnedDate = java.time.LocalDateTime.now().toString();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedDate = java.time.LocalDateTime.now().toString();
    }
}
