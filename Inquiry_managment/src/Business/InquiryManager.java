package Business;
import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;
import Data.*;
import HandleStoreFiles.HandleFiles;
public class InquiryManager {
	Scanner scanner=new Scanner(System.in);
	private Inquiry currentInquiry;
	public final static Queue<Inquiry>q=new ConcurrentLinkedQueue<Inquiry>();
	public final static Queue<Representative> representatives=new ConcurrentLinkedQueue<Representative>();
	private static InquiryManager instance;
	public static int nextCodeVal;
	private InquiryManager() throws Exception {
		nextCodeVal=0;
		LoadFiles();
	}
	public static InquiryManager getInstance() throws Exception {
		if(instance==null)
		 instance=new InquiryManager();
		return instance;
	}
//	public void inquiryCreation() throws IOException {
//		HandleFiles hf=new HandleFiles();
//		String choice="";
//		while(!choice.equals("exit")) {
//			System.out.println("Press :1-question,2-request, 3-complaint or exit");
//			choice=scanner.nextLine();
//			switch(choice) {
//				case "1":currentInquiry=new Question();
//					break;
//				case "2":currentInquiry=new Request();
//					break;
//				case "3":currentInquiry=new Complaint();
//			}
//			if(!choice.equals("exit")) {
//				currentInquiry.fillDataByUser();
//				q.add(currentInquiry);
//				hf.saveFile(currentInquiry);
//			}
//		}
//	}
	public void processInquiryManager() {
		while(!q.isEmpty()) {
			Inquiry currentInquiry=q.remove();
			InquiryHandling i=new InquiryHandling(currentInquiry);
			i.start();
		}

	}
	public void LoadFiles() throws Exception {
		String []str={"Question","Request","Complaint"};
		HandleFiles handleFiles = new HandleFiles();
		for (String folder : str) {
			Path directoryPath = Paths.get(folder);
			if (Files.exists(directoryPath) && Files.isDirectory(directoryPath))
				try (DirectoryStream<Path> stream = Files.newDirectoryStream(directoryPath)) {
					for (Path entry : stream) {
						if (Files.isRegularFile(entry)) {
							Inquiry inq=(Inquiry) handleFiles.readObj(entry.toString());
							//UpdateNextCodeVal(inq.getCode());
							System.out.println("loaded:"+entry);
							nextCodeVal++;
							q.add(inq);
						}
					}
				} catch (IOException e) {
					System.out.println("Error reading directory: " + e.getMessage());
				}
		}
	}
	public List<Inquiry> getAllInquiries(){
		return q.stream().toList();
	}
	public List<Inquiry> getInquiriesByMonth(int month,int year){
		List<Inquiry> l=new ArrayList<>();
		String []str={"Question","Request","Complaint"};
		HandleFiles handleFiles = new HandleFiles();
		for (String folder : str) {
			Path directoryPath = Paths.get("History", folder);
			if (Files.exists(directoryPath) && Files.isDirectory(directoryPath))
				try (DirectoryStream<Path> stream = Files.newDirectoryStream(directoryPath)) {
					for (Path entry : stream) {
						if (Files.isRegularFile(entry)) {
							Inquiry inquiry = (Inquiry) handleFiles.readObj(entry.toString());
							System.out.println(inquiry.creationDate.getMonth().toString());
							if (inquiry.creationDate.getMonthValue()==month &&
									inquiry.creationDate.getYear()==year) {
								l.add(inquiry);
							}
						}
					}
				} catch (IOException e) {
					System.out.println("Error reading directory: " + e.getMessage());
				} catch (Exception e) {
					throw new RuntimeException(e);
				}
		}
		return l;
	}
	public Status getInquirieyStatus(int inquiryId) throws IOException {
		//מחפש בהיסטוריה ומחזיר סטטוס-history/cancel
		String[] str = {"Question", "Request", "Complaint"};
		HandleFiles handleFiles = new HandleFiles();
		for (String folder : str) {
			Path directoryPath = Paths.get("History", folder);
			if (Files.exists(directoryPath) && Files.isDirectory(directoryPath))
				try (DirectoryStream<Path> stream = Files.newDirectoryStream(directoryPath)) {
					for (Path entry : stream) {
						if (Files.isRegularFile(entry)) {
							Inquiry inquiry = (Inquiry) handleFiles.readObj(entry.toString());
							if (inquiry.code == inquiryId) {
								return inquiry.status;
							}
						}
					}
				} catch (Exception e) {
                    throw new RuntimeException(e);
                }
        }
		//מחפש בתור הפניות ומחזיר סטטוס-open
		for(Inquiry inquiry:q){
			if (inquiry.code == inquiryId) {
				return inquiry.status;
			}
		}
		//מחזיר treated
		return  Status.TREATED;
	}
	public int addInquiry(Inquiry currentInquiry) throws IOException {
		    currentInquiry.code=nextCodeVal++;
			q.add(currentInquiry);
			HandleFiles handleFiles = new HandleFiles();
			handleFiles.saveFile(currentInquiry);
			return currentInquiry.code;
	}
	public static void addRepresentative(int id){
		File file=new File("Representative\\"+id);
		if(file.exists()){
			HandleFiles handleFiles=new HandleFiles();
			try {
				representatives.add((Representative)handleFiles.readObj("Representative\\"+id));
				System.out.println("נציג נוסף בהצלחה");
			} catch (Exception e) {
				throw new RuntimeException(e);
			}
		}
		else {
			System.out.println("לא נמצא נציג עם ה-id שהוזן");
		}
	}
	public void removeRepresentative(int id){
		for(Representative r:representatives){
			if(r.getId()==id){
				representatives.remove(r);
				System.out.println("נציג הוסר בהצלחה");
			}
		}
	}

	public Inquiry CancelInquiry(int inquiryId) throws IOException {
		Inquiry i=null;
		for(Inquiry inquiry:q){
			if(inquiry.code==inquiryId){
				inquiry.setStatus(Status.CANCELED);
				i=inquiry;
			}
		}
		return i;
	}
	public int getRepresentative (int inquiryId){
		for(Inquiry inquiry:q){
			if(inquiry.code==inquiryId){
				return inquiry.getRepresentativeId();
			}
		}
		return -1;
	}

}


