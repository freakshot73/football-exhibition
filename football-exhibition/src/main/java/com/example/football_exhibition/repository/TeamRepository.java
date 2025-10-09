package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.Team;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamRepository extends SoftDeleteRepository<Team, String> {
    @Query("{ 'name': ?0, 'deleted': false }")
    Optional<Team> findByNameAndNotDeleted(String name);
    @Query("{ 'name': { $regex: ?0, $options: 'i' }, 'deleted': false }")
    List<Team> findByNameContainingIgnoreCase(String name);
    @Query("{ 'name': { $regex: ?0, $options: 'i' }, 'deleted': false }")
    Page<Team> findByNameContainingIgnoreCase(String name, Pageable pageable);
    @Query("{ 'country': ?0, 'deleted': false }")
    List<Team> findByCountry(String country);
    @Query("{ 'country': ?0, 'deleted': false }")
    Page<Team> findByCountry(String country, Pageable pageable);
    @Query("{ 'city': ?0, 'deleted': false }")
    List<Team> findByCity(String city);
    @Query("{ 'league': ?0, 'deleted': false }")
    List<Team> findByLeague(String league);
    @Query("{ 'league': ?0, 'deleted': false }")
    Page<Team> findByLeague(String league, Pageable pageable);
    @Query("{ 'foundedYear': { $gte: ?0, $lte: ?1 }, 'deleted': false }")
    List<Team> findByFoundedYearBetween(Integer startYear, Integer endYear);
    @Query("{ 'playersCount': { $gte: ?0 }, 'deleted': false }")
    List<Team> findByPlayersCountGreaterThanEqual(Integer count);
    @Query("{ $or: [ { 'name': { $regex: ?0, $options: 'i' } }, { 'country': { $regex: ?0, $options: 'i' } }, { 'city': { $regex: ?0, $options: 'i' } }, { 'league': { $regex: ?0, $options: 'i' } } ], 'deleted': false }")
    Page<Team> searchByNameOrCountryOrCityOrLeague(String searchTerm, Pageable pageable);
    @Query(value = "{ 'country': ?0, 'deleted': false }", count = true)
    long countByCountry(String country);
    @Query(value = "{ 'league': ?0, 'deleted': false }", count = true)
    long countByLeague(String league);
    @Query("{ 'deleted': false }")
    List<Team> findAllActiveOrderByName();
}
