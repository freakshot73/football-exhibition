package com.example.football_exhibition.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface BaseService<DTO, ID> {
    DTO create(DTO dto);
    Optional<DTO> findById(ID id);
    DTO getById(ID id);
    List<DTO> findAll();
    Page<DTO> findAll(Pageable pageable);
    DTO update(ID id, DTO dto);
    void deleteById(ID id);
    boolean existsById(ID id);
    long count();
}
