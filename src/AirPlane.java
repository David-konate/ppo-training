public class AirPlane extends MotorizedAirVehicle{


 public AirPlane(int topSpeed, String fuel, String sound, String environment, boolean engine, String name, String color){
     super(topSpeed, fuel, sound, environment, engine, name, color);
     this.fuel = "Kerosene";
     this.topSpeed = 900;
     this.sound = "jet";
 }
}
