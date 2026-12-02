package com.penfight;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Main extends Application {
    private double x = 50;
    private double velocity = 3;

    @Override
    public void start(Stage stage) {
        Pane desk = new Pane();
        desk.setStyle("-fx-background-color: burlywood;");

        Rectangle pen = new Rectangle(x, 190, 80, 12);
        pen.setFill(Color.DARKBLUE);
        desk.getChildren().add(pen);

        new AnimationTimer() {
            @Override
            public void handle(long now) {
                x += velocity;
                velocity *= 0.99; // friction
                pen.setX(x);
            }
        }.start();

        stage.setScene(new Scene(desk, 700, 400));
        stage.setTitle("Pen Fight");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);

    }
}