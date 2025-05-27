package TestSaveFile;

import Data.Inquiry;
import HandleStoreFiles.IForSaving;

import java.util.ArrayList;

public class PersonForTestSaving implements IForSaving {

    String id;
    String name;


    PersonForTestSaving(String id,String name){
        this.id=id;
        this.name=name;
    }

    public String getFolderName() {
        return getClass().getPackageName();
    }

    @Override
    public String getFileName() {
        return getClass().getSimpleName()+id;
    }

    @Override
    public String getData() {
        return id+" "+name;
    }

    @Override
    public Inquiry parse(ArrayList<String> dataList) {
        return null;
    }
}
