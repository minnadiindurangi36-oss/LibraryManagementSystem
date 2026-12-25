package util;

public class BookValidator {

    public static void validateBookName(String bookName)
            throws InvalidInputException {

        if (bookName == null || bookName.trim().isEmpty()) {

            throw new InvalidInputException(
                    "Book name cannot be empty!"
            );
        }

        if (bookName.length() < 2) {

            throw new InvalidInputException(
                    "Book name must contain at least 2 characters!"
            );
        }

        if (bookName.length() > 100) {

            throw new InvalidInputException(
                    "Book name cannot exceed 100 characters!"
            );
        }

        System.out.println("Book name is valid!");
    }
}