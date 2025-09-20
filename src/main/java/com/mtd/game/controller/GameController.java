package com.mtd.game.controller;

import com.mtd.game.entity.Game;
import com.mtd.game.entity.Member;
import com.mtd.game.entity.Transactions;
import com.mtd.game.repository.GameRepository;
import com.mtd.game.repository.MemberRepository;
import com.mtd.game.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@CrossOrigin("*")
public class GameController {

    @Autowired
    private GameRepository gameRepo;
    @Autowired
    private MemberRepository memberRepo;
    @Autowired
    private TransactionRepository txRepo;

    @PostMapping("/game")
    public Game addGame(@RequestBody Game game) {
        return gameRepo.save(game);
    }

    @PutMapping("/game/edit/{id}")
    // ✅ FIX: PathVariable for ID is now a String
    public String editGame(@PathVariable String id, @RequestBody Game game) {
        // Find the game by its String ID
        Game existingGame = gameRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found with ID: " + id));

        // ✅ FIX: Removed redundant 'if (existingGame != null)' check
        existingGame.setName(game.getName());
        existingGame.setPrice(game.getPrice());
        existingGame.setDescription(game.getDescription());
        gameRepo.save(existingGame);
        return "Game Edited Successfully";
    }

    @DeleteMapping("/game/delete/{id}")
    // ✅ FIX: PathVariable for ID is now a String
    public String deleteGame(@PathVariable String id) {
        // First, ensure the game exists before attempting to delete
        gameRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Game not found with ID: " + id));
        
        gameRepo.deleteById(id);
        return "Game Deleted !";
    }

    @GetMapping("/games/all")
    public List<Game> allGames() {
        return gameRepo.findAll();
    }

    @PostMapping("/play")
    // ✅ FIX: Removed @Transactional, which is for JPA. MongoDB operations are atomic at the document level.
    // ✅ FIX: Payload map now correctly expects String values for the IDs.
    public String play(@RequestBody Map<String, String> payload) {
        String memberId = payload.get("member_id");
        String gameId = payload.get("game_id");

        Member member = memberRepo.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member not found with ID: " + memberId));
        Game game = gameRepo.findById(gameId)
                .orElseThrow(() -> new RuntimeException("Game not found with ID: " + gameId));

        member.setBalance((float) (member.getBalance() - game.getPrice()));
        memberRepo.save(member);

        Transactions tx = new Transactions();
        
        // ✅ FIX: Set the member's String ID, not the Member object itself.
        tx.setMemberId(member.getId()); 
        
        tx.setGame(game);
        tx.setAmount(game.getPrice());
        txRepo.save(tx);

        return "Game played successfully!";
    }

    @GetMapping("/game/{id}")
    // ✅ FIX: PathVariable for ID is now a String
    public Optional<Game> getGamebyID(@PathVariable String id) {
        return gameRepo.findById(id);
    }
}