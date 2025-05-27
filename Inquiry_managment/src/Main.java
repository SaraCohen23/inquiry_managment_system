import Business.InquiryManager;
import Business.RepresentativeManager;
import Server.InquiryManagerServer;

public class Main {
    public static void main(String[] args) throws Exception {
        //b//
//		InquiryHandling handling1 = new InquiryHandling();
//		Thread handling2 = new InquiryHandling();
//		InquiryHandling handling3 = new InquiryHandling();
//		InquiryHandling handling4 = new InquiryHandling();
//        handling1. createInquiry();
//      //  handling2.createInquiry();
//        handling3.createInquiry();
//        handling4.createInquiry();
//
//		// first running
//		handling1.start();
//	  //handling2.start();
//		handling3.start();
//		handling4.start();
//		// second running
////		handling1.run();
////	//	handling2.run();
////		handling3.run();
////		handling4.run();

        //d//
//        InquiryHandling[]inn=new InquiryHandling[5];
//        for(int i=0;i<5;i++) {
//            inn[i]=new InquiryHandling();
//            inn[i].createInquiry();
//
//        }
//        for(int i=0;i<5;i++) {
//            inn[i].start();
//        }


        //e//
//		InquiryManager inquiryManager =  InquiryManager.getInstance();
//		inquiryManager.inquiryCreation();
//		inquiryManager.processInquiryManager();
        RepresentativeManager representativeManager=new RepresentativeManager();
        representativeManager.run();

		InquiryManagerServer ims = new InquiryManagerServer();
		ims.startServer();



//		FileCleaner fc=new FileCleaner("RequestInquiries", 30);
//		fc.start();
//
//		BackgroundTask b=new BackgroundTask("QuestionInquiries","aaa");
//		b.start();

    }

}
