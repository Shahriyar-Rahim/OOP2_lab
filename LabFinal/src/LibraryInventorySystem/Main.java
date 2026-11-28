package LibraryInventorySystem;

import java.io.StringReader;

class InvalidIsbnException extends Exception {
    public InvalidIsbnException(String message) {
        super(message);
    }
}

class DuplicateBookException extends Exception {
    public DuplicateBookException(String message) {
        super(message);
    }
}

class InvalidYearException extends Exception {
    public InvalidYearException(String message) {
        super(message);
    }
}

class Book {
    private final String isbn;
    private final String title;
    private final int publishYear;

    public Book(String isbn, String title, String year) throws InvalidIsbnException, InvalidYearException, NumberFormatException {
        if(isbn == null || isbn.length() < 10 || isbn.length() > 13) {
            throw new InvalidIsbnException("ISBN must be 10 to 13 (got " + (isbn == null ? 0 : isbn.length()) + ")");
        }
        if(title == null || title.isBlank()) {
            throw new IllegalArgumentException("Book titile cannot be empty");
        }
        if(isbn.contains("|") || title.contains("|")) {
            throw new IllegalArgumentException("ISBN and TITLE can not contain '|'");
        }

        int pyear = Integer.parseInt(year);

        if(pyear < 1900 || pyear > 2026) {
            throw new InvalidYearException("Publication year must be between 1900 and 2026 (got " + pyear + ")");
        }

        this.isbn = isbn;
        this.title = title;
        this.publishYear = pyear;
    }

    
}

public class Main {

}
