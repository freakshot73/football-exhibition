package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.SoftDeleteEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.Optional;

@NoRepositoryBean
public interface SoftDeleteRepository<T extends SoftDeleteEntity, ID> extends BaseRepository<T, ID> {
    @Query("{ 'deleted': false }")
    List<T> findAllActive();

    @Query("{ 'deleted': false }")
    Page<T> findAllActive(Pageable pageable);

    @Query("{ '_id': ?0, 'deleted': false }")
    Optional<T> findByIdAndNotDeleted(ID id);

    @Query("{ 'deleted': true }")
    List<T> findAllDeleted();

    @Query("{ 'deleted': true }")
    Page<T> findAllDeleted(Pageable pageable);

    long countByDeletedFalse();
    long countByDeletedTrue();
}
