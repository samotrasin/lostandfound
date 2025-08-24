package com.itstep.lostandfound.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReturnedItemDto {
    private Long id;

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    private String imageUrl;
    private String returnedDate;
    private String createdDate;
    private String updatedDate;
    private String location;
    private String category;

    @NotNull(message = "Owner ID is required")
    private Long ownerId;

    @NotNull(message = "Finder ID is required")
    private Long finderId;

    private Long originalLostItemId;
    private Long originalFoundItemId;

    private String ownerName;
    private String ownerEmail;
    private String finderName;
    private String finderEmail;
}
