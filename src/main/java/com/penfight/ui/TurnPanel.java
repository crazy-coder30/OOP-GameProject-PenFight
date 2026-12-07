package com.penfight.ui;

import com.penfight.core.GameEngine;
import com.penfight.core.GameState;
import com.penfight.core.TurnManager;
import com.penfight.model.Player;
import com.penfight.physics.Shot;
import com.penfight.render.AimRenderer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

// Shows whose turn it is, the 10 second turn countdown, the shooting power,
// an instruction line and short game messages. It only reads the engine.

public class TurnPanel extends VBox {

  private final Label turnTitle = UiFactory.label("", "turn-title");
  private final Label secondsBig = UiFactory.label("10", "turn-number");
  private final Label timeLabel = UiFactory.label("Time Remaining: 10 Seconds", "turn-info");
  private final ProgressBar timeBar = new ProgressBar(1.0);
  private final Label powerLabel = UiFactory.label("Power: 0%", "turn-info");
  private final ProgressBar powerBar = new ProgressBar(0.0);
  private final Label instruction = UiFactory.label("", "instruction-label");
  private final Label message = UiFactory.label("", "message-label");

  private double messageSecondsLeft;
  private String lastTitleColor = "";
  private String lastPowerColor = "";

  public TurnPanel() {
    timeBar.setPrefWidth(260);
    powerBar.setPrefWidth(200);

    VBox timeBox = new VBox(3, timeLabel, timeBar);
    HBox timeGroup = new HBox(12, secondsBig, timeBox);
    timeGroup.setAlignment(Pos.CENTER);
    VBox powerBox = new VBox(3, powerLabel, powerBar);
    powerBox.setAlignment(Pos.CENTER_LEFT);

    HBox top = new HBox(24, turnTitle, spacer(), timeGroup, spacer(), powerBox);
    top.setAlignment(Pos.CENTER);

    HBox bottom = new HBox(20, instruction, spacer(), message);
    bottom.setAlignment(Pos.CENTER_LEFT);

    getChildren().addAll(top, bottom);
    setSpacing(4);
    setPadding(new Insets(6, 18, 6, 18));
    getStyleClass().add("turn-panel");
  }

}