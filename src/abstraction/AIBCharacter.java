package abstraction;


import implementor.Game;

public abstract class AIBCharacter {
    protected Game game;


    protected AIBCharacter(Game game) {
        this.game = game;

    }

    public abstract void playGame();
}
