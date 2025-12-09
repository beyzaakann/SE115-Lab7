public class BookDemo {
    public static void main(String[] args) {
        Book b1 = new Book("abc", 270);
        Book b2 = b1;
        b2.addPages(20);
        //Because b1 and b2 each refer to the same object in memory. There is only one object in memory
        b1.printBook();
        b2.printBook();
        Book b3 = new Book("abc", 270);
        System.out.println(b1 == b3); // false because b1 and b3 are different objects.
        System.out.println("Is titles equal?  " + b1.title.equals(b3.title));
        System.out.println("Is pages equal?  " + (b1.pages == b3.pages));
    }
}
