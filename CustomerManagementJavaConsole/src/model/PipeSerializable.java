package model;

public interface PipeSerializable {
    // Interface: đảm bảo đối tượng có thể serialize/deserialize dạng '|' để lưu file
    String toPipeLine();
}
