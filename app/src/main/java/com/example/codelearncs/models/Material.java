package com.example.codelearncs.models;

public class Material {

    private String fileName;
    private String fileUri;

    public Material(String fileName, String fileUri) {
        this.fileName = fileName;
        this.fileUri = fileUri;
    }

    public String getFileName() {
        return fileName;
    }

    public String getFileUri() {
        return fileUri;
    }
}