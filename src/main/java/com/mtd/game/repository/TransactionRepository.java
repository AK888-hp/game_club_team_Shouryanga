package com.mtd.game.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.mtd.game.entity.Transactions;

@Repository
public interface TransactionRepository extends MongoRepository<Transactions, String>{
	List<Transactions> findByMemberId(String memberId);
}
