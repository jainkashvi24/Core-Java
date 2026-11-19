package in.co.rays.io;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class TestBufferedWriter {
	
	public static void main(String[] args) throws IOException {
		BufferedWriter file=new BufferedWriter(new FileWriter("/C://Users//Admin//Desktop//TestFileReader.txt",true));
        file.newLine();
		file.write("you learn java");
        file.newLine();
        file.write("Now we will write a java program");
        file.newLine();
		System.out.println("java file write successfully");

        file.close();
	}

}
