package unsw.blackout;

import unsw.utils.Angle;
import java.util.Arrays;
import java.util.List;

public class TeleportingSatellite extends Satellite {
    private static final double LINEAR_VELOCITY = 1000;
    private static final int MAX_RANGE = 200000;
    private static final int MAX_STORAGE = 200;
    private static final int RECEIVE_RATE = 15;
    private static final int SEND_RATE = 10;

    public TeleportingSatellite(String id, double height, Angle position) {
        super(id, height, position);
        this.angularVelocity = (LINEAR_VELOCITY / height);
    }

    public String getSatelliteType() {
        return "TeleportingSatellite";
    }

    public double getMaxRange() {
        return MAX_RANGE;
    }

    public int getSendRate() {
        return SEND_RATE;
    }

    public int getReceiveRate() {
        return RECEIVE_RATE;
    }

    @Override
    public void updatePosition() {
        Angle angularMovement = Angle.fromRadians(angularVelocity);
        this.position = this.position.add(angularMovement);

        if (this.position.toDegrees() >= 180) {
            this.position = Angle.fromDegrees(0);
            //add file transfer logic
            this.angularVelocity = -this.angularVelocity;
        }
    }

    public List<String> getSupportedDevices() {
        return Arrays.asList("HandheldDevice", "LaptopDevice", "DesktopDevice");
    }

}
