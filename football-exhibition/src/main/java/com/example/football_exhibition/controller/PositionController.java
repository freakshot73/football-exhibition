package com.example.football_exhibition.controller;

import com.example.football_exhibition.dto.PagedResponse;
import com.example.football_exhibition.dto.PositionDTO;
import com.example.football_exhibition.dto.PositionRequest;
import com.example.football_exhibition.service.PositionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/positions")
@RequiredArgsConstructor
public class PositionController {

    private final PositionService positionService;

    @GetMapping
    public ResponseEntity<PagedResponse<PositionDTO>> getAllPositions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "sortOrder") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDirection,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search) {

        Sort.Direction direction = Sort.Direction.fromString(sortDirection);
        PagedResponse<PositionDTO> positions = positionService.findPositionsWithPagination(
                page, size, sortBy, direction, category, search);
        return ResponseEntity.ok(positions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PositionDTO> getPosition(@PathVariable String id) {
        return positionService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PositionDTO> createPosition(@Valid @RequestBody PositionRequest request) {
        PositionDTO position = positionService.createPosition(request);
        return ResponseEntity.ok(position);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PositionDTO> updatePosition(@PathVariable String id,
                                                      @Valid @RequestBody PositionRequest request) {
        PositionDTO position = positionService.updatePosition(id, request);
        return ResponseEntity.ok(position);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deletePosition(@PathVariable String id) {
        positionService.softDelete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<PositionDTO>> getPositionsByCategory(@PathVariable String category) {
        List<PositionDTO> positions = positionService.findByCategory(category);
        return ResponseEntity.ok(positions);
    }

    @GetMapping("/ordered")
    public ResponseEntity<List<PositionDTO>> getPositionsOrdered() {
        List<PositionDTO> positions = positionService.findAllOrderedBySortOrder();
        return ResponseEntity.ok(positions);
    }
}
