package com.mtd.game.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.mtd.game.entity.Game;

@Repository
public interface GameRepository extends MongoRepository<Game, String>{

}
