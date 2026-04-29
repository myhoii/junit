package b_Money;

public class AccountDoesNotExistException extends Exception {
	static final long serialVersionUID = 1L;
	public AccountDoesNotExistException() {
        super();
    }

    public AccountDoesNotExistException(String message) {
        super(message);
    }
}
