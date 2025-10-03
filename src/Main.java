import abstraction.*;
import implementor.DiamondsGame;
import implementor.HeartsGame;
import implementor.SpadesGame;

public class Main {
    public static void main(String[] args) {

        AIBCharacter arisu =new Arisu(new HeartsGame());
        arisu.playGame();

        AIBCharacter usagi = new Usagi(new SpadesGame());
        usagi.playGame();

        AIBCharacter chishiya =new Chishiya(new DiamondsGame());
        chishiya.playGame();

        AIBCharacter kuina = new Kuina(new SpadesGame());
        kuina.playGame();
    }
}