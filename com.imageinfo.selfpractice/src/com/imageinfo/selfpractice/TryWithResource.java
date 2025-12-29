package com.imageinfo.selfpractice;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;


public class TryWithResource {

	public static void main(String[] args) {
		
//		try (FileWriter writer=new FileWriter("Hello.txt")){
//			writer.write("Hello, this is my first file!\n");
//	        writer.write("This is line 2.\n");
//	        writer.write("End of file.");
//	        System.out.println("File created and text written successfully!");
//		}catch(Exception e) {
//			e.printStackTrace();
//		}
//		
		try (BufferedReader br=new BufferedReader(new FileReader("Hello.txt"))){
			String line;
			while((line = br.readLine()) != null) {
				System.out.println(line);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
