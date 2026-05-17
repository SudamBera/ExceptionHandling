package exceptionallprogram;

public class cardBlockException extends RuntimeException {

	
	@Override
	public String getMessage() {
		
		return "your card is block please visit nearest branch";
	}
	
	
}
