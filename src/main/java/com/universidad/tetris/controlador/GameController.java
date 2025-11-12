package com.universidad.tetris.controlador;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class GameController {

    @FXML
    private Pane gamePane;

    private Rectangle currentPiece;
    private double pieceSize = 30;
    private double fallSpeed = 500; // milisegundos
    private Timeline timeline;

    @FXML
    public void initialize() {
        spawnPiece();
        startGameLoop();
        gamePane.setOnKeyPressed(event -> {
            switch (event.getCode()) {
                case LEFT -> currentPiece.setX(Math.max(0, currentPiece.getX() - pieceSize));
                case RIGHT -> currentPiece.setX(Math.min(gamePane.getWidth() - pieceSize, currentPiece.getX() + pieceSize));
                case DOWN -> moveDown();
            }
        });
        gamePane.requestFocus();
    }

    private void spawnPiece() {
        currentPiece = new Rectangle(pieceSize, pieceSize, Color.CYAN);
        currentPiece.setX(gamePane.getWidth() / 2 - pieceSize / 2);
        currentPiece.setY(0);
        gamePane.getChildren().add(currentPiece);
    }

    private void startGameLoop() {
        timeline = new Timeline(new KeyFrame(Duration.millis(fallSpeed), e -> moveDown()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void moveDown() {
        if (currentPiece.getY() + pieceSize < gamePane.getHeight()) {
            currentPiece.setY(currentPiece.getY() + pieceSize);
        } else {
            // Llega al fondo
            timeline.stop();
        }
    }
}
