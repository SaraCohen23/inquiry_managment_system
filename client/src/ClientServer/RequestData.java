package ClientServer;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class RequestData implements Serializable {
    public InquiryManagerActions  action;
    private List<Object> params;

    public List<Object> getParams(){return this.params;}

    public void setParams(List<Object>params){this.params=params;}

    public RequestData(InquiryManagerActions action, List<Object> params) {
        this.action = action;
        this.params = params;
    }

    // בנאי לפעולות ללא פרמטרים
    public RequestData(InquiryManagerActions action) {
        this.action = action;
        this.params = new ArrayList<>(); // או אפשר גם this.params = null;
    }
}




