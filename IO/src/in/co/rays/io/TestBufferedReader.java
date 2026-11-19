package in.co.rays.io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TestBufferedReader  {
	public static void main(String[] args) throws IOException{
		BufferedReader file=new BufferedReader(new FileReader("C:/Users/Admin/Desktop/TestFileReader.txt"));
		String line=file.readLine();
		while(line!=null) {
			System.out.println(line);
			line=file.readLine();
		}
		file.close();
	}

}
