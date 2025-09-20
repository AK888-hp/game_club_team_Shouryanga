package com.mtd.game.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.mtd.game.entity.Game;
import com.mtd.game.entity.Recharge;

@Repository
public interface RechargeRepository extends MongoRepository<Recharge, String>{
	List<Recharge> findByMemberId(int memberId);
}
