import java.io.Serializable;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;

/**
 * TODO 档案文件类
 * @author 53473
 */
public class Document implements Serializable {
    private String id;
    private String creator;
    private Timestamp timestamp;
    private String description;
    private String filename;

    public Document(String id, String creator, Timestamp timestamp, String description, String filename) {
        super();
        this.id = id;
        this.creator = creator;
        this.timestamp = timestamp;
        this.description = description;
        this.filename=filename;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    public String getDescription() {
        return description;
    }

    public  void setDescription(String description) {
        this.description = description;
    }

    public String getFileName() {
        return filename;
    }

    public void setFileName(String filename) {
        this.filename = filename;
    }

    public String getFormattedDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formattedDate = sdf.format(timestamp);
        return formattedDate;
    }

    public String getFileDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss");
        String formattedDate = sdf.format(timestamp);
        return formattedDate;
    }

    @Override
    public String toString() {
        return "id:" + id +"    creator:" + creator + "    time:" + getFormattedDate() + "    filename:" + filename
                + "\ndescription:" + description ;
    }

    public String toFileString() {
        return "id:" + id +"    creator:" + creator + "    time:" + getFileDate() + "    filename:" + filename
                + "\ndescription:" + description ;
    }
}