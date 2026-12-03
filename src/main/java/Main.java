class GameObject {

    /* Every object in the game has an x and y position. These are private so they can only be changed directly inside this class. */
    private int xPosition;
    private int yPosition;

    /* This constructor sets the starting x and y position when a new game object is created. */
    public GameObject(int xPosition, int yPosition) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
    }

    /* This getter returns the current x position. */
    public int getXPosition() {
        return xPosition;
    }

    /* This getter returns the current y position. */
    public int getYPosition() {
        return yPosition;
    }

    /* This setter changes the x position to the value passed in as a parameter. */
    public void setXPosition(int xPosition) {
        this.xPosition = xPosition;
    }

    /* This setter changes the y position to the value passed in as a parameter. */
    public void setYPosition(int yPosition) {
        this.yPosition = yPosition;
    }

    /* This is a general move method. Frog and Car will each override it with their own version. */
    public void move() {
        System.out.println("The game object moves.");
    }

    /* This method prints the current x and y position of the object. */
    public void showPosition() {
        System.out.println("Position: " + xPosition + ", " + yPosition);
    }
}


class Frog extends GameObject {

    /* The Frog has a number of lives in addition to the position it inherits from GameObject. */
    private int lives;

    /* This constructor creates a Frog with a starting position and number of lives. super sends the x and y values to the GameObject constructor. */
    public Frog(int xPosition, int yPosition, int lives) {
        super(xPosition, yPosition);
        this.lives = lives;
    }

    /* This getter returns the frog's current number of lives. */
    public int getLives() {
        return lives;
    }

    /* This setter changes the frog's number of lives. */
    public void setLives(int lives) {
        this.lives = lives;
    }

    /* This overrides the move method from GameObject and gives Frog its own version. */
    @Override
    public void move() {
        System.out.println("The frog moves across the road.");
    }

    /* This version of jump does not take any parameters and makes the frog jump forward. */
    public void jump() {
        System.out.println("The frog jumps forward.");
    }

    /* This is an overloaded version of jump. It has the same name, but takes a distance as a parameter. */
    public void jump(int distance) {
        System.out.println("The frog jumps " + distance + " spaces.");
    }

    /* This method subtracts one life from the frog. */
    public void loseLife() {
        lives = lives - 1;
        System.out.println("The frog lost a life.");
    }
}


class Car extends GameObject {

    /* The Car has a speed in addition to the position it inherits from GameObject. */
    private int speed;

    /* This constructor creates a Car with a starting position and speed. super sends the position to the GameObject constructor. */
    public Car(int xPosition, int yPosition, int speed) {
        super(xPosition, yPosition);
        this.speed = speed;
    }

    /* This getter returns the current speed of the car. */
    public int getSpeed() {
        return speed;
    }

    /* This setter changes the speed of the car. */
    public void setSpeed(int speed) {
        this.speed = speed;
    }

    /* This overrides the move method from GameObject and gives Car its own version. */
    @Override
    public void move() {
        System.out.println("The car moves across the road.");
    }
}


public class Main {

    /* The main method is where Java starts running the program. */
    public static void main(String[] args) {

        /* Create a Frog at position 5, 0 with 3 lives. */
        Frog frog = new Frog(5, 0, 3);

        /* Create a Car at position 10, 5 with a speed of 4. */
        Car car = new Car(10, 5, 4);

        System.out.println("FROGGER");
        System.out.println();

        System.out.println("Frog");

        /* showPosition is inherited from GameObject. */
        frog.showPosition();

        /* This calls the Frog version of the overridden move method. */
        frog.move();

        /* These two calls demonstrate method overloading. One has no parameter and the other uses 2 as the distance. */
        frog.jump();
        frog.jump(2);

        /* getLives returns the value stored in the frog's lives variable. */
        System.out.println("Lives: " + frog.getLives());

        /* This removes one life from the frog. */
        frog.loseLife();

        System.out.println("Lives remaining: " + frog.getLives());

        System.out.println();

        System.out.println("Car");

        /* The Car also inherits showPosition from GameObject. */
        car.showPosition();

        /* This calls the Car version of the overridden move method. */
        car.move();

        /* getSpeed returns the value stored in the car's speed variable. */
        System.out.println("Car speed: " + car.getSpeed());
    }
}