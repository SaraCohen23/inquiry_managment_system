package NightProccesses;

public class BackgroundTask extends Thread {

    private String path;
    private String textToPrepend;

    public BackgroundTask(String path, String textToPrepend) {
        this.path = path;
        this.textToPrepend = textToPrepend;
    }

    public void run() {
        prependTextToFiles();
    }

    private void prependTextToFiles() {
        FileRenamer renamer = new FileRenamer(path, textToPrepend);
        renamer.renameFiles();
    }
}
