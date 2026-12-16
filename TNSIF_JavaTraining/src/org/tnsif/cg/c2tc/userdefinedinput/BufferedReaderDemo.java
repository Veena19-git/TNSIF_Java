package org.tnsif.cg.c2tc.userdefinedinput;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderDemo {

	public static void main(String[] args) throws IOException {
		BufferedReader br=new BufferedReader(new FileReader(\"C:\\Users\\veena\\Desktop\\Password, TNSIF.txt"));
		String data=" ";
		
		while((data=br.readLine())!=null)
		{
			System.out.println(data);
		}
		br.close();
	}

}
