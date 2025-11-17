package ClientServer;

import Data.Inquiry;

import java.io.Serializable;
import java.util.List;

public class ResponseData implements Serializable {

    public  String massage;
    public ResponseStatus  status;
    public Object[] result;

    public ResponseData(String massage,ResponseStatus  status,Object ...result){
        this.massage=massage;
        this.status=status;
        this.result=result;
    }

    public void Print() {
        System.out.print(" status: " + status+"massage: " + massage  );
        if(result!=null){
            System.out.println(" result: ");
            for (Object obj : result) {
                if (obj instanceof Inquiry inquiry) {
                    System.out.println(inquiry.getData());
                } else {
                    System.out.println( obj);
                }
            }
        }
    }
}
