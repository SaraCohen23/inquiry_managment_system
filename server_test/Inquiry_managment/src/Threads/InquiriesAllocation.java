package Threads;
import Business.InquiryManager;
import Data.Inquiry;
import Data.Representative;
import Data.Status;
import HandleStoreFiles.HandleFiles;

import java.util.*;
//צריך לשאול את המורה איך יותר יפה האם באופציות מימוש התור של הנציגים או מהאופצית מימוש הפניות
import static Business.InquiryManager.representatives;
import static Data.Status.TREATED;

public class InquiriesAllocation extends Thread{
   static Map<Representative, Inquiry> match=new HashMap<Representative, Inquiry>();
    public static Map<Representative, Inquiry> getMatch(){
        return match;
    }

    public static void setMatch(Map<Representative, Inquiry> match) {
        InquiriesAllocation.match = match;
    }

    public void MatchInquiryToRepresentative() throws Exception {
                   Representative representative= representatives.remove();
                   InquiryManager.getInstance().q.peek().setRepresentativeId(representative.getId());
                   InquiryManager.getInstance().q.peek().setStatus(TREATED);
                   match.put( representative,InquiryManager.getInstance().q.remove());
    }
    @Override
    public void run() {
        try {
            while (true) {
                if (!InquiryManager.getInstance().q.isEmpty()) {
                    if(InquiryManager.getInstance().q.peek().status == Status.CANCELED){
                        HandleFiles hf=new HandleFiles();
                        hf.moveToHistory(InquiryManager.getInstance().q.remove());
                    }
                    else
                    if (!representatives.isEmpty()) {
                        MatchInquiryToRepresentative();
                    }
                }
            }
        } catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}


