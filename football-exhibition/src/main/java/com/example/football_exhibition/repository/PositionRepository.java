package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.Position;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PositionRepository extends SoftDeleteRepository<Position, String> {
    @Query("{ 'name': ?0, 'deleted': false }")
    Optional<Position> findByNameAndNotDeleted(String name);
    @Query("{ 'abbreviation': ?0, 'deleted': false }")
    Optional<Position> findByAbbreviationAndNotDeleted(String abbreviation);
    @Query("{ 'name': { $regex: ?0, $options: 'i' }, 'deleted': false }")
    List<Position> findByNameContainingIgnoreCase(String name);
    @Query("{ 'name': { $regex: ?0, $options: 'i' }, 'deleted': false }")
    Page<Position> findByNameContainingIgnoreCase(String name, Pageable pageable);
    @Query("{ 'category': ?0, 'deleted': false }")
    List<Position> findByCategory(String category);
    @Query("{ 'category': ?0, 'deleted': false }")
    Page<Position> findByCategory(String category, Pageable pageable);
    @Query("{ 'playersCount': { $gte: ?0 }, 'deleted': false }")
    List<Position> findByPlayersCountGreaterThanEqual(Integer count);
    @Query("{ $or: [ { 'name': { $regex: ?0, $options: 'i' } }, { 'abbreviation': { $regex: ?0, $options: 'i' } }, { 'category': { $regex: ?0, $options: 'i' } } ], 'deleted': false }")
    Page<Position> searchByNameOrAbbreviationOrCategory(String searchTerm, Pageable pageable);
    @Query(value = "{ 'category': ?0, 'deleted': false }", count = true)
    long countByCategory(String category);
    @Query(value = "{ 'deleted': false }", sort = "{ 'sortOrder': 1, 'name': 1 }")
    List<Position> findAllActiveOrderBySortOrderAndName();
}
