# Concentration Card Game
![Concentration Game Demo](Concentration%20Game.gif)
A JavaFX implementation of the classic card-matching memory game with a configurable grid size and image-based cards.

## Gameplay

Cards are placed face-down on a grid. Click a card to reveal its image. Click a second card — if the images match, both cards stay revealed. If they don't match, both flip back face-down. The goal is to match all pairs with as few flips as possible.

## Features

- Configurable grid size up to 8×8
- Image-based cards with front and back sprites
- Three card states: face-down, flipped, and matched
- Click-based input using JavaFX event handling
- Cards scale to fit the grid dynamically based on board size

## Architecture

The project follows an OOP design with clear separation between card state, grid layout, and game logic:

- **Card** — extends `StackPane`, manages its own flip/match state and image rendering. Three states: unflipped (shows card back), flipped (shows card front), matched (stays revealed permanently).
- **CardGridPane** — manages the grid layout, initializes and positions cards for the selected board size.
- **GamePane** — extends `BorderPane`, owns all game logic. Tracks the two currently flipped cards, handles match detection via path comparison, resets unmatched pairs using a `PauseTransition` delay, increments the turn counter, and detects when all pairs are matched. Also manages the level selector, New Game button, and Exit button.

## How to Run

1. Open the project in **IntelliJ IDEA**
2. Make sure **JavaFX** is configured in your project SDK
3. Run the `Main` class
4. Select your desired grid size when prompted
5. Click cards to play

## Built With

- Java
- JavaFX
- IntelliJ IDEA
