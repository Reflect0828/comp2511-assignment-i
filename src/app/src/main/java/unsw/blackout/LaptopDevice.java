package unsw.blackout;
import unsw.utils.Angle;

public class LaptopDevice extends Device {
    public LaptopDevice(String id, Angle position) {
        super(id, position);
    }

    @Override
    public String getDeviceType() {
        return "LaptopDevice";
    }

    public int getCommunicationRange() {
        return 100_000;
    }
}
