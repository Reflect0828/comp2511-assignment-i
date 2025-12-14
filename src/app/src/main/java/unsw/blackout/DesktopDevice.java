package unsw.blackout;

import unsw.utils.Angle;

public class DesktopDevice extends Device {
    public DesktopDevice(String id, Angle position) {
        super(id, position);
    }

    @Override
    public String getDeviceType() {
        return "DesktopDevice";
    }

    public int getCommunicationRange() {
        return 200_000;
    }
}
