package com.itstep.lostandfound.service;

import com.itstep.lostandfound.dto.ReturnedItemDto;
import com.itstep.lostandfound.entity.ReturnedItem;
import com.itstep.lostandfound.entity.User;
import com.itstep.lostandfound.repository.ReturnedItemRepository;
import com.itstep.lostandfound.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReturnedItemService {

    private final ReturnedItemRepository returnedItemRepository;
    private final UserRepository userRepository;

    public List<ReturnedItemDto> getAllReturnedItems() {
        return returnedItemRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<ReturnedItemDto> getReturnedItemById(Long id) {
        return returnedItemRepository.findById(id)
                .map(this::convertToDto);
    }

    public List<ReturnedItemDto> getReturnedItemsByOwnerId(Long ownerId) {
        return returnedItemRepository.findByOwnerId(ownerId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ReturnedItemDto> getReturnedItemsByFinderId(Long finderId) {
        return returnedItemRepository.findByFinderId(finderId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ReturnedItemDto> searchReturnedItemsByTitle(String title) {
        return returnedItemRepository.findByTitleContaining(title).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ReturnedItemDto> searchReturnedItemsByLocation(String location) {
        return returnedItemRepository.findByLocationContaining(location).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<ReturnedItemDto> getReturnedItemsByCategory(String category) {
        return returnedItemRepository.findByCategory(category).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public ReturnedItemDto createReturnedItem(ReturnedItemDto returnedItemDto) {
        ReturnedItem returnedItem = convertToEntity(returnedItemDto);
        ReturnedItem savedReturnedItem = returnedItemRepository.save(returnedItem);
        return convertToDto(savedReturnedItem);
    }

    public Optional<ReturnedItemDto> updateReturnedItem(Long id, ReturnedItemDto returnedItemDto) {
        return returnedItemRepository.findById(id)
                .map(existingReturnedItem -> {
                    updateEntityFromDto(existingReturnedItem, returnedItemDto);
                    ReturnedItem savedReturnedItem = returnedItemRepository.save(existingReturnedItem);
                    return convertToDto(savedReturnedItem);
                });
    }

    public boolean deleteReturnedItem(Long id) {
        if (returnedItemRepository.existsById(id)) {
            returnedItemRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private ReturnedItemDto convertToDto(ReturnedItem returnedItem) {
        ReturnedItemDto dto = new ReturnedItemDto();
        dto.setId(returnedItem.getId());
        dto.setTitle(returnedItem.getTitle());
        dto.setDescription(returnedItem.getDescription());
        dto.setImageUrl(returnedItem.getImageUrl());
        dto.setReturnedDate(returnedItem.getReturnedDate());
        dto.setCreatedDate(returnedItem.getCreatedDate());
        dto.setUpdatedDate(returnedItem.getUpdatedDate());
        dto.setLocation(returnedItem.getLocation());
        dto.setCategory(returnedItem.getCategory());
        dto.setOriginalLostItemId(returnedItem.getOriginalLostItemId());
        dto.setOriginalFoundItemId(returnedItem.getOriginalFoundItemId());

        if (returnedItem.getOwner() != null) {
            dto.setOwnerId(returnedItem.getOwner().getId());
            dto.setOwnerName(returnedItem.getOwner().getName());
            dto.setOwnerEmail(returnedItem.getOwner().getEmail());
        }

        if (returnedItem.getFinder() != null) {
            dto.setFinderId(returnedItem.getFinder().getId());
            dto.setFinderName(returnedItem.getFinder().getName());
            dto.setFinderEmail(returnedItem.getFinder().getEmail());
        }

        return dto;
    }

    private ReturnedItem convertToEntity(ReturnedItemDto dto) {
        ReturnedItem returnedItem = new ReturnedItem();
        updateEntityFromDto(returnedItem, dto);
        return returnedItem;
    }

    private void updateEntityFromDto(ReturnedItem returnedItem, ReturnedItemDto dto) {
        returnedItem.setTitle(dto.getTitle());
        returnedItem.setDescription(dto.getDescription());
        returnedItem.setImageUrl(dto.getImageUrl());
        returnedItem.setReturnedDate(dto.getReturnedDate());
        returnedItem.setLocation(dto.getLocation());
        returnedItem.setCategory(dto.getCategory());
        returnedItem.setOriginalLostItemId(dto.getOriginalLostItemId());
        returnedItem.setOriginalFoundItemId(dto.getOriginalFoundItemId());

        if (dto.getOwnerId() != null) {
            User owner = userRepository.findById(dto.getOwnerId())
                    .orElseThrow(() -> new RuntimeException("Owner not found with id: " + dto.getOwnerId()));
            returnedItem.setOwner(owner);
        }

        if (dto.getFinderId() != null) {
            User finder = userRepository.findById(dto.getFinderId())
                    .orElseThrow(() -> new RuntimeException("Finder not found with id: " + dto.getFinderId()));
            returnedItem.setFinder(finder);
        }
    }
}
