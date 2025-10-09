package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.Player;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerRepository extends SoftDeleteRepository<Player, String> {
    @Query("{ 'name': { $regex: ?0, $options: 'i' }, 'deleted': false }")
    Page<Player> findByNameContainingIgnoreCase(String name, Pageable pageable);

    @Query("{ 'name': { $regex: ?0, $options: 'i' }, 'deleted': false }")
    List<Player> findByNameContainingIgnoreCase(String name);

    @Query("{ 'team.$id': ?0, 'deleted': false }")
    List<Player> findByTeamId(String teamId);

    @Query("{ 'team.$id': ?0, 'deleted': false }")
    Page<Player> findByTeamId(String teamId, Pageable pageable);

    @Query("{ 'team.name': ?0, 'deleted': false }")
    List<Player> findByTeamName(String teamName);

    @Query("{ 'team.name': ?0, 'deleted': false }")
    Page<Player> findByTeamName(String teamName, Pageable pageable);

    @Query("{ 'position.$id': ?0, 'deleted': false }")
    List<Player> findByPositionId(String positionId);

    @Query("{ 'position.$id': ?0, 'deleted': false }")
    Page<Player> findByPositionId(String positionId, Pageable pageable);

    @Query("{ 'position.name': ?0, 'deleted': false }")
    List<Player> findByPositionName(String positionName);

    @Query("{ 'position.name': ?0, 'deleted': false }")
    Page<Player> findByPositionName(String positionName, Pageable pageable);

    @Query("{ 'team.$id': ?0, 'position.$id': ?1, 'deleted': false }")
    List<Player> findByTeamIdAndPositionId(String teamId, String positionId);

    @Query("{ 'team.$id': ?0, 'position.$id': ?1, 'deleted': false }")
    Page<Player> findByTeamIdAndPositionId(String teamId, String positionId, Pageable pageable);

    @Query("{ 'team.name': ?0, 'position.name': ?1, 'deleted': false }")
    Page<Player> findByTeamNameAndPositionName(String teamName, String positionName, Pageable pageable);

    @Query("{ 'team.$id': ?0, 'jerseyNumber': ?1, 'deleted': false }")
    Optional<Player> findByTeamIdAndJerseyNumber(String teamId, Integer jerseyNumber);

    @Query("{ 'status': ?0, 'deleted': false }")
    List<Player> findByStatus(String status);

    @Query("{ 'status': ?0, 'deleted': false }")
    Page<Player> findByStatus(String status, Pageable pageable);

    @Query("{ 'nationality': ?0, 'deleted': false }")
    List<Player> findByNationality(String nationality);

    @Query("{ 'nationality': ?0, 'deleted': false }")
    Page<Player> findByNationality(String nationality, Pageable pageable);

    @Query("{ 'contractEnd': { $lt: ?0 }, 'deleted': false }")
    List<Player> findByContractEndBefore(LocalDate date);

    @Query("{ 'contractEnd': { $gte: ?0, $lt: ?1 }, 'deleted': false }")
    List<Player> findByContractEndBetween(LocalDate startDate, LocalDate endDate);

    @Query("{ 'rating': { $gte: ?0 }, 'deleted': false }")
    List<Player> findByRatingGreaterThanEqual(Double rating);

    @Query("{ $or: [ { 'name': { $regex: ?0, $options: 'i' } }, { 'team.name': { $regex: ?0, $options: 'i' } }, { 'nationality': { $regex: ?0, $options: 'i' } } ], 'deleted': false }")
    Page<Player> searchByNameOrTeamOrNationality(String searchTerm, Pageable pageable);

    @Query(value = "{ 'team.$id': ?0, 'deleted': false }", count = true)
    long countByTeamId(String teamId);

    @Query(value = "{ 'position.$id': ?0, 'deleted': false }", count = true)
    long countByPositionId(String positionId);

    @Query(value = "{ 'status': ?0, 'deleted': false }", count = true)
    long countByStatus(String status);

    @Query(value = "{ 'nationality': ?0, 'deleted': false }", count = true)
    long countByNationality(String nationality);
}
