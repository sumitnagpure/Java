package day9.exceptions;

public class DuplicatePRNException extends Exception{
	private static final long serialVersionUID = 1L;

	public DuplicatePRNException(String message) {
		super(message);
	}
}
