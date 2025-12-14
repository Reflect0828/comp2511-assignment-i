package unsw.blackout;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import unsw.response.models.EntityInfoResponse;
import unsw.utils.Angle;
import unsw.utils.MathsHelper;
import java.util.HashSet;


/**
 * The controller for the Blackout system.
 *
 * WARNING: Do not move this file or modify any of the existing method
 * signatures
 */
public class BlackoutController {
    private Map<String, Device> devices = new HashMap<>();
    private Map<String, Satellite> satellites = new HashMap<>();

    public void createDevice(String deviceId, String type, Angle position) {
        Device device = null;
        switch (type) {
        case "HandheldDevice":
            device = new HandheldDevice(deviceId, position);
            break;
        case "LaptopDevice":
            device = new LaptopDevice(deviceId, position);
            break;
        case "DesktopDevice":
            device = new DesktopDevice(deviceId, position);
            break;
        default:
            throw new IllegalArgumentException("Invalid device type");
        }
        if (device != null) {
            devices.put(deviceId, device);
        }
    }

    public void removeDevice(String deviceId) {
        devices.remove(deviceId);
    }

    public void createSatellite(String satelliteId, String type, double height, Angle position) {
        Satellite satellite = null;
        switch (type) {
        case "StandardSatellite":
            satellite = new StandardSatellite(satelliteId, height, position);
            break;
        case "TeleportingSatellite":
            satellite = new TeleportingSatellite(satelliteId, height, position);
            break;
        case "RelaySatellite":
            satellite = new RelaySatellite(satelliteId, height, position);
            break;
        default:
            throw new IllegalArgumentException("Invalid satellite type");
        }
        if (satellite != null) {
            satellites.put(satelliteId, satellite);
        }
    }

    public void removeSatellite(String satelliteId) {
        satellites.remove(satelliteId);
    }

    public List<String> listDeviceIds() {
        return new ArrayList<>(devices.keySet());
    }

    public List<String> listSatelliteIds() {
        return new ArrayList<>(satellites.keySet());
    }

    public void addFileToDevice(String deviceId, String filename, String content) {
        if (devices.containsKey(deviceId)) {
            devices.get(deviceId).addFile(filename, content);
        }
    }

    public EntityInfoResponse getInfo(String id) {
        if (devices.containsKey(id)) {
            return devices.get(id).getInfo();
        } else if (satellites.containsKey(id)) {
            return satellites.get(id).getInfo();
        }
        return null;
    }

    public void simulate() {
        // TODO: Task 2a)
        for (Satellite satellite : satellites.values()) {
            satellite.updatePosition();
        }
    }

    /**
     * Simulate for the specified number of minutes. You shouldn't need to modify
     * this function.
     */
    public void simulate(int numberOfMinutes) {
        for (int i = 0; i < numberOfMinutes; i++) {
            simulate();
        }
    }

