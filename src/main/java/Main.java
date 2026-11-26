/*
 * Exercise: Strings
 *
 * Try your methods here: change the values and run the program to see what they return.
 * Run it with:               java src/main/java/Main.java   (or the Run arrow beside main in IntelliJ)
 * Check every method with:   ./mvnw test
 */
public class Main {

    public static void main(String[] args) {
        System.out.println(Markup.createHtml("This is a paragraph", "p"));
        System.out.println(Markup.formattedXml(1, "Belinda Carter"));
        System.out.println(NameFormatter.createUserName("Glen Carter Williamson"));
        System.out.println(NameFormatter.reformatName("Lori Bell, PhD"));
        System.out.println(WordPlay.initials("Glen Carter Williamson"));
    }
}
