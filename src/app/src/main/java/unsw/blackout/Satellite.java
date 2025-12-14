package unsw.blackout;

import unsw.utils.Angle;
import java.util.HashMap;
import java.util.Map;
import unsw.response.models.EntityInfoResponse;
import unsw.response.models.FileInfoResponse;
import java.util.List;

public abstract class Satellite {
    protected String id;
    protected Angle position;
    protected double height;
    protected Map<String, String> files;
    protected double angularVelocity;

    public Satellite(String id, double height, Angle position) {
        this.id = id;
        this.height = height;
        this.position = position;
        this.files = new HashMap<>();
    }

    public void addFile(String filename, String content) {
        files.put(filename, content);
    }

    public abstract String getSatelliteType();

    public EntityInfoResponse getInfo() {
        Map<String, FileInfoResponse> fileInfoMap = new HashMap<>();
        for (Map.Entry<String, String> fileEntry : this.files.entrySet()) {
            String filename = fileEntry.getKey();
            String fileData = fileEntry.getValue();

            boolean isFileComplete = true;
            int fileSize = fileData.length();
            FileInfoResponse fileInfo = new FileInfoResponse(filename, fileData, fileSize, isFileComplete);
            fileInfoMap.put(filename, fileInfo);
        }

        return new EntityInfoResponse(this.id, this.position, this.height, getSatelliteType(), fileInfoMap);
    }

    protected void setAngularVelocity(double linearVelocity) {
        this.angularVelocity = linearVelocity / this.height;
    }

    public String getId() {
        return this.id;
    }

    public abstract double getMaxRange();

    public abstract void updatePosition();

    public abstract List<String> getSupportedDevices();

    public double getHeight() {
        return this.height;
    }

    public Angle getPosition() {
        return this.position;
    }
}
