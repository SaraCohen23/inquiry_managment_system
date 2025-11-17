import ClientServer.InquiryManagerActions;
import ClientServer.RequestData;
import ClientServer.ResponseData;
import ClientServer.ResponseStatus;
import Data.Complaint;
import Data.Inquiry;
import Data.Question;
import Data.Request;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.*;
import java.io.IOException;
import java.net.Socket;

public class InquiryManagerClient {
    private Socket connectToServer;
    private ObjectOutputStream out;
    private ObjectInputStream in;
    private final Scanner scanner = new Scanner(System.in);

    public InquiryManagerClient() throws IOException {
        connectToServer = new Socket("localhost", 5000);
        out = new ObjectOutputStream(connectToServer.getOutputStream());
        in = new ObjectInputStream(connectToServer.getInputStream());
    }

    public void start() {
        int choice;
        while (true) {
            try {
                System.out.println("\npress for client" +
                        "1-all inquiries, 2-add inquiry, 3-see the represantetive,4-cancel the inquiry,7-history,8-see statuss," +
                        "\nfor representative: ,5-add represantative, 6-exit represantative,"+
                        "\n9-exit");
                System.out.print("Your choice: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.nextLine(); // Clear the invalid input
                    continue; // Continue to the next iteration
                }
                choice = scanner.nextInt();
                scanner.nextLine(); // Clear the newline character

                if (choice == 9) {
                    sendRequest(new RequestData(InquiryManagerActions.EXIT));
                    break;
                }

                RequestData requestData;
                switch (choice) {
                    case 1:
                        requestData = new RequestData(InquiryManagerActions.ALL_INQUIRY);
                        break;
                    case 2:
                        requestData = createInquiry();
                        break;
                    case 3:
                        requestData = getId(InquiryManagerActions.GET_REPRESENTATIVE);
                        break;
                    case 4:
                        requestData = getId(InquiryManagerActions.CANCEL_INQUIRY);
                        break;
                    case 5:
                        requestData = getId(InquiryManagerActions.ADD_REPRESENTATIVE);
                        break;
                    case 6:
                        requestData = getId(InquiryManagerActions.EXIT_REPRESENTATIVE);
                        break;
                    case 7:
                        requestData = history();
                        break;
                    case 8:
                        requestData = getId(InquiryManagerActions.INQUIRY_STATUS);
                        break;

                    default:
                        System.out.println("Invalid choice.");
                        continue;
                }

                sendRequest(requestData);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        try {
            connectToServer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private RequestData history() {
        RequestData requestData;
        System.out.println("enter the month and year");
        int month=scanner.nextInt();
        int year=scanner.nextInt();
        List<Object> params = new ArrayList<>();
        params.add(month);
        params.add(year);
        requestData =new RequestData(InquiryManagerActions.INQUIRIES_BY_MONTH,params);
        return requestData;
    }
    private RequestData getId(InquiryManagerActions action) {
        RequestData requestData;
        System.out.println("enter  id");
        int id=scanner.nextInt();
        List<Object> params = new ArrayList<>();
        params.add(id);
        requestData =new RequestData(action,params);
        return requestData;
    }


    private void sendRequest(RequestData requestData) throws IOException, ClassNotFoundException {
        out.writeObject(requestData);
        out.flush();
        ResponseData response = (ResponseData) in.readObject();
        response.Print();
    }

    private RequestData createInquiry() {
        Inquiry inquiry = null;
        System.out.println("Press: 1-question, 2-request, 3-complaint");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> inquiry = new Question();
            case 2 -> inquiry = new Request();
            case 3 -> inquiry = new Complaint();
            default -> System.out.println("Invalid type. Defaulting to base Inquiry.");
        }
        if (inquiry != null)
            inquiry.fillDataByUser(scanner);

        List<Object> params = new ArrayList<>();
        params.add(inquiry);
        return new RequestData(InquiryManagerActions.ADD_INQUIRY, params);
    }
}
