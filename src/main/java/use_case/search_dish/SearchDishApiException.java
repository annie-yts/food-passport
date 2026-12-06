package use_case.search_dish;

/**
 * Reports that the dish search service failed, so the user can enter the dish manually.
 */
public class SearchDishApiException extends RuntimeException {

    /**
     * Creates the exception.
     *
     * @param message what went wrong
     * @param cause   the underlying failure
     */
    public SearchDishApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
