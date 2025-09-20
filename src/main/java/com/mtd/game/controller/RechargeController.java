package com.mtd.game.controller;

import com.mtd.game.entity.Collection;
import com.mtd.game.entity.Member;
import com.mtd.game.entity.Recharge;
import com.mtd.game.repository.CollectionRepository;
import com.mtd.game.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin("*")
@RequestMapping("/recharge")
public class RechargeController {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private CollectionRepository collectionRepository;

    // ❗️ REMOVED: RechargeRepository is no longer needed
    // @Autowired
    // private RechargeRepository rechargeRepository;

    @PostMapping
    // This endpoint now returns the updated Member, not just the Recharge
    public Member createRecharge(@RequestBody Map<String, Object> payload) {
        // ✅ FIX: IDs from the frontend will be Strings
        String memberId = (String) payload.get("member_id");
        Number amountNum = (Number) payload.get("amount");

        if (memberId == null || amountNum == null) {
            throw new RuntimeException("member_id and amount are required");
        }

        float amount = amountNum.floatValue();

        // Find member by String ID
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found with ID: " + memberId));

        // --- Refactored MongoDB Logic ---

        // 1. Create a new Recharge object (it's just a POJO now)
        Recharge recharge = new Recharge();
        recharge.setAmount(amount);
        // The timestamp is set by default in the Recharge class constructor

        // 2. Add the new recharge to the member's existing list
        // Initialize list if it's the very first recharge
        if (member.getRecharges() == null) {
            member.setRecharges(new ArrayList<>());
        }
        member.getRecharges().add(recharge);
        
        // 3. Update the member's balance
        float newBalance = member.getBalance() + amount;
        member.setBalance(newBalance);

        // 4. Save the entire updated member document. This is a single database operation.
        memberRepository.save(member);
        
        // --- Collection logic can remain similar for now ---
        LocalDate today = LocalDate.now();
        Optional<Collection> collectionOptional = collectionRepository.findByDate(today);

        if (collectionOptional.isPresent()) {
            Collection collection = collectionOptional.get();
            collection.setAmount(collection.getAmount() + amount);
            collectionRepository.save(collection);
        } else {
            Collection collection = new Collection();
            collection.setDate(today);
            collection.setAmount(amount);
            collectionRepository.save(collection);
        }

        // Return the full, updated member object
        return member;
    }
}