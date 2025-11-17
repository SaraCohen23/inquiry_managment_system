package HandleStoreFiles;

import Data.Inquiry;

import java.util.ArrayList;

public interface IForSaving {

    public  String getFolderName();
    public  String getFileName();
    public  String getData();
    public Inquiry parse(ArrayList<String> dataList);

}