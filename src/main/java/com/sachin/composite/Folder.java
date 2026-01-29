package com.sachin.composite;

import java.util.ArrayList;
import java.util.List;

public class Folder implements  FileSystem{
    private String folderName;
    private List<FileSystem> files = new ArrayList<>();
    public Folder(String folderName){
        this.folderName = folderName;
    }
    public void addFile(FileSystem fileSystem){
        files.add(fileSystem);
    }
    @Override
    public void showDetails() {
        System.out.println("Folder Name" +folderName);
        for (FileSystem system : files){
            system.showDetails();
        }
    }
}
