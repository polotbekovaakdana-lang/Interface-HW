package interfacee;

public class PlayableMain {
    public static void main(String[] args) {
        Playable play= new Basketball();
        play.play();

        Playable play2= new Volleyball();
        play2.play();

        Playable play3= new Football();
        play3.play();
    }
}
