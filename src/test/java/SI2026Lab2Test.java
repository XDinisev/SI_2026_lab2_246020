import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SI2026Lab2Test {

    private Library setupLibrary() {
        Library library = new Library();
        library.addBook(new Book("Clean Code", "Robert Martin", "Programming"));
        library.addBook(new Book("The Hobbit", "J.R.R. Tolkien", "Fantasy"));
        return library;
    }

    // 5 Every Statement за searchBookByTitle
    @Test
    void searchBookByTitleEveryStatementTest() {
        Library library = setupLibrary();

        // 1. Празен наслов
        assertThrows(IllegalArgumentException.class, () -> library.searchBookByTitle(""));

        // 2. Книга која не постои во листата
        assertNull(library.searchBookByTitle("Non Existing Book"));

        // 3. Книга која постои и е достапна
        List<Book> results = library.searchBookByTitle("Clean Code");
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("Clean Code", results.get(0).getTitle());
    }

    // 7
    @Test
    void borrowBookEveryBranchTest() {
        Library library = setupLibrary();

        // 1. Празен влез
        assertThrows(IllegalArgumentException.class, () -> library.borrowBook("", "Author"));

        // 2. Книгата не е пронајдена во библиотеката
        assertThrows(RuntimeException.class, () -> library.borrowBook("Unknown Book", "Unknown Author"));

        // 3. Книгата е најдена и успешно изнајмена
        library.borrowBook("Clean Code", "Robert Martin");
        // Проверка дали сега е изнајмена
        assertNull(library.searchBookByTitle("Clean Code"));

        // 4. Книгата е најдена, но веќе е изнајмена
        assertThrows(RuntimeException.class, () -> library.borrowBook("Clean Code", "Robert Martin"));
    }

    // 9 Multiple Condition за if (book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed()) во searchBookByTitle
    @Test
    void searchBookByTitleMultipleConditionTest() {
        Library library = new Library();
        Book book = new Book("Java", "Author", "Tech");
        library.addBook(book);

        // Насловот се совпаѓа и не е изнајмена
        assertNotNull(library.searchBookByTitle("Java"));

        // Насловот се совпаѓа, но е изнајмена
        book.setBorrowed(true);
        assertNull(library.searchBookByTitle("Java"));

        // Насловот не се совпаѓа
        assertNull(library.searchBookByTitle("Python"));
    }

    // 9 Multiple Condition за if (title.isEmpty() || author.isEmpty()) во borrowBook
    @Test
    void borrowBookMultipleConditionTest() {
        Library library = setupLibrary();

        // Title е празен
        assertThrows(IllegalArgumentException.class, () -> library.borrowBook("", "Author"));

        // Title не е празен, но Author е празен
        assertThrows(IllegalArgumentException.class, () -> library.borrowBook("Java", ""));

        // Ниту едно не е празно
        // Фрла RuntimeException бидејќи книгата ја нема, но важно е дека го поминува првиот If
        assertThrows(RuntimeException.class, () -> library.borrowBook("Java", "Author"));
    }
}