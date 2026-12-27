package com.hssame19.termo.persistence;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_game")
public class GameEntity {

    @Id
    private String id;

    @Column(nullable = false)
    private String answer;

    @Column(nullable = false)
    private Instant createdAt;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    private List<GuessEntity> guesses = new ArrayList<>();

    protected GameEntity() { }

    public GameEntity(String id, String answer) {
        this.id = id;
        this.answer = answer;
        this.createdAt = Instant.now();
    }

    public void addGuess(String guessText) {
        guesses.add(new GuessEntity(this, guesses.size() + 1, guessText));
    }

    public String getId() {
        return this.id;
    }

    public String getAnswer() {
        return this.answer;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }

    public List<GuessEntity> getGuesses() {
        return this.guesses;
    }
}