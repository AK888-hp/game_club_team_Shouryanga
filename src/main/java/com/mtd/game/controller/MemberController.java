package com.mtd.game.controller;

import com.mtd.game.entity.Member;
import com.mtd.game.entity.Recharge;
import com.mtd.game.entity.Transactions; // Assuming you've also converted this to a MongoDB document
import com.mtd.game.repository.GameRepository;
import com.mtd.game.repository.MemberRepository;
import com.mtd.game.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin("*")
public class MemberController {

    @Autowired
    private MemberRepository memberRepo;

    // Game and Transaction repos are still needed for search functionality
    @Autowired
    private GameRepository gameRepo;

    @Autowired
    private TransactionRepository txRepo;

    // ❗️ REMOVED: No longer needed as 'Recharge' is embedded and 'Collection' logic is often handled differently or in a separate service.
    // @Autowired
    // private RechargeRepository rechargeRepo;
    // @Autowired
    // private CollectionRepository collectionRepo;


    @PostMapping("/members")
    public Member addMember(@RequestBody Map<String, Object> params) {
        Member member = new Member();
        member.setName((String) params.get("name"));
        member.setPhone((String) params.get("phone"));
        float fee = ((Number) params.get("fee")).floatValue();
        member.setBalance(fee);

        // --- MongoDB Style: Embed the initial recharge directly ---
        Recharge initialRecharge = new Recharge();
        initialRecharge.setAmount(fee);
        
        // Initialize the list before adding to it
        member.setRecharges(new ArrayList<>());
        member.getRecharges().add(initialRecharge);
        
        // A single save operation now persists the member and their first recharge transaction
        memberRepo.save(member);

        // Note: The 'Collection' logic for daily totals would typically be moved.
        // For simplicity, it is removed here. A common pattern is to use MongoDB's
        // aggregation framework to calculate such totals on demand or have a scheduled job.

        return member;
    }

    @PostMapping("/search")
    public Map<String, Object> search(@RequestBody Map<String, String> payload) {
        Member m = memberRepo.findByPhone(payload.get("phone"));
        Map<String, Object> resp = new HashMap<>();
        
        // --- Simplified for MongoDB ---
        resp.put("member", m);
        // 'recharge_history' is now directly inside the 'member' object, so no separate fetch is needed.
        // resp.put("recharge_history", rechargeRepo.findByMemberId(m.getId())); // This line is now redundant
        
        resp.put("games", gameRepo.findAll());

        // This logic remains the same, assuming 'Transactions' are in their own collection
        // and you have a 'findByMemberId' method in your TransactionRepository.
        List<Map<String, Object>> played = new ArrayList<>();
        for (Transactions tx : txRepo.findByMemberId(m.getId())) { // Assumes 'Transactions' are indexed by member ID.
            Map<String, Object> row = new HashMap<>();
            row.put("id", tx.getId());
            row.put("date_time", tx.getDateTime());
            row.put("game_name", tx.getGame().getName());
            row.put("amount", tx.getAmount());
            played.add(row);
        }
        resp.put("played_history", played);
        return resp;
    }

    @GetMapping("/members/all")
    public List<Member> getMembers() {
        return memberRepo.findAll();
    }
}