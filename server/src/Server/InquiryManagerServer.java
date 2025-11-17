package Server;

import Threads.InquiriesAllocation;
import Threads.Simulation;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class InquiryManagerServer {
    ServerSocket myServer;
    public InquiryManagerServer(){
        try {
            myServer=new ServerSocket(5000);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void startServer() throws IOException {
        while (true) {
            Socket socket = myServer.accept();
            System.out.println("connected");
            HandleClient handleClient = new HandleClient(socket);
            handleClient.start();


            InquiriesAllocation inquiriesAllocation=new InquiriesAllocation();
            inquiriesAllocation.start();
            Simulation simulation=new Simulation();
            simulation.start();
        }
    }
    public void stop() throws IOException {
        myServer.close();
    }

}
