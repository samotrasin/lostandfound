package com.itstep.lostandfound.controller;

import com.itstep.lostandfound.dto.ReturnedItemDto;
import com.itstep.lostandfound.service.ReturnedItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/returned-items")
@RequiredArgsConstructor
public class ReturnedItemController {

    private final ReturnedItemService returnedItemService;

    @GetMapping
    public ResponseEntity<List<ReturnedItemDto>> getAllReturnedItems() {
        List<ReturnedItemDto> returnedItems = returnedItemService.getAllReturnedItems();
        return ResponseEntity.ok(returnedItems);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReturnedItemDto> getReturnedItemById(@PathVariable Long id) {
        return returnedItemService.getReturnedItemById(id)
                .map(returnedItem -> ResponseEntity.ok(returnedItem))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<ReturnedItemDto>> getReturnedItemsByOwnerId(@PathVariable Long ownerId) {
        List<ReturnedItemDto> returnedItems = returnedItemService.getReturnedItemsByOwnerId(ownerId);
        return ResponseEntity.ok(returnedItems);
    }

    @GetMapping("/finder/{finderId}")
    public ResponseEntity<List<ReturnedItemDto>> getReturnedItemsByFinderId(@PathVariable Long finderId) {
        List<ReturnedItemDto> returnedItems = returnedItemService.getReturnedItemsByFinderId(finderId);
        return ResponseEntity.ok(returnedItems);
    }

    @GetMapping("/search/title")
    public ResponseEntity<List<ReturnedItemDto>> searchReturnedItemsByTitle(@RequestParam String title) {
        List<ReturnedItemDto> returnedItems = returnedItemService.searchReturnedItemsByTitle(title);
        return ResponseEntity.ok(returnedItems);
    }

    @GetMapping("/search/location")
    public ResponseEntity<List<ReturnedItemDto>> searchReturnedItemsByLocation(@RequestParam String location) {
        List<ReturnedItemDto> returnedItems = returnedItemService.searchReturnedItemsByLocation(location);
        return ResponseEntity.ok(returnedItems);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<ReturnedItemDto>> getReturnedItemsByCategory(@PathVariable String category) {
        List<ReturnedItemDto> returnedItems = returnedItemService.getReturnedItemsByCategory(category);
        return ResponseEntity.ok(returnedItems);
    }

    @PostMapping
    public ResponseEntity<ReturnedItemDto> createReturnedItem(@Valid @RequestBody ReturnedItemDto returnedItemDto) {
        ReturnedItemDto createdReturnedItem = returnedItemService.createReturnedItem(returnedItemDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdReturnedItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReturnedItemDto> updateReturnedItem(@PathVariable Long id,
            @Valid @RequestBody ReturnedItemDto returnedItemDto) {
        return returnedItemService.updateReturnedItem(id, returnedItemDto)
                .map(updatedReturnedItem -> ResponseEntity.ok(updatedReturnedItem))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReturnedItem(@PathVariable Long id) {
        if (returnedItemService.deleteReturnedItem(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
