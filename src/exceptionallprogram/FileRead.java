package exceptionallprogram;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
public class FileRead {
	public  void fileReadException() {
FileInputStream fis = null;
		 try {
			 fis= new FileInputStream("\"C:\\Chhutu\\Marriage Calculation.xlsx\"");
		 }catch(FileNotFoundException e){
	 } 
		int content ;
				try {
					while((content=fis.read())!=-1) {
				System.out.print((char) content);
			}
		}catch(IOException ioe) {
		}
	}
	public static void main(String[] args) {
		FileRead p = new FileRead();
		p.fileReadException();
	}
}
