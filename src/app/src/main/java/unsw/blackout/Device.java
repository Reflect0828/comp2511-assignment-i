package unsw.blackout;

import unsw.utils.Angle;
import unsw.utils.MathsHelper;
import java.util.HashMap;
import java.util.Map;
import unsw.response.models.EntityInfoResponse;
import unsw.response.models.FileInfoResponse;

public abstract class Device {
    protected String id;
    protected Angle position;
    protected Map<String, String> files;

    public Device(String id, Angle position) {
        this.id = id;
        this.position = position;
        this.files = new HashMap<>();
    }

    public void addFile(String filename, String content) {
        files.put(filename, content);
    }

    public abstract String getDeviceType();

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

        return new EntityInfoResponse(this.id, this.position, MathsHelper.RADIUS_OF_JUPITER,
        getDeviceType(), fileInfoMap);
    }

    public String getId() {
        return this.id;
    }

    public abstract int getCommunicationRange();
}
