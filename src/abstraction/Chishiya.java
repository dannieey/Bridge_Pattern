package abstraction;

import implementor.Game;

public class Chishiya extends AIBCharacter{
    public Chishiya(Game game) {
        super(game);
    }
    @Override
    public void playGame(){
        System.out.println("Chishiya is playing ");
        game.startGame();
    }
}
