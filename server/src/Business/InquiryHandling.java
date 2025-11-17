package Business;

import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

import Data.Complaint;
import Data.Inquiry;
import Data.Question;
import Data.Request;
import HandleStoreFiles.HandleFiles;

public class InquiryHandling extends Thread {
	private static final Scanner scanner = new Scanner(System.in);
	private Random rand = new Random();
	private Inquiry currentInquiry;

	public InquiryHandling(Inquiry currentInquiry) {
		super();
		this.currentInquiry = currentInquiry;
		if (currentInquiry instanceof Question)
			Thread.currentThread().setPriority(MAX_PRIORITY);
	}

	public InquiryHandling() {
		super();
	}

//	public void createInquiry() {
//		System.out.println("Press: 1-question, 2-request, 3-complaint");
//		Integer choice = scanner.nextInt();
//		switch (choice) {
//			case 1:
//				currentInquiry = new Question();
//				break;
//			case 2:
//				currentInquiry = new Request();
//				break;
//			case 3:
//				currentInquiry = new Complaint();
//				break;
//			default:
//				System.out.println("Invalid choice. Defaulting to Inquiry.");
//		}
//	}

	public void run() {
		int estimationTime = rand.nextInt(1, 5);
		if (currentInquiry instanceof Request)
			estimationTime = rand.nextInt(10, 15);
		else if (currentInquiry instanceof Complaint)
			estimationTime = rand.nextInt(20, 40);

		currentInquiry.handling(estimationTime);

		try {
			if (Thread.activeCount() > 10 && estimationTime > 5) {
				Thread.yield();
			}
			Thread.sleep(estimationTime * 1000);
		} catch (InterruptedException e) {
			// Consider logging instead of printing the stack trace
			e.printStackTrace();
		}

		//
		HandleFiles hf=new HandleFiles();
        try {
            hf.moveToHistory(currentInquiry);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
