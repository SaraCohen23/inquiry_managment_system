package Threads;

import Business.InquiryHandling;
import Business.InquiryManager;
import Data.Inquiry;
import Data.Status;
import HandleStoreFiles.HandleFiles;
import Data.Representative;
import java.io.IOException;

import static Threads.InquiriesAllocation.getMatch;
import static Threads.InquiriesAllocation.setMatch;

public class Simulation  extends Thread{
    @Override
    public void run() {
        while(true) {
            if (!getMatch().isEmpty()) {
                Representative rep = getMatch().keySet().iterator().next();
                Inquiry inquiry = getMatch().get(rep);


                getMatch().remove(rep);
                inquiry.setStatus(Status.HISTORY);
                 InquiryHandling i= new InquiryHandling(inquiry);
                i.start();
                System.out.println("הבקשה טופלה בהצלחה");

                InquiryManager.addRepresentative( rep.getId());

            }
        }
    }
}
