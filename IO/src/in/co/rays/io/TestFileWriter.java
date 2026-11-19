package in.co.rays.io;

import java.io.FileWriter;
import java.io.IOException;

public class TestFileWriter {
	
	public static void main(String[] args) throws IOException {
		FileWriter file=new FileWriter("/C://Users//Admin//Desktop//TestFileReader.txt",true);
		 
		file.write("you learn java");
		System.out.println("You successfully write in file");
		
		file.close();
	}

}
