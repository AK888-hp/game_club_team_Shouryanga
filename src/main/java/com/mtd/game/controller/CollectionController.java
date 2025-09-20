package com.mtd.game.controller;

import com.mtd.game.entity.Member;
import com.mtd.game.entity.Recharge;
import com.mtd.game.repository.MemberRepository;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("/collection")
public class CollectionController {

    @Autowired
    private MemberRepository memberRepo;

    @Tag(name = "Collection by Date", description = "Filter collections by date")
    @GetMapping("/{date}")
    public List<Map<String, Object>> getCollection(@PathVariable String date) {
        LocalDate d = LocalDate.parse(date);
        List<Map<String, Object>> resp = new ArrayList<>();

        // Fetch all members to check their embedded recharges
        for (Member member : memberRepo.findAll()) {
            if (member.getRecharges() != null) {
                for (Recharge r : member.getRecharges()) {
                    if (r.getDateTime().toLocalDate().equals(d)) {
                        Map<String, Object> row = new HashMap<>();
                        
                        // ✅ FIX: Instead of r.getId(), use the parent member's ID and name.
                        row.put("member_id", member.getId());
                        row.put("member_name", member.getName());
                        row.put("recharge_amount", r.getAmount());
                        row.put("recharge_datetime", r.getDateTime());
                        resp.add(row);
                    }
                }
            }
        }
        return resp;
    }
}