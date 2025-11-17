import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;


public class Main {
    public static void main(String[] args) throws IOException {

        InquiryManagerClient imc=new InquiryManagerClient();
        imc.start();
    }
}