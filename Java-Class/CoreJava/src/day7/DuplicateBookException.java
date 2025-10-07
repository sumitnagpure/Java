package day7;

public class DuplicateBookException extends Exception{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DuplicateBookException(String s) {
		System.out.println("Exception due to "+s);
	}

}
