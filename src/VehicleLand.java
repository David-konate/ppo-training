import java.io.IO;

public class VehicleLand  extends Vehicle {

    protected int whells;

    public VehicleLand(int topSpeed, String fuel, String sound, String environment, boolean engine) {
        super(topSpeed, fuel, sound, "land", engine);
        this.whells = whells;
    }

     @Override
     public void getInformation() {
        super.getInformations();
         IO.println("nbr of whells :" + whells);
     }
    ;
}
