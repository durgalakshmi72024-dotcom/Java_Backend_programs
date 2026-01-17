package day20.gmailexception;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
public class MainFunction {
	public void inputMethod() {
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader (isr);
		String mail=null;
		System.out.println(" enter the no");
	      try {
			mail = br.readLine();
		} catch (IOException e) {
			System.out.println(e);
		}
		Trigger v = new Trigger();
		try {
			v.checkMail(mail);
		} catch (GmailException e) {
			System.out.println(e);
		}finally {
			try {
				isr.close();
				br.close();
			} catch (IOException e) {
				System.out.println(e);
		}

	}
	}
	public static void main(String[] args) {
		
		MainFunction c = new MainFunction();
				
			c.inputMethod();
		
	}
	}

