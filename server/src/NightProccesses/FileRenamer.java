package NightProccesses;

import java.io.File;

public class FileRenamer {
    private String path;
    private String newText;

    public FileRenamer(String path, String newText) {
        this.path = path;
        this.newText = newText;
    }

    public void renameFiles() {
        File[] files = getFilesInDirectory();
        for (File file : files) {
            if (file.isFile()) {
                String newName = newText + file.getName();
                File newFile = new File(file.getParent(), newName);
                file.renameTo(newFile);
            }
        }
    }

    private File[] getFilesInDirectory() {
        File directory = new File(path);
        return directory.listFiles();
    }
}
