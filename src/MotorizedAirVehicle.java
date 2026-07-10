public abstract class MotorizedAirVehicle extends VehicleAir{
    public MotorizedAirVehicle(int topSpeed, String fuel, String sound, String environment, boolean engine, String name, String color){
        super(topSpeed, fuel, sound, environment, engine, name, color);
     this.engine = true;
    }
}
