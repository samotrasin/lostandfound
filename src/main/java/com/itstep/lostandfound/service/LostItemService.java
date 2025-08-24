package com.itstep.lostandfound.service;

import com.itstep.lostandfound.dto.LostItemDto;
import com.itstep.lostandfound.entity.LostItem;
import com.itstep.lostandfound.entity.User;
import com.itstep.lostandfound.repository.LostItemRepository;
import com.itstep.lostandfound.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LostItemService {

    private final LostItemRepository lostItemRepository;
    private final UserRepository userRepository;

    public List<LostItemDto> getAllLostItems() {
        return lostItemRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public Optional<LostItemDto> getLostItemById(Long id) {
        return lostItemRepository.findById(id)
                .map(this::convertToDto);
    }

    public List<LostItemDto> getLostItemsByUserId(Long userId) {
        return lostItemRepository.findByUserId(userId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<LostItemDto> searchLostItemsByTitle(String title) {
        return lostItemRepository.findByTitleContaining(title).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<LostItemDto> searchLostItemsByLocation(String location) {
        return lostItemRepository.findByLocationContaining(location).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public List<LostItemDto> getLostItemsByCategory(String category) {
        return lostItemRepository.findByCategory(category).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public LostItemDto createLostItem(LostItemDto lostItemDto) {
        LostItem lostItem = convertToEntity(lostItemDto);
        LostItem savedLostItem = lostItemRepository.save(lostItem);
        return convertToDto(savedLostItem);
    }

    public Optional<LostItemDto> updateLostItem(Long id, LostItemDto lostItemDto) {
        return lostItemRepository.findById(id)
                .map(existingLostItem -> {
                    updateEntityFromDto(existingLostItem, lostItemDto);
                    LostItem savedLostItem = lostItemRepository.save(existingLostItem);
                    return convertToDto(savedLostItem);
                });
    }

    public boolean deleteLostItem(Long id) {
        if (lostItemRepository.existsById(id)) {
            lostItemRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private LostItemDto convertToDto(LostItem lostItem) {
        LostItemDto dto = new LostItemDto();
        dto.setId(lostItem.getId());
        dto.setTitle(lostItem.getTitle());
        dto.setDescription(lostItem.getDescription());
        dto.setImageUrl(lostItem.getImageUrl());
        dto.setLostDate(lostItem.getLostDate());
        dto.setCreatedDate(lostItem.getCreatedDate());
        dto.setUpdatedDate(lostItem.getUpdatedDate());
        dto.setLocation(lostItem.getLocation());
        dto.setCategory(lostItem.getCategory());

        if (lostItem.getUser() != null) {
            dto.setUserId(lostItem.getUser().getId());
            dto.setUserName(lostItem.getUser().getName());
            dto.setUserEmail(lostItem.getUser().getEmail());
        }

        return dto;
    }

    private LostItem convertToEntity(LostItemDto dto) {
        LostItem lostItem = new LostItem();
        updateEntityFromDto(lostItem, dto);
        return lostItem;
    }

    private void updateEntityFromDto(LostItem lostItem, LostItemDto dto) {
        lostItem.setTitle(dto.getTitle());
        lostItem.setDescription(dto.getDescription());
        lostItem.setImageUrl(dto.getImageUrl());
        lostItem.setLostDate(dto.getLostDate());
        lostItem.setLocation(dto.getLocation());
        lostItem.setCategory(dto.getCategory());

        if (dto.getUserId() != null) {
            User user = userRepository.findById(dto.getUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));
            lostItem.setUser(user);
        }
    }
}
