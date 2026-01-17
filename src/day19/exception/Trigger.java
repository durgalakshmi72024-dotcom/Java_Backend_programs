package day19.exception;

public class Trigger{
	public void passwordlength (String Pass) throws PassLen  {
		
	
	if (Pass.length() >= 8) {
		System.out.println("You've succesfully created the password");
	}else {
		throw new PassLen();
	}
	}
}
