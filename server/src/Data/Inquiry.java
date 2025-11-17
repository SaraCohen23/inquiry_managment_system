package Data;

import HandleStoreFiles.IForSaving;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;



public  abstract class Inquiry extends Thread implements IForSaving, Serializable  {
	private static final long serialVersionUID = 1L;
	//Scanner scanner=new Scanner(System.in);

	static Integer nextCodeVal = 0;

	public Integer code ;
	String description;
	public LocalDateTime creationDate ;
	List <String>dockumentsNames;
	String className;
	public Status status;
	int representativeId;

	public Inquiry() {
		code=nextCodeVal++;
		creationDate=LocalDateTime.now();
		getClassName();
		this.status=Status.OPEN;
	}

	public void setRepresentativeId(int representativeId) {
		this.representativeId = representativeId;
	}

	public void fillDataByUser(Scanner scanner) {

			System.out.println("write the description");
			description = scanner.nextLine();
			dockumentsNames = new ArrayList<String>();
			System.out.println("write a document name or exit");
			String dock = scanner.nextLine();
			while (!dock.equals("exit")) {
				dockumentsNames.add(dock);
				System.out.println("write a document name or exit");
				dock = scanner.nextLine();
			}

	}


	public void getClassName(){
		className=this.getClass().getSimpleName();
	}

	public abstract void handling(int estimationTime) ;
	public abstract Inquiry parse(ArrayList<String> dataList);
	public abstract String getData();

	public static void loadNextCodeVal() {
		Path path = Paths.get("nextCodeVal.txt");
		if (Files.exists(path)) {
			try (BufferedReader reader = new BufferedReader(new FileReader(path.toFile()))) {
				String line = reader.readLine();
				if (line != null) {
					nextCodeVal = Integer.parseInt(line);
				}
			} catch (IOException | NumberFormatException e) {
				e.printStackTrace();
			}
		}
	}

	public static void saveNextCodeVal() {
		Path path = Paths.get("nextCodeVal.txt");
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(path.toFile()))) {
			writer.write(nextCodeVal.toString());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public int getRepresentativeId(){
		return representativeId;
	}

	public void setStatus(Status status) {
		this.status = status;
	}
}