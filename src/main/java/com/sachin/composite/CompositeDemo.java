package com.sachin.composite;

public class CompositeDemo {
    public static void main(String[] args) {
        File file1 = new File("A.txt");
        File file2 = new File("B.pdf");
        Folder folder = new Folder("Ganga");
        folder.addFile(file1);
        folder.addFile(file2);
        folder.showDetails();
    }
}
