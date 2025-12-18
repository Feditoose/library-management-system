package library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Эти строки не скомпилируются - Book нет в ветке
        // library.addBook(new Book(1, "Война и мир", "Л.Н. Толстой", 1869, "978-5-17-090335-2"));
        // library.addBook(new Book(2, "Преступление и наказание", "Ф.М. Достоевский", 1866, "978-5-17-090336-9"));
        // library.addBook(new Book(3, "Анна Каренина", "Л.Н. Толстой", 1877, "978-5-17-090337-6"));

        System.out.println("Библиотека создана");
        System.out.println("Класс Book будет добавлен после rebase");
    }
}