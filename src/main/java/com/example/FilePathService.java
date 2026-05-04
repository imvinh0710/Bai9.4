package com.example;

public class FilePathService {
    // Co tinh dung dau gach cheo nguoc cua Windows de gay loi tren Linux/macOS
    public String getPath(String folder, String filename) {
        return folder + "\\" + filename;
    }
}
