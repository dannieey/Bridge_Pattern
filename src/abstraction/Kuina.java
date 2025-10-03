package abstraction;

import implementor.Game;

public class Kuina extends AIBCharacter{
    public Kuina(Game game) {
        super(game);
    }

    @Override
    public void playGame(){
        System.out.println("Kuina is playing ");
        game.startGame();
    }
}
