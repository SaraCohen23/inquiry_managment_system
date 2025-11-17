
package NightProccesses;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class FileCleaner extends Thread {

    String directoryPath;
    int days;

    public FileCleaner(String directoryPath, int days){
        this.directoryPath = directoryPath;
        this.days = days;
    }

    public void run() {
        File directory = new File(this.directoryPath);
        if (!directory.isDirectory()) {
            System.out.println("The provided path is not a directory.");
            return;
        }

        long targetTime = System.currentTimeMillis() - (this.days * 24 * 60 * 60 * 1000); // Current time minus days in milliseconds

        File[] files = directory.listFiles();
        if (files != null) {
            for (File file : files) {
                try {
                    BasicFileAttributes attrs = Files.readAttributes(file.toPath(), BasicFileAttributes.class);
                    Instant creationTime = attrs.creationTime().toInstant();
                    LocalDateTime creationDateTime = LocalDateTime.ofInstant(creationTime, ZoneId.systemDefault());

                    // Check if the file was created exactly days ago
                    if (creationDateTime.toInstant(ZoneId.systemDefault().getRules().getOffset(creationDateTime)).toEpochMilli() >= targetTime &&
                            creationDateTime.toInstant(ZoneId.systemDefault().getRules().getOffset(creationDateTime)).toEpochMilli() < targetTime + (24 * 60 * 60 * 1000)) {
                        if (file.delete()) {
                            System.out.println("Deleted: " + file.getName());
                        } else {
                            System.out.println("Failed to delete: " + file.getName());
                        }
                    }
                } catch (IOException e) {
                    System.out.println("Error reading attributes for file: " + file.getName());
                    e.printStackTrace();
                }
            }
        }
    }
}