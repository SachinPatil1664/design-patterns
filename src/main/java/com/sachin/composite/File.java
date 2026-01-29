package com.sachin.composite;

public class File implements FileSystem{
    private String fileName;

    public File(String fileNama){
        this.fileName = fileNama;
    }
    public void showDetails(){
        System.out.println("File Name " +fileName);
    }
}
