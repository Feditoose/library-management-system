public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Добавление книг
        library.addBook(new Book(1, "Война и мир",
                "Л.Н. Толстой", 1869, "978-5-17-090335-2"));
        library.addBook(new Book(2, "Преступление и наказание",
                "Ф.М. Достоевский", 1866, "978-5-17-090336-9"));
        library.addBook(new Book(3, "Анна Каренина",
                "Л.Н. Толстой", 1877, "978-5-17-090337-6"));

        System.out.println("=== Все книги в библиотеке ===");

        System.out.println("\n=== Поиск книг Толстого ===");
        var tolstoysBooks = library.findBooksByAuthor("Л.Н. Толстой");
        for (Book book : tolstoysBooks) {
            System.out.println(book);
        }

        System.out.println("\n=== Выдача книги ID 1 ===");
        if (library.borrowBook(1)) {
            System.out.println("Книга успешно выдана");
        } else {
            System.out.println("Не удалось выдать книгу");
        }

        System.out.println("\n=== Возврат книги ID 1 ===");
        if (library.returnBook(1)) {
            System.out.println("Книга успешно возвращена");
        } else {
            System.out.println("Не удалось вернуть книгу");
        }

        System.out.println("\n=== Доступные книги ===");
        var availableBooks = library.getAvailableBooks();
        for (Book book : availableBooks) {
            System.out.println(book);
        }

        System.out.println("\n=== Журнал операций ===");
        library.printOperationLog();
    }
}