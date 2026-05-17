package exceptionallprogram;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Practice {
	public void readFile() {
		FileInputStream fis = null;
		try {
			fis = new FileInputStream(
					"C:/Users/sudam.bera/Desktop/chhutu/Automation Testing Study material/collection_framework.txt");
		} catch (FileNotFoundException e) {
		}
		int content;
		try {
			while ((content = fis.read()) != -1) {
				System.out.print((char) content);
			}
		} catch (IOException ioe) {
		}
	}
	public static void main(String[] args) {
		Practice p = new Practice();
		p.readFile();
	}

}
