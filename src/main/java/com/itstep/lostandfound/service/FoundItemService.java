package com.itstep.lostandfound.service;

import com.itstep.lostandfound.dto.FoundItemDto;
import com.itstep.lostandfound.entity.FoundItem;
import com.itstep.lostandfound.entity.User;
import com.itstep.lostandfound.repository.FoundItemRepository;
import com.itstep.lostandfound.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FoundItemService {

    private final FoundItemRepository foundItemRepository;
    private final UserRepository userRepository;

    public List<FoundItemDto> getAllFoundItems() {
        return foundItemRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<FoundItemDto> getFoundItemById(Long id) {
        return foundItemRepository.findById(id)
                .map(this::convertToDto);
    }

    public List<FoundItemDto> getFoundItemsByUserId(Long userId) {
        return foundItemRepository.findByUserId(userId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<FoundItemDto> searchFoundItemsByTitle(String title) {
        return foundItemRepository.findByTitleContaining(title).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<FoundItemDto> searchFoundItemsByLocation(String location) {
        return foundItemRepository.findByLocationContaining(location).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<FoundItemDto> getFoundItemsByCategory(String category) {
        return foundItemRepository.findByCategory(category).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public FoundItemDto createFoundItem(FoundItemDto foundItemDto) {
        FoundItem foundItem = convertToEntity(foundItemDto);
        FoundItem savedFoundItem = foundItemRepository.save(foundItem);
        return convertToDto(savedFoundItem);
    }

    public Optional<FoundItemDto> updateFoundItem(Long id, FoundItemDto foundItemDto) {
        return foundItemRepository.findById(id)
                .map(existingFoundItem -> {
                    updateEntityFromDto(existingFoundItem, foundItemDto);
                    FoundItem savedFoundItem = foundItemRepository.save(existingFoundItem);
                    return convertToDto(savedFoundItem);
                });
    }

    public boolean deleteFoundItem(Long id) {
        if (foundItemRepository.existsById(id)) {
            foundItemRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private FoundItemDto convertToDto(FoundItem foundItem) {
        FoundItemDto dto = new FoundItemDto();
        dto.setId(foundItem.getId());
        dto.setTitle(foundItem.getTitle());
        dto.setDescription(foundItem.getDescription());
        dto.setImageUrl(foundItem.getImageUrl());
        dto.setFoundDate(foundItem.getFoundDate());
        dto.setCreatedDate(foundItem.getCreatedDate());
        dto.setUpdatedDate(foundItem.getUpdatedDate());
        dto.setLocation(foundItem.getLocation());
        dto.setCategory(foundItem.getCategory());

        if (foundItem.getUser() != null) {
            dto.setUserId(foundItem.getUser().getId());
            dto.setUserName(foundItem.getUser().getName());
            dto.setUserEmail(foundItem.getUser().getEmail());
        }

        return dto;
    }

    private FoundItem convertToEntity(FoundItemDto dto) {
        FoundItem foundItem = new FoundItem();
        updateEntityFromDto(foundItem, dto);
        return foundItem;
    }

    private void updateEntityFromDto(FoundItem foundItem, FoundItemDto dto) {
        foundItem.setTitle(dto.getTitle());
        foundItem.setDescription(dto.getDescription());
        foundItem.setImageUrl(dto.getImageUrl());
        foundItem.setFoundDate(dto.getFoundDate());
        foundItem.setLocation(dto.getLocation());
        foundItem.setCategory(dto.getCategory());

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));
            foundItem.setUser(user);
        }
    }
}
