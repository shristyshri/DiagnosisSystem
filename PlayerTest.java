
class Player {
    protected String name;
    protected int age;
    protected String position;

    public Player(String name, int age, String position) {
        this.name = name;
        this.age = age;
        this.position = position;
    }

    public void play() {     //void : nothing return
        System.out.println(name + " plays as " + position);
    }

    public void train() {
        System.out.println(name + " is training.");
    }
}

// Subclasses
class Cricket_Player extends Player {
    public Cricket_Player(String name, int age, String position) {  //
        super(name, age, position);
    }
}

class Football_Player extends Player {
    public Football_Player(String name, int age, String position) {
        super(name, age, position);
    }
}

class Hockey_Player extends Player {
    public Hockey_Player(String name, int age, String position) {
        super(name, age, position);
    }
}

public class PlayerTest {
    public static void main(String[] args) {
        //Player cricketPlayer = new Cricket_Player("Virat Kohli", 35, "Batsman");  //upcasting
        Cricket_Player cricketPlayer = new Cricket_Player("Virat Kohli", 35, "Batsman");
        Player footballPlayer = new Football_Player("Lionel Messi", 36, "Forward");
        Player hockeyPlayer = new Hockey_Player("Manpreet Singh", 32, "Midfielder");

        cricketPlayer.play();
        cricketPlayer.train();

        footballPlayer.play();
        footballPlayer.train();

        hockeyPlayer.play();
        hockeyPlayer.train();
    }
}

