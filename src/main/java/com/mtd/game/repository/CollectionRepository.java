package com.mtd.game.repository;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.mtd.game.entity.Collection;

@Repository
public interface CollectionRepository extends MongoRepository<Collection, String>{
	Optional<Collection> findByDate(LocalDate date);
}