    public List<String> communicableEntitiesInRange(String id) {

        List<String> communicableEntities = new ArrayList<>();
        EntityInfoResponse sourceEntity = getInfo(id);

        if (sourceEntity.getType().equals("StandardSatellite")
        || sourceEntity.getType().equals("RelaySatellite")
        || sourceEntity.getType().equals("TeleportingSatellite")) {
            // sourceEntity is Satllite
            Satellite sourceSatellite = satellites.get(id);
            //check all the sattellite can communicate with the source satellite
            for (Satellite satellite : satellites.values()) {
                if (satellite.getId().equals(sourceSatellite.getId())) {
                    // Skip communication with itself
                    continue;
                }
                if (canCommunicateDirectly(sourceEntity, satellite.getInfo(), sourceSatellite.getMaxRange())) {
                    communicableEntities.add(satellite.getId());
                } else {
                    // Iterate over potential relay satellites for indirect communication
                    for (Satellite relaySatellite : satellites.values()) {
                        if (relaySatellite instanceof RelaySatellite
                        && !relaySatellite.getId().equals(satellite.getId())
                        && !relaySatellite.getId().equals(sourceSatellite.getId())) {
                            if (canCommunicateViaRelay(sourceEntity, satellite.getInfo(), relaySatellite)) {
                                communicableEntities.add(satellite.getId());
                                break; // Found a viable relay, no need to check further
                            }
                        }
                    }
                }
            }
          for (Device device : devices.values()) {
            if (sourceSatellite.getSupportedDevices().contains(device.getDeviceType())) {
                if (canCommunicateDirectly(sourceEntity, device.getInfo(), sourceSatellite.getMaxRange())) {
                    communicableEntities.add(device.getId());
                } else {
                    // Check relay communication with devices
                    for (Satellite relaySatellite : satellites.values()) {
                        if (relaySatellite instanceof RelaySatellite) {
                            if (canCommunicateViaRelay(sourceEntity, device.getInfo(), relaySatellite)) {
                                communicableEntities.add(device.getId());
                                break; // Found a viable relay, no need to check further
                            }
                        }
                    }
                }
            }
        }
    } else if (sourceEntity.getType().equals("HandheldDevice")
                || sourceEntity.getType().equals("LaptopDevice")
                || sourceEntity.getType().equals("DesktopDevice")) {
            // if the sourceEntity is a device
            Device sourceDevice = devices.get(id);
            for (Satellite satellite : satellites.values()) {
                if ("DesktopDevice".equals(sourceDevice.getDeviceType())
                && "StandardSatellite".equals(satellite.getSatelliteType())) {
                    continue; // Skip if the device is a desktop and the satellite is a standard satellite
                }
                // Check direct communication
                if (canCommunicateDirectly(sourceEntity, satellite.getInfo(), satellite.getMaxRange())) {
                    communicableEntities.add(satellite.getId());
                } else {
                    // Check relay communication with every possible relay satellite
                    for (Satellite potentialRelay : satellites.values()) {
                        if (potentialRelay instanceof RelaySatellite) {
                            if (canCommunicateViaRelay(sourceEntity, satellite.getInfo(), potentialRelay)) {
                                communicableEntities.add(satellite.getId());
                                break;
                            }
                        }
                    }
                }
            }
        }
        // Remove duplicates
        return new ArrayList<>(new HashSet<>(communicableEntities));
    }

    private boolean canCommunicateViaRelay(EntityInfoResponse sourceEntity,
        EntityInfoResponse targetEntity, Satellite relaySatellite) {

        boolean sourceToRelayVisible = MathsHelper.isVisible(sourceEntity.getHeight(), sourceEntity.getPosition(),
        relaySatellite.getHeight(), relaySatellite.getPosition());
        boolean relayToTargetVisible = MathsHelper.isVisible(relaySatellite.getHeight(), relaySatellite.getPosition(),
        targetEntity.getHeight(), targetEntity.getPosition());
        boolean sourceInRange = MathsHelper.getDistance(sourceEntity.getHeight(), sourceEntity.getPosition(),
        relaySatellite.getHeight(), relaySatellite.getPosition()) <= relaySatellite.getMaxRange();
        boolean targetInRange = MathsHelper.getDistance(relaySatellite.getHeight(), relaySatellite.getPosition(),
        targetEntity.getHeight(), targetEntity.getPosition()) <= relaySatellite.getMaxRange();

        if (!sourceToRelayVisible || !relayToTargetVisible || !sourceInRange || !targetInRange) {
            return false;
        }
        return true;
    }

    private boolean canCommunicateDirectly(EntityInfoResponse entityOneInfo,
        EntityInfoResponse entityTwoInfo, double entityOneMaxRange) {
        double distance = MathsHelper.getDistance(entityOneInfo.getHeight(),
        entityOneInfo.getPosition(), entityTwoInfo.getHeight(), entityTwoInfo.getPosition());
        boolean isVisible = MathsHelper.isVisible(entityOneInfo.getHeight(),
        entityOneInfo.getPosition(), entityTwoInfo.getHeight(), entityTwoInfo.getPosition());

        if (distance > entityOneMaxRange || !isVisible) {
            return false;
        }
        return true;
    }

    public void sendFile(String fileName, String fromId, String toId) throws FileTransferException {
        // TODO: Task 2 c)
    }

    public void createDevice(String deviceId, String type, Angle position, boolean isMoving) {
        createDevice(deviceId, type, position);
        // TODO: Task 3
    }

    public void createSlope(int startAngle, int endAngle, int gradient) {
        // TODO: Task 3
        // If you are not completing Task 3 you can leave this method blank :)
    }
}
