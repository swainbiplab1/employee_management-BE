package employee.management.exception;

public class DuplicateProjectException extends RuntimeException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DuplicateProjectException(String message) {
        super(message);
    }
}
