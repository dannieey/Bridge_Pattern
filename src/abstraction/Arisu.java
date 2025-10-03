package abstraction;

import implementor.Game;

public class Arisu extends AIBCharacter{
    public Arisu(Game game) {
        super(game);
    }

    @Override
    public void playGame(){
        System.out.print("Arisu is playing ");
        game.startGame();
    }
}
