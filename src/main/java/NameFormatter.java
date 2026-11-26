/**
 * Formatting, rearranging and comparing people's names.
 */
public class NameFormatter {

    /*
     * You're given the parts of a name. Return the full name.
     * The first and last names always have a value. The middle
     * name and the suffix may be empty (""): leave them out,
     * with no extra spaces.
     *
     * formatFullName("Glen", "", "Williamson", "") -> "Glen Williamson"
     * formatFullName("Glen", "Carter", "Williamson", "") -> "Glen Carter Williamson"
     * formatFullName("Glen", "", "Williamson", "Jr") -> "Glen Williamson, Jr"
     * formatFullName("Glen", "Carter", "Williamson", "Jr") -> "Glen Carter Williamson, Jr"
     */
    public static String formatFullName(String firstName, String middleName, String lastName, String suffix) {
        return "";
    }

    /*
     * Every new employee gets a username: their first and last
     * names in lowercase, with a period between them. If they
     * have a middle name, its first letter goes in the middle.
     * Anything after a comma (such as ", III") is left out.
     *
     * createUserName("Glen Williamson") -> "glen.williamson"
     * createUserName("Glen Carter Williamson") -> "glen.c.williamson"
     * createUserName("Glen Williamson, III") -> "glen.williamson"
     */
    public static String createUserName(String fullName) {
        return "";
    }

    /*
     * The company website lists people last name first.
     * A name here is a first name and a last name, sometimes
     * followed by a suffix: after a space ("III") or after a
     * comma (", PhD"). Keep everything after a comma as it is.
     *
     * reformatName("Samuel Black") -> "Black, Samuel"
     * reformatName("Lori Bell, PhD") -> "Bell, Lori, PhD"
     * reformatName("Marcus Neuer III") -> "Neuer, Marcus, III"
     * reformatName("Miguel Bennett Jr., MBA") -> "Bennett, Miguel, Jr., MBA"
     */
    public static String reformatName(String fullName) {
        return "";
    }

    /*
     * A sign-in form checks the name a person typed against the
     * name on file. They match when the letters are the same,
     * whatever the capitals, after the spaces at the ends of
     * the typed name are taken off. A typed name that is null
     * (nothing was sent) never matches.
     *
     * isSameName("glen williamson", "Glen Williamson") -> true
     * isSameName("  Glen Williamson ", "Glen Williamson") -> true
     * isSameName("Glen Williams", "Glen Williamson") -> false
     * isSameName(null, "Glen Williamson") -> false
     */
    public static boolean isSameName(String typed, String onFile) {
        return false;
    }

    /*
     * Return whichever of two last names comes first in
     * alphabetical order, ignoring capitals. When the two are
     * the same apart from capitals, return the first one.
     *
     * comesFirst("Williamson", "Bell") -> "Bell"
     * comesFirst("Bell", "Black") -> "Bell"
     * comesFirst("black", "Bell") -> "Bell"
     * comesFirst("Bell", "bell") -> "Bell"
     */
    public static String comesFirst(String lastName, String otherLastName) {
        return "";
    }
}
