package file_handling;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

	public static void main(String[] args) throws IOException{
		// TODO Auto-generated method stub
//		File file = new File("IEM");
//		System.out.println(file.exists()); //it is use to check the directory or file is already existed or not
//		
//		file.mkdir();//it is used to create the directory
//		System.out.println(file.exists());
//		
//		System.out.println(file.isDirectory()); // used to check the value which is provided as argument is directory or not
//		
//		System.out.println(file.isFile()); //check the value which is provided as argument is file or not
//		
//		String [] listoffileorfolders = file.list(); // it is used to list out all the directories and files which are in specified path
//		int count =0;
//		for(String fileorfoldername: listoffileorfolders) {
//			System.out.println(fileorfoldername);
//			count++;
//		}
//		System.out.println("Total files or folder: "+count);
//		
//
//		
//		
//		File file2 = new File(file,"demo2.txt");
//		try {
//			file2.createNewFile();
//			
//		}catch(IOException e) {
//			e.printStackTrace();
//		}
//	FileWriter file1 = new FileWriter("C:\\Users\\setuk\\OneDrive\\Desktop\\Trainning\\advanced_jav\\IEM\\demo.txt");
//		
//		file1.write(97);
//		file1.write("My name is setu");
//		char [] c = {'j','h','a'};
//		file1.write(c);
//		
//		file1.flush();
//		file1.close();
//		
//		FileReader fileReader =
//				new FileReader("IEM\\demo.txt");  // filereader is the class which is used to read the data from the files
//		int i = fileReader.read();
//		
//		while(i!=-1) {
//			System.out.print((char)i);
//			i =fileReader.read();
//		}
//		
//		fileReader.close();
		
		
		
//		FileWriter writer =  new FileWriter("IEM\\demo1.txt");
//		BufferedWriter bufferwriter = new BufferedWriter(writer);
////		
//		bufferwriter.write(100);
//		bufferwriter.newLine();
//		bufferwriter.write("MY name is setu");
//		bufferwriter.newLine();
//		char [] c = {'a','b','c'};
//		bufferwriter.write(c);
//		
//		bufferwriter.flush();
//		bufferwriter.close();
		
		
		FileReader fileReader1 =
				new FileReader("IEM\\demo1.txt"); 
		BufferedReader bufferreader =  new BufferedReader(fileReader1);
		
		
//		int i = bufferreader.read();
//		
//		while(i!=-1) {
//			System.out.print((char)i);
//			i =bufferreader.read();
//		}
//	                ORRRRR
		
		String i = bufferreader.readLine();
		while(i!=null) {
			System.out.println(i);
			i = bufferreader.readLine();
		}
		
		
		bufferreader.close();
	
		
	}

}
