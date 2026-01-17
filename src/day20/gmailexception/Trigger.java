package day20.gmailexception;

public class Trigger {
		public void checkMail(String mail) throws GmailException {
			if( mail.contains("@") && mail.contains(".")) {
				int v1=mail.indexOf("@");
				int v2 = mail.indexOf(".");
				if(v1 !=0 && v2 > v1 + 1 && v2 !=mail.length()-1) {
					System.out.println("valid mail");
				}else {
					throw new GmailException();
				}
				 
			}else {
				throw new GmailException();
			}
		}
		}


