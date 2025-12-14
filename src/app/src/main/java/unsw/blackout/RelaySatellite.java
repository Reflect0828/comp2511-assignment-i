package unsw.blackout;

import unsw.utils.Angle;
import java.util.Arrays;
import java.util.List;

public class RelaySatellite extends Satellite {
    private static final double LINEAR_VELOCITY = 1500;
    private static final int MAX_RANGE = 300_000;
    private boolean needsToChangeDirection = false;

    public RelaySatellite(String id, double height, Angle position) {
        super(id, height, position);
        this.angularVelocity = (LINEAR_VELOCITY / height);

        if (position.toDegrees() >= 140 && position.toDegrees() <= 190) {
            this.angularVelocity = -Math.abs(this.angularVelocity);
        } else {
            this.angularVelocity = Math.abs(this.angularVelocity);
        }
    }

    public String getSatelliteType() {
        return "RelaySatellite";
    }

    public double getMaxRange() {
        return MAX_RANGE;
    }

    @Override
    public void updatePosition() {
        if (needsToChangeDirection) {
            this.angularVelocity = -this.angularVelocity;
            needsToChangeDirection = false;
        }

        Angle angularMovement = Angle.fromRadians(angularVelocity);
        this.position = this.position.add(angularMovement);
        if (this.position.toDegrees() <= 140 || this.position.toDegrees() >= 190) {
            needsToChangeDirection = true;
        }
    }

    public List<String> getSupportedDevices() {
        return Arrays.asList("HandheldDevice", "LaptopDevice", "DesktopDevice");
    }
}
