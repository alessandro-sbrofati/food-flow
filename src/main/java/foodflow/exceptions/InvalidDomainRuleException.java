package foodflow.exceptions;

public class InvalidDomainRuleException extends RuntimeException {
    public InvalidDomainRuleException(String message) {
        super(message);
    }
}
