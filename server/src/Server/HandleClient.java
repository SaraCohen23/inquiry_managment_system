package Server;

import Business.InquiryManager;
import Business.RepresentativeManager;
import ClientServer.InquiryManagerActions;
import ClientServer.RequestData;
import ClientServer.ResponseData;
import ClientServer.ResponseStatus;
import Data.Inquiry;
import Data.Representative;
import Data.Status;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;

public class HandleClient extends Thread {
    private final Socket clientSocket;
    private ObjectInputStream in;
    private ObjectOutputStream out;

    public HandleClient(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {
        try {
            out = new ObjectOutputStream(clientSocket.getOutputStream());
            in = new ObjectInputStream(clientSocket.getInputStream());

            while (true) {
                RequestData requestData = (RequestData) in.readObject();
                ResponseData responseData = handleRequest(requestData);
                out.writeObject(responseData);
                out.flush();

                if (requestData.action == InquiryManagerActions.EXIT) break;
            }

        } catch (Exception e) {
            System.out.println("Client disconnected or error occurred: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private ResponseData handleRequest(RequestData requestData) {
        try {
            switch (requestData.action) {
                case ADD_INQUIRY -> {
                    Object param = requestData.getParams().get(0);
                    if (param instanceof Inquiry inquiry) {
                        int id=InquiryManager.getInstance().addInquiry(inquiry);
                        return new ResponseData("Inquiry created", ResponseStatus.SUCCESS,id);
                    }
                    return new ResponseData("Invalid parameter", ResponseStatus.FAIL);
                }

                case ALL_INQUIRY -> {
                    List<Inquiry> inquiries = InquiryManager.getInstance().getAllInquiries();
                    return new ResponseData("All inquiries", ResponseStatus.SUCCESS, inquiries.toArray());
                }

                case INQUIRIES_BY_MONTH -> {
                    int month = (int) requestData.getParams().get(0);
                    int year = (int) requestData.getParams().get(1);
                    List<Inquiry> inquiries = InquiryManager.getInstance().getInquiriesByMonth(month,year);
                    return new ResponseData("get inquiries by month", ResponseStatus.SUCCESS, inquiries.toArray());
                }

                case INQUIRY_STATUS -> {
                    int inquiryId = (int) requestData.getParams().get(0);
                    Status status = InquiryManager.getInstance().getInquirieyStatus(inquiryId);
                    return new ResponseData("get inquiriy status", ResponseStatus.SUCCESS, status);
                }

                case ADD_REPRESENTATIVE -> {
                    int representativeId = (int) requestData.getParams().get(0);
                    InquiryManager.getInstance().addRepresentative(representativeId);
                    return new ResponseData("add representative", ResponseStatus.SUCCESS, null);
                }

                case EXIT_REPRESENTATIVE -> {
                    int representativeId = (int) requestData.getParams().get(0);
                    InquiryManager.getInstance().removeRepresentative(representativeId);
                    return new ResponseData("exit representative", ResponseStatus.SUCCESS, null);
                }

                case CANCEL_INQUIRY -> {
                    int inquiryId = (int) requestData.getParams().get(0);
                   Inquiry i= InquiryManager.getInstance().CancelInquiry(inquiryId);
                    return new ResponseData("cancel inquiry", ResponseStatus.SUCCESS, i);
                }

                case GET_REPRESENTATIVE -> {
                    int inquiryId = (int) requestData.getParams().get(0);
                    int representativeId= InquiryManager.getInstance().getRepresentative(inquiryId);
                    return new ResponseData("get representative", ResponseStatus.SUCCESS, representativeId);
                }
                case EXIT -> {
                    return new ResponseData("Goodbye", ResponseStatus.SUCCESS);
                }

                default -> {
                    return new ResponseData("Unknown action", ResponseStatus.FAIL);
                }
            }
        } catch (Exception e) {
            return new ResponseData("Server error: " + e.getMessage(), ResponseStatus.FAIL);
        }
    }
}
