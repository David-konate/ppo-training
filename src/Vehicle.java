import java.io.IO;

public abstract class Vehicle {

    protected  int topSpeed;
    protected  String fuel;
    protected  String sound;
    protected  String environment;
    protected  boolean engine;
    protected String name;
    protected String color;

    public Vehicle(int topSpeed, String fuel, String sound, String environment, boolean engine, String name, String color){
        this.topSpeed = topSpeed;
        this.fuel = fuel;
        this.sound = sound;
        this.environment = environment;
        this.engine = engine;
        this.name = name;
        this.color = color;

    }

     public void getInformation(){
        IO.println("topSpeed :"+ topSpeed);
        IO.println("fuel :"+ fuel);
        IO.println("sound :"+ sound);
        IO.println("environment :"+ environment);
        IO.println("engine :"+ engine);
        IO.println("name :"+ name);
        IO.println("color :"+ color);

    }


}
