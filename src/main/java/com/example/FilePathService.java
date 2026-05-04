package com.example;

import java.io.File;

public class FilePathService {
    // Dung File.separator de tu dong thich nghi voi moi he dieu hanh
    public String getPath(String folder, String filename) {
        return folder + File.separator + filename;
    }
}
