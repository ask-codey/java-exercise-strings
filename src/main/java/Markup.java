/**
 * Turning data into markup: HTML for web pages and XML for other programs.
 */
public class Markup {

    /*
     * Convert a word to all uppercase or all lowercase letters.
     * toUpperCase says which.
     *
     * changeCase("Fancy", false) -> "fancy"
     * changeCase("chocolate", true) -> "CHOCOLATE"
     * changeCase("PARTY", false) -> "party"
     * changeCase("PARTY", true) -> "PARTY"
     */
    public static String changeCase(String word, boolean toUpperCase) {
        return "";
    }

    /*
     * Web pages are written in HTML, which is made of elements
     * (also called tags) like this:
     *
     * <p>your content here</p>
     *
     * The element's name, here p for paragraph, goes in an
     * opening tag <p> and a closing tag </p>, with the content
     * between them.
     *
     * Return the HTML for the content and element name given.
     *
     * createHtml("This is a paragraph", "p") -> "<p>This is a paragraph</p>"
     * createHtml("Bold text", "strong") -> "<strong>Bold text</strong>"
     */
    public static String createHtml(String content, String elementName) {
        return "";
    }

    /*
     * In XML, an element with no content can close itself: <p />
     * (A real web page writes <p></p>; this exercise uses the XML way.)
     *
     * Return a self-closing element when the content is empty,
     * and the usual HTML otherwise.
     *
     * moreHtml("This is a paragraph", "p") -> "<p>This is a paragraph</p>"
     * moreHtml("", "p") -> "<p />"
     */
    public static String moreHtml(String content, String elementName) {
        return "";
    }

    /*
     * XML looks like HTML, but you choose the element names
     * yourself, to describe your data:
     *
     * <customer><id>1</id><name>Belinda Carter</name></customer>
     *
     * Return a customer's XML, on one line, like the example.
     *
     * createXml(1, "Belinda Carter") -> "<customer><id>1</id><name>Belinda Carter</name></customer>"
     */
    public static String createXml(int id, String name) {
        return "";
    }

    /*
     * XML on one line is hard to read. Return it with each
     * element on its own line (use \n for a new line), and
     * the inner elements indented by 2 spaces:
     *
     * <customer>
     *   <id>1</id>
     *   <name>Belinda Carter</name>
     * </customer>
     *
     * There's no new line after </customer>.
     */
    public static String formattedXml(int id, String name) {
        return "";
    }
}
