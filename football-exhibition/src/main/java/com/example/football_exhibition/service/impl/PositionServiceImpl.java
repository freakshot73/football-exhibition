package com.example.football_exhibition.service.impl;

import com.example.football_exhibition.dto.*;
import com.example.football_exhibition.entity.Position;
import com.example.football_exhibition.mapper.PositionMapper;
import com.example.football_exhibition.repository.PositionRepository;
import com.example.football_exhibition.service.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PositionServiceImpl implements PositionService {

    private final PositionRepository positionRepository;
    private final PositionMapper positionMapper;

    @Override
    public PagedResponse<PositionDTO> findPositionsWithPagination(int page, int size, String sortBy, Sort.Direction direction, String search, String category) {
        PageRequest pageable = PageRequest.of(page, size, direction, sortBy);

        Page<Position> posPage = positionRepository.findAll(pageable); // add filtering here if needed
        List<PositionDTO> dtos = posPage.getContent().stream().map(positionMapper::toDto).toList();
        return PagedResponse.of(
                dtos,
                posPage.getNumber(),
                posPage.getSize(),
                posPage.getTotalElements(),
                sortBy,
                direction.name()
        );
    }

    @Override public PositionDTO createPosition(PositionRequest request) { return null; }
    @Override public PositionDTO updatePosition(String id, PositionRequest request) { return null; }
    @Override public void softDelete(String id) {}
    @Override public List<PositionDTO> findAll() { return List.of(); }
    @Override public List<PositionDTO> findByCategory(String category) { return List.of(); }
    @Override public List<PositionDTO> findAllOrderedBySortOrder() { return List.of(); }
    @Override public List<PositionDTO> findDeleted() { return List.of(); }
    @Override public Optional<PositionDTO> findById(String id) { return Optional.empty(); }
    @Override public PositionDTO getById(String id) { return null; }
    @Override public long countByCategory(String category) { return 0; }
}
