package unsw.blackout;
import unsw.utils.Angle;

public class HandheldDevice extends Device {
    public HandheldDevice(String id, Angle position) {
        super(id, position);
    }

    @Override
    public String getDeviceType() {
        return "HandheldDevice";
    }

    public int getCommunicationRange() {
        return 50_000;
    }
}
