# Pen Duel - Integration Contract

## Project
JavaFX-based 2D local multiplayer pen-fighting game.

## Team Responsibilities

### Member 1: Game Logic
- model/
- physics/
- manager/
- game/PenDuelGame.java
- game/GameState.java

### Member 2: UI and Interaction
- ui/
- input/
- Main.java
- GameLoop.java

## Communication Rules

### Pen.java
The Pen class should expose:

- getX()
- getY()
- getAngle()
- isMoving()
- flick(double velocityX, double velocityY)

### PenDuelGame.java
The game controller should expose:

- update(double deltaTime)
- getPlayerOnePen()
- getPlayerTwoPen()
- getActivePen()
- canFlick()
- flickActivePen(double velocityX, double velocityY)
- getPlayerOneScore()
- getPlayerTwoScore()
- getState()
- getStatusMessage()

### GameView.java
The UI should provide:

- GameView(PenDuelGame game)
- render()

## Coordinate Convention

- Origin: Top-left corner.
- X increases towards the right.
- Y increases towards the bottom.
- Position units: JavaFX pixels.
- Velocity units: pixels per second.
- Delta time: seconds.

## Architecture Rules

1. Model classes must not depend on JavaFX.
2. UI classes are responsible for rendering.
3. Physics classes are responsible for movement and collisions.
4. Game controller coordinates gameplay.
5. UI communicates with the game through public methods.
6. Game state must not be independently modified by UI classes.

## Git Rules

- Never commit directly to main.
- Use feature-specific branches.
- Use meaningful commit messages.
- Create pull requests before merging.
- Review and test changes before merging.