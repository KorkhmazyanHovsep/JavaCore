package bookexamples.chapter13;

import java.io.File;
import java.io.IOException;

public class FileDemo {
    public static void main(String[] args) throws IOException {
        File dir = new File("demo_dir");
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File file = new File(dir, "notes.txt");
        if (file.createNewFile()) {
            System.out.println("Created: " + file.getAbsolutePath());
        }

        System.out.println("Name: " + file.getName());
        System.out.println("Is file: " + file.isFile());
        System.out.println("Size (bytes): " + file.length());

        String[] entries = dir.list();
        if (entries != null) {
            for (String entry : entries) {
                System.out.println("Entry: " + entry);
            }
        }
    }
}
