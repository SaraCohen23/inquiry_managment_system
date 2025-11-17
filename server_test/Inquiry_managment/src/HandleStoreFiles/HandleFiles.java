package HandleStoreFiles;

import Data.Inquiry;

import java.io.*;
import java.lang.reflect.InvocationTargetException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HandleFiles {

//    public void saveFile(IForSaving forSaving) {
//        Path directoryPath = Paths.get(forSaving.getFolderName());
//        try {
//            if (!Files.exists(directoryPath)) {
//                Files.createDirectories(directoryPath);
//                System.out.println("fILE saved successfully");// יוצר את התיקיה אם היא לא קיימת
//            }
//
//            Path path = directoryPath.resolve(forSaving.getFileName());
//            try (BufferedWriter bf = new BufferedWriter(new FileWriter(path.toFile()))) {
//                bf.write(forSaving.getData());
//            }
//            System.out.println(path + " saved successfully");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

    public void saveFile(IForSaving IforSaving) throws IOException {
        Path filePath = getDirectoryPath(IforSaving);
        Files.createDirectories(filePath.getParent());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath.toFile()))) {
            writer.write(IforSaving.getData());
            System.out.println(" הקובץ נשמר בהצלחה: " + filePath);
        } catch (IOException e) {
            System.out.println(" שגיאה בשמירת הקובץ: " + e.getMessage());
        }
    }

//    public void moveToHistory(IForSaving IforSaving) throws IOException {
//        Path filePath = getDirectoryPath(IforSaving);
//        filePath = Paths.get(filePath.getParent().getParent().toString(), "History." + filePath.getFileName().toString());
//        Files.createDirectories(filePath.getParent());
//
//        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath.toFile()))) {
//            writer.write(IforSaving.getData());
//            System.out.println(" הקובץ נשמר בהצלחה: " + filePath);
//        } catch (IOException e) {
//            System.out.println(" שגיאה בשמירת הקובץ: " + e.getMessage());
//        }
//        deleteFile(IforSaving);
//    }

    public void moveToHistory(IForSaving IforSaving) throws IOException {
        Path originalFilePath = getDirectoryPath(IforSaving);
        String folderName = originalFilePath.getParent().getFileName().toString(); // Question, Request וכו'
        Path historyFolderPath = Paths.get("History", folderName);
        Files.createDirectories(historyFolderPath);
        Path historyPath = historyFolderPath.resolve(originalFilePath.getFileName());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(historyPath.toFile()))) {
            writer.write(IforSaving.getData());
            System.out.println("The file was successfully moved to: " + historyPath);
        } catch (IOException e) {
            System.out.println("Error saving the file: " + e.getMessage());
        }
        deleteFile(IforSaving);
    }

    public void deleteFile(IForSaving forSaving) {
        Path path = Paths.get(forSaving.getFolderName(), forSaving.getFileName());
        try {
            if (Files.exists(path)) {
                Files.delete(path);
                System.out.println(path + " deleted successfully");
            } else {
                throw new FileNotFoundException("File not found: " + path.toString());
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateFile(IForSaving forSaving) throws IOException {
        saveFile(forSaving);
    }

    private String getFileName(IForSaving forSaving) {

        return forSaving.getFileName();
    }

    private Path getDirectoryPath(IForSaving forSaving) {
        return Paths.get(forSaving.getFolderName(), forSaving.getFileName());
    }

    public void saveFiles(List<IForSaving> forSavingList) throws IOException {
        for (IForSaving file : forSavingList) {
            saveFile(file);
        }
    }


public IForSaving readObj(String fileName) throws Exception{
    File f=new File(fileName);
    StringBuilder content = new StringBuilder();

    try (BufferedReader br = new BufferedReader(new FileReader(f))) {
        String line;
        while ((line = br.readLine()) != null) {
            content.append(line).append(System.lineSeparator());
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    String fileContent = content.toString();
    String[] itemsArray = fileContent.split(",");

    // ממירים את המערך ל-ArrayList
    ArrayList<String> itemsList = new ArrayList<>(Arrays.asList(itemsArray));
    Class<?> clazz = Class.forName("Data."+itemsList.get(0));
    IForSaving instance =(IForSaving) clazz.getDeclaredConstructor().newInstance();
    instance.parse(itemsList);
    return instance;
}



}
