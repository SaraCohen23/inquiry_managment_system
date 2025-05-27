package Business;

import Data.Representative;
import HandleStoreFiles.HandleFiles;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class RepresentativeManager extends Thread{
    private static final Scanner scanner = new Scanner(System.in);
    HandleFiles handleFiles=new HandleFiles();
    @Override
    public void run(){
        System.out.println("Press: 1-add representative, 2-remove representative, 3-exit");
        Integer choice = scanner.nextInt();
        while (choice!=3){
            if(choice==1){
                System.out.println("enter Tz");
                Integer id=scanner.nextInt();
                System.out.println("enter name");
                String name=scanner.next();
                addNewRepresentative(new Representative(id,name));
            }
            if(choice==2){
                System.out.println("enter Tz");
                Integer id2=scanner.nextInt();
                removeNewRepresentative(id2);
            }
            System.out.println("Press: 1-add representative, 2-remove representative, 3-exit");
            choice=scanner.nextInt();
        }
    }

    public void addNewRepresentative (Representative representative){
        try {
            handleFiles.saveFile(representative);
            System.out.println("נציג נרשם בהצלחה");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void removeNewRepresentative(int representativeId){
        Path path = Paths.get("Representative",String.valueOf(representativeId) );
        try {
            Files.delete(path);
            System.out.println("נציג נמחק בהצלחה");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
