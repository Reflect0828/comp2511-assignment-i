package unsw.blackout;

import unsw.utils.Angle;
import java.util.Arrays;
import java.util.List;

public class StandardSatellite extends Satellite {
    private static final int MAX_FILES = 3;
    private static final int MAX_STORAGE = 80;
    private static final double LINEAR_VELOCITY = 2500;
    private static final double MAX_RANGE = 150_000;
    private static final int SEND_RATE = 1;
    private static final int RECEIVE_RATE = 1;

    public StandardSatellite(String id, double height, Angle position) {
        super(id, height, position);
        this.angularVelocity = (LINEAR_VELOCITY / height);
    }

    public String getSatelliteType() {
        return "StandardSatellite";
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
        Angle angularMovement = Angle.fromRadians(-angularVelocity);
        this.position = this.position.add(angularMovement);
    }

    public List<String> getSupportedDevices() {
        return Arrays.asList("HandheldDevice", "LaptopDevice");
    }
}
