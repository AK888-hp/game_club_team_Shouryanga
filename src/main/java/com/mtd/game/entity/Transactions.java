package com.mtd.game.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "transactions")
public class Transactions {
	
	@Id
	private String id; // ID is now a String
	private Double amount;
	private LocalDateTime dateTime = LocalDateTime.now();

	// ✅ --- FIX --- ✅
	// Add a field to store the ID of the member. This is what we'll use for querying.
	private String memberId;

	// You can still keep a reference to the Game object if needed.
	// DBRef creates a "lazy-loaded" link to the Game document.
	@DBRef
	private Game game;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public LocalDateTime getDateTime() {
		return dateTime;
	}

	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public Game getGame() {
		return game;
	}

	public void setGame(Game game) {
		this.game = game;
	}



	
}
