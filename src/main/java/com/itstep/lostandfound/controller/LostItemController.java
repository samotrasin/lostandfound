package com.itstep.lostandfound.controller;

import com.itstep.lostandfound.dto.LostItemDto;
import com.itstep.lostandfound.service.LostItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/lost-items")
@RequiredArgsConstructor
public class LostItemController {

    private final LostItemService lostItemService;

    @GetMapping
    public ResponseEntity<List<LostItemDto>> getAllLostItems() {
        List<LostItemDto> lostItems = lostItemService.getAllLostItems();
        return ResponseEntity.ok(lostItems);
    }

    @GetMapping("/{id}")
    public ResponseEntity<LostItemDto> getLostItemById(@PathVariable Long id) {
        return lostItemService.getLostItemById(id)
                .map(lostItem -> ResponseEntity.ok(lostItem))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<LostItemDto>> getLostItemsByUserId(@PathVariable Long userId) {
        List<LostItemDto> lostItems = lostItemService.getLostItemsByUserId(userId);
        return ResponseEntity.ok(lostItems);
    }

    @GetMapping("/search/title")
    public ResponseEntity<List<LostItemDto>> searchLostItemsByTitle(@RequestParam String title) {
        List<LostItemDto> lostItems = lostItemService.searchLostItemsByTitle(title);
        return ResponseEntity.ok(lostItems);
    }

    @GetMapping("/search/location")
    public ResponseEntity<List<LostItemDto>> searchLostItemsByLocation(@RequestParam String location) {
        List<LostItemDto> lostItems = lostItemService.searchLostItemsByLocation(location);
        return ResponseEntity.ok(lostItems);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<LostItemDto>> getLostItemsByCategory(@PathVariable String category) {
        List<LostItemDto> lostItems = lostItemService.getLostItemsByCategory(category);
        return ResponseEntity.ok(lostItems);
    }

    @PostMapping
    public ResponseEntity<LostItemDto> createLostItem(@Valid @RequestBody LostItemDto lostItemDto) {
        LostItemDto createdLostItem = lostItemService.createLostItem(lostItemDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdLostItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LostItemDto> updateLostItem(@PathVariable Long id,
            @Valid @RequestBody LostItemDto lostItemDto) {
        return lostItemService.updateLostItem(id, lostItemDto)
                .map(updatedLostItem -> ResponseEntity.ok(updatedLostItem))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLostItem(@PathVariable Long id) {
        if (lostItemService.deleteLostItem(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
