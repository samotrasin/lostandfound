package com.itstep.lostandfound.controller;

import com.itstep.lostandfound.dto.FoundItemDto;
import com.itstep.lostandfound.service.FoundItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/found-items")
@RequiredArgsConstructor
public class FoundItemController {

    private final FoundItemService foundItemService;

    @GetMapping
    public ResponseEntity<List<FoundItemDto>> getAllFoundItems() {
        List<FoundItemDto> foundItems = foundItemService.getAllFoundItems();
        return ResponseEntity.ok(foundItems);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoundItemDto> getFoundItemById(@PathVariable Long id) {
        return foundItemService.getFoundItemById(id)
                .map(foundItem -> ResponseEntity.ok(foundItem))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FoundItemDto>> getFoundItemsByUserId(@PathVariable Long userId) {
        List<FoundItemDto> foundItems = foundItemService.getFoundItemsByUserId(userId);
        return ResponseEntity.ok(foundItems);
    }

    @GetMapping("/search/title")
    public ResponseEntity<List<FoundItemDto>> searchFoundItemsByTitle(@RequestParam String title) {
        List<FoundItemDto> foundItems = foundItemService.searchFoundItemsByTitle(title);
        return ResponseEntity.ok(foundItems);
    }

    @GetMapping("/search/location")
    public ResponseEntity<List<FoundItemDto>> searchFoundItemsByLocation(@RequestParam String location) {
        List<FoundItemDto> foundItems = foundItemService.searchFoundItemsByLocation(location);
        return ResponseEntity.ok(foundItems);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<FoundItemDto>> getFoundItemsByCategory(@PathVariable String category) {
        List<FoundItemDto> foundItems = foundItemService.getFoundItemsByCategory(category);
        return ResponseEntity.ok(foundItems);
    }

    @PostMapping
    public ResponseEntity<FoundItemDto> createFoundItem(@Valid @RequestBody FoundItemDto foundItemDto) {
        FoundItemDto createdFoundItem = foundItemService.createFoundItem(foundItemDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFoundItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoundItemDto> updateFoundItem(@PathVariable Long id,
            @Valid @RequestBody FoundItemDto foundItemDto) {
        return foundItemService.updateFoundItem(id, foundItemDto)
                .map(updatedFoundItem -> ResponseEntity.ok(updatedFoundItem))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFoundItem(@PathVariable Long id) {
        if (foundItemService.deleteFoundItem(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
