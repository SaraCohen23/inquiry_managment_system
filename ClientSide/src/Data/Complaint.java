package Data;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Complaint extends Inquiry {
	private static final long serialVersionUID = 1L;
	String assignedBranch ;
	private Scanner scanner;

	public Complaint() {
		super();
	}


	public void fillDataByUser() {
		super.fillDataByUser(scanner);
		System.out.println("write the assignedBranch");
		assignedBranch=scanner.nextLine();
	}

	public void handling(int estimationTime) {
		System.out.println("we are treating your inquiry: <Complaint>number<"+this.code+"> in "+estimationTime+" seconds");
	}


	public String getFolderName() {
		return "Complaint";
	}

	public String getFileName() {
		return this.code.toString();
	}

	public String getData() {
		return className+","+code+","+this.description+","+this.assignedBranch+","+this.creationDate+","+this.dockumentsNames.toString()+","+this.status;
	}

	@Override
	public Inquiry parse(ArrayList<String> dataList) {
		if (dataList.size() < 5) {
			throw new IllegalArgumentException("Not enough data to parse");
		}

		this.className = dataList.get(0);
		this.code = Integer.parseInt(dataList.get(1));
		this.description = dataList.get(2);
		this.assignedBranch = dataList.get(3);
		this.creationDate = LocalDateTime.parse(dataList.get(4), DateTimeFormatter.ISO_LOCAL_DATE_TIME);

		this.dockumentsNames = new ArrayList<>();
		for (int i = 5; i < dataList.size()-1; i++) {
			this.dockumentsNames.add(dataList.get(i));
		}
		this.status = Status.valueOf(dataList.get(6).trim());

		return this;
	}

}

