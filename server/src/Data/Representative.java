package Data;

import HandleStoreFiles.HandleFiles;
import HandleStoreFiles.IForSaving;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class Representative implements IForSaving {
    String name;
    int id;
    public Representative(){}

    public Representative( int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    @Override
    public String getFolderName() {
        return "Representative";
    }

    @Override
    public String getFileName() {
        return String.valueOf(this.id);
    }

    @Override
    public String getData() {
        return "Representative,"+ id+","+name;
    }

    @Override
    public Representative parse(ArrayList<String> dataList) {
        this.id = Integer.parseInt(dataList.get(1));
        this.name = dataList.get(2);
        return this;
    }

    public List<Inquiry> GetAllInquires(){
        List<Inquiry> inquiries = new ArrayList<>();
        String []str={"Question","Request","Complaint"};
        HandleFiles handleFiles = new HandleFiles();
        for (String folder : str) {
            Path directoryPath = Paths.get(folder);
            if (Files.exists(directoryPath) && Files.isDirectory(directoryPath))
                try (DirectoryStream<Path> stream = Files.newDirectoryStream(directoryPath)) {
                    for (Path entry : stream) {
                        if (Files.isRegularFile(entry)) {
                            Inquiry inquiry = (Inquiry) handleFiles.readObj(entry.toString());
                            if (inquiry.representativeId==this.id){
                                inquiries.add(inquiry);
                            }
                        }
                    }

                } catch (IOException e) {
                    System.out.println("Error reading directory: " + e.getMessage());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
        }
        for (String folder : str) {
            Path directoryPath = Paths.get("History."+folder);
            if (Files.exists(directoryPath) && Files.isDirectory(directoryPath))
                try (DirectoryStream<Path> stream = Files.newDirectoryStream(directoryPath)) {
                    for (Path entry : stream) {
                        if (Files.isRegularFile(entry)) {
                            Inquiry inquiry = (Inquiry) handleFiles.readObj(entry.toString());
                            if (inquiry.representativeId==this.id){
                                inquiries.add(inquiry);
                            }
                        }
                    }

                } catch (IOException e) {
                    System.out.println("Error reading directory: " + e.getMessage());
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
        }
        return inquiries;
    }
}
