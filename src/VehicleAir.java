public abstract class VehicleAir extends Vehicle{
    public VehicleAir(int topSpeed, String fuel, String sound, String environment, boolean engine, String name, String color){
        super(topSpeed, fuel, sound, environment, engine, name, color);
        this.environment = "Air";

    }


}
