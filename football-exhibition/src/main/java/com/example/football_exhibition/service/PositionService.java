package com.example.football_exhibition.service;

import com.example.football_exhibition.dto.PositionDTO;
import com.example.football_exhibition.dto.PositionRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

public interface PositionService {
    PositionDTO createPosition(PositionRequest request);
    PositionDTO updatePosition(String id, PositionRequest request);
    void softDelete(String id);
    List<PositionDTO> findAll();
    Page<PositionDTO> findPositionsWithPagination(int page, int size, String sortBy, Sort.Direction direction, String search, String category);
    List<PositionDTO> findByCategory(String category);
    List<PositionDTO> findAllOrderedBySortOrder();
    List<PositionDTO> findDeleted();
    Optional<PositionDTO> findById(String id);
    PositionDTO getById(String id);
    long countByCategory(String category);
}
