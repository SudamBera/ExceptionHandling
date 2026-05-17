package exceptionallprogram;

public class FinallykeywordDemo {
	
	public static int demo() {
        try {
            System.out.println("Inside try block");
            
            System.exit(0);
            return 0;  // return from try
            
            
            
        } catch (Exception e) {
            System.out.println("Inside catch block");
            return 1;
            
            
        } finally {
            System.out.println("Inside finally block (always executes)");
        }
    }

    public static void main(String[] args) {
        System.out.println("Returned value: " + demo());
    	
    	
    	
    	//FinallykeywordDemo FK = new FinallykeywordDemo();
    	
    	//FK.demo();
    	
    }

}
