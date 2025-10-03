package abstraction;

import implementor.Game;

public class Usagi extends AIBCharacter{
    public Usagi(Game game){
        super(game);
    }

    @Override
    public void playGame(){
        System.out.print("Usagi is playing ");
        game.startGame();
    }


}
