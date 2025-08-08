public class Main {
    public static void main(String[] args) {

        Book bookOne = new Book("War and Peace", 1997, new Author("Lev", "Tolstoy", 4), 1250);
        System.out.println(bookOne.isBig());
        System.out.println(bookOne.matches("idiot"));
        System.out.println(bookOne.matches("War and Peace"));
        System.out.println(bookOne.matches("Lev Tolstoy"));
        System.out.println(bookOne.matches("Lev Netolstoy"));
        System.out.println(bookOne.estimatePrice());
    }
}