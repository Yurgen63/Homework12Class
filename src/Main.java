//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Author author1 = new Author("Kenneth", "Grahame");
        Author author2 = new Author("Rudyard", "Kipling");
        Book book1 = new Book("The Wind in the Willows", author1, 1908);
        Book book2 = new Book("The Jungle Book", author2, 1894);
        System.out.println("Title:" +book1.getTitle()+" , Author: "+ book1.getAuthor().getFirstName()+ " " +book1.getAuthor().getLastName()+" , Year:"+book1.getPublicationYear());
        System.out.println("Title:" +book2.getTitle()+" , Author: "+ book2.getAuthor().getFirstName()+ " " +book2.getAuthor().getLastName()+" , Year:"+book2.getPublicationYear());
        book2.setPublicationYear(1896);
        System.out.println("Updated Year of Publication for: " + book1.getTitle() + " - " + book1.getPublicationYear());
    }
}