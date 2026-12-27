package com.hssame19.termo.persistence;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_guess",
        uniqueConstraints = @UniqueConstraint(columnNames = {"game_id", "position"}))
public class GuessEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int position;

    @Column(nullable = false)
    private String guess;

    @ManyToOne(optional = false)
    @JoinColumn(name = "game_id", nullable = false)
    private GameEntity game;

    protected GuessEntity() { }

    GuessEntity(GameEntity game, int position, String guess) {
        this.game = game;
        this.position = position;
        this.guess = guess;
    }

    public int getPosition() {
        return this.position;
    }

    public String getGuess() {
        return this.guess;
    }
}