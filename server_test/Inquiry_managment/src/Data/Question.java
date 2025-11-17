package Data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Question extends Inquiry {
	private static final long serialVersionUID = 1L;


	public Question() {
		super();
	}

	@Override
	public void handling(int estimationTime) {
		System.out.println("we are treating your inquiry: <Question>number<"+this.code+">in "+estimationTime+" seconds");
	}

	public String getFolderName() {
		return "Question";
	}

	public String getFileName() {
		return this.code.toString();
	}

	public String getData() {
		return className+","+this.code+","+this.description+","+this.creationDate+","+this.dockumentsNames.toString()+","+this.status;
	}

	@Override
	public Inquiry parse(ArrayList<String> dataList) {
		if (dataList.size() < 5) {
			throw new IllegalArgumentException("Not enough data to parse");
		}

		this.className = dataList.get(0);
		this.code = Integer.parseInt(dataList.get(1));
		this.description = dataList.get(2);
		this.creationDate = LocalDateTime.parse(dataList.get(3), DateTimeFormatter.ISO_LOCAL_DATE_TIME);

		this.dockumentsNames = new ArrayList<>();
		for (int i = 4; i < dataList.size()-1; i++) {
			this.dockumentsNames.add(dataList.get(i));
		}
		this.status = Status.valueOf(dataList.get(5).trim());

		System.out.println(this.status);
		return this;
	}
}
