package com.mtd.game.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.mtd.game.entity.Member;

@Repository
public interface MemberRepository extends MongoRepository<Member, String> {
	Member findByPhone(String phone);
	
}
