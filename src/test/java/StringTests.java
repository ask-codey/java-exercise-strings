import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Checks every method in Markup, NameFormatter and WordPlay. Each test's name says the values it uses and what it
 * expects, so a failing test tells you exactly which case to look at.
 */
class StringTests {

    @Nested
    @DisplayName("Markup")
    class MarkupTests {

        @Test
        @DisplayName("changeCase(\"Fancy\", false) gives fancy")
        void changeCaseToLower() {
            assertEquals("fancy", Markup.changeCase("Fancy", false));
        }

        @Test
        @DisplayName("changeCase(\"chocolate\", true) gives CHOCOLATE")
        void changeCaseToUpper() {
            assertEquals("CHOCOLATE", Markup.changeCase("chocolate", true));
        }

        @Test
        @DisplayName("changeCase(\"PARTY\", false) gives party")
        void changeCaseCapitalsToLower() {
            assertEquals("party", Markup.changeCase("PARTY", false));
        }

        @Test
        @DisplayName("changeCase(\"PARTY\", true) gives PARTY")
        void changeCaseCapitalsStay() {
            assertEquals("PARTY", Markup.changeCase("PARTY", true));
        }

        @Test
        @DisplayName("createHtml(\"This is a paragraph\", \"p\") gives <p>This is a paragraph</p>")
        void createHtmlParagraph() {
            assertEquals("<p>This is a paragraph</p>", Markup.createHtml("This is a paragraph", "p"));
        }

        @Test
        @DisplayName("createHtml(\"Bold text\", \"strong\") gives <strong>Bold text</strong>")
        void createHtmlStrong() {
            assertEquals("<strong>Bold text</strong>", Markup.createHtml("Bold text", "strong"));
        }

        @Test
        @DisplayName("moreHtml(\"This is a paragraph\", \"p\") gives <p>This is a paragraph</p>")
        void moreHtmlWithContent() {
            assertEquals("<p>This is a paragraph</p>", Markup.moreHtml("This is a paragraph", "p"));
        }

        @Test
        @DisplayName("moreHtml(\"\", \"p\") gives <p />")
        void moreHtmlEmpty() {
            assertEquals("<p />", Markup.moreHtml("", "p"));
        }

        @Test
        @DisplayName("moreHtml(\"\", \"br\") gives <br />")
        void moreHtmlEmptyBreak() {
            assertEquals("<br />", Markup.moreHtml("", "br"));
        }

        @Test
        @DisplayName("createXml(1, \"Belinda Carter\") gives the customer on one line")
        void createXmlBelinda() {
            assertEquals("<customer><id>1</id><name>Belinda Carter</name></customer>",
                    Markup.createXml(1, "Belinda Carter"));
        }

        @Test
        @DisplayName("createXml(42, \"Glen Williamson\") gives the customer on one line")
        void createXmlGlen() {
            assertEquals("<customer><id>42</id><name>Glen Williamson</name></customer>",
                    Markup.createXml(42, "Glen Williamson"));
        }

        @Test
        @DisplayName("formattedXml(1, \"Belinda Carter\") gives four lines, the inner two indented by 2 spaces")
        void formattedXmlBelinda() {
            assertEquals("<customer>\n  <id>1</id>\n  <name>Belinda Carter</name>\n</customer>",
                    Markup.formattedXml(1, "Belinda Carter"));
        }
    }

    @Nested
    @DisplayName("NameFormatter")
    class NameFormatterTests {

        @Test
        @DisplayName("formatFullName(\"Glen\", \"\", \"Williamson\", \"\") gives Glen Williamson")
        void fullNameFirstAndLast() {
            assertEquals("Glen Williamson", NameFormatter.formatFullName("Glen", "", "Williamson", ""));
        }

        @Test
        @DisplayName("formatFullName(\"Glen\", \"Carter\", \"Williamson\", \"\") gives Glen Carter Williamson")
        void fullNameWithMiddle() {
            assertEquals("Glen Carter Williamson", NameFormatter.formatFullName("Glen", "Carter", "Williamson", ""));
        }

        @Test
        @DisplayName("formatFullName(\"Glen\", \"\", \"Williamson\", \"Jr\") gives Glen Williamson, Jr")
        void fullNameWithSuffix() {
            assertEquals("Glen Williamson, Jr", NameFormatter.formatFullName("Glen", "", "Williamson", "Jr"));
        }

        @Test
        @DisplayName("formatFullName(\"Glen\", \"Carter\", \"Williamson\", \"Jr\") gives Glen Carter Williamson, Jr")
        void fullNameWithEverything() {
            assertEquals("Glen Carter Williamson, Jr",
                    NameFormatter.formatFullName("Glen", "Carter", "Williamson", "Jr"));
        }

        @Test
        @DisplayName("createUserName(\"Glen Williamson\") gives glen.williamson")
        void userNameTwoWords() {
            assertEquals("glen.williamson", NameFormatter.createUserName("Glen Williamson"));
        }

        @Test
        @DisplayName("createUserName(\"Glen Carter Williamson\") gives glen.c.williamson")
        void userNameWithMiddle() {
            assertEquals("glen.c.williamson", NameFormatter.createUserName("Glen Carter Williamson"));
        }

        @Test
        @DisplayName("createUserName(\"Glen Williamson, III\") gives glen.williamson")
        void userNameDropsAfterComma() {
            assertEquals("glen.williamson", NameFormatter.createUserName("Glen Williamson, III"));
        }

        @Test
        @DisplayName("reformatName(\"Samuel Black\") gives Black, Samuel")
        void reformatTwoWords() {
            assertEquals("Black, Samuel", NameFormatter.reformatName("Samuel Black"));
        }

        @Test
        @DisplayName("reformatName(\"Lori Bell, PhD\") gives Bell, Lori, PhD")
        void reformatCommaSuffix() {
            assertEquals("Bell, Lori, PhD", NameFormatter.reformatName("Lori Bell, PhD"));
        }

        @Test
        @DisplayName("reformatName(\"Marcus Neuer III\") gives Neuer, Marcus, III")
        void reformatSpaceSuffix() {
            assertEquals("Neuer, Marcus, III", NameFormatter.reformatName("Marcus Neuer III"));
        }

        @Test
        @DisplayName("reformatName(\"Miguel Bennett Jr., MBA\") gives Bennett, Miguel, Jr., MBA")
        void reformatBothSuffixes() {
            assertEquals("Bennett, Miguel, Jr., MBA", NameFormatter.reformatName("Miguel Bennett Jr., MBA"));
        }

        @Test
        @DisplayName("isSameName(\"glen williamson\", \"Glen Williamson\") is true: capitals don't matter")
        void sameNameCapitals() {
            assertEquals(true, NameFormatter.isSameName("glen williamson", "Glen Williamson"));
        }

        @Test
        @DisplayName("isSameName(\"  Glen Williamson \", \"Glen Williamson\") is true: spaces at the ends don't matter")
        void sameNameSpaces() {
            assertEquals(true, NameFormatter.isSameName("  Glen Williamson ", "Glen Williamson"));
        }

        @Test
        @DisplayName("isSameName(\"Glen Williams\", \"Glen Williamson\") is false")
        void sameNameDifferent() {
            assertEquals(false, NameFormatter.isSameName("Glen Williams", "Glen Williamson"));
        }

        @Test
        @DisplayName("isSameName(null, \"Glen Williamson\") is false")
        void sameNameNull() {
            assertEquals(false, NameFormatter.isSameName(null, "Glen Williamson"));
        }

        @Test
        @DisplayName("comesFirst(\"Williamson\", \"Bell\") gives Bell")
        void comesFirstSecond() {
            assertEquals("Bell", NameFormatter.comesFirst("Williamson", "Bell"));
        }

        @Test
        @DisplayName("comesFirst(\"Bell\", \"Black\") gives Bell")
        void comesFirstFirst() {
            assertEquals("Bell", NameFormatter.comesFirst("Bell", "Black"));
        }

        @Test
        @DisplayName("comesFirst(\"black\", \"Bell\") gives Bell: capitals are ignored")
        void comesFirstIgnoresCapitals() {
            assertEquals("Bell", NameFormatter.comesFirst("black", "Bell"));
        }

        @Test
        @DisplayName("comesFirst(\"Bell\", \"bell\") gives the first one, Bell")
        void comesFirstSameName() {
            assertEquals("Bell", NameFormatter.comesFirst("Bell", "bell"));
        }
    }

    @Nested
    @DisplayName("WordPlay (bonus)")
    class WordPlayTests {

        @Test
        @DisplayName("initials(\"Glen Carter Williamson\") gives GCW")
        void initialsThreeWords() {
            assertEquals("GCW", WordPlay.initials("Glen Carter Williamson"));
        }

        @Test
        @DisplayName("initials(\"ohio state\") gives OS")
        void initialsSmallLetters() {
            assertEquals("OS", WordPlay.initials("ohio state"));
        }

        @Test
        @DisplayName("initials(\"Georgia\") gives G")
        void initialsOneWord() {
            assertEquals("G", WordPlay.initials("Georgia"));
        }

        @Test
        @DisplayName("fileExtension(\"season.scores.final.csv\") gives csv")
        void extensionManyDots() {
            assertEquals("csv", WordPlay.fileExtension("season.scores.final.csv"));
        }

        @Test
        @DisplayName("fileExtension(\"photo.png\") gives png")
        void extensionOneDot() {
            assertEquals("png", WordPlay.fileExtension("photo.png"));
        }

        @Test
        @DisplayName("fileExtension(\"README\") gives an empty String")
        void extensionNoDot() {
            assertEquals("", WordPlay.fileExtension("README"));
        }

        @Test
        @DisplayName("maskCardNumber(\"4111111111111111\") gives ************1111")
        void maskSixteen() {
            assertEquals("************1111", WordPlay.maskCardNumber("4111111111111111"));
        }

        @Test
        @DisplayName("maskCardNumber(\"12345678\") gives ****5678")
        void maskEight() {
            assertEquals("****5678", WordPlay.maskCardNumber("12345678"));
        }

        @Test
        @DisplayName("maskCardNumber(\"1234\") gives 1234")
        void maskFour() {
            assertEquals("1234", WordPlay.maskCardNumber("1234"));
        }

        @Test
        @DisplayName("countVowels(\"Georgia\") gives 4")
        void vowelsGeorgia() {
            assertEquals(4, WordPlay.countVowels("Georgia"));
        }

        @Test
        @DisplayName("countVowels(\"Ohio State\") gives 5: the capital O counts")
        void vowelsOhioState() {
            assertEquals(5, WordPlay.countVowels("Ohio State"));
        }

        @Test
        @DisplayName("countVowels(\"rhythm\") gives 0")
        void vowelsNone() {
            assertEquals(0, WordPlay.countVowels("rhythm"));
        }

        @Test
        @DisplayName("isPalindrome(\"racecar\") is true")
        void palindromeRacecar() {
            assertEquals(true, WordPlay.isPalindrome("racecar"));
        }

        @Test
        @DisplayName("isPalindrome(\"Level\") is true: capitals don't matter")
        void palindromeLevel() {
            assertEquals(true, WordPlay.isPalindrome("Level"));
        }

        @Test
        @DisplayName("isPalindrome(\"Georgia\") is false")
        void palindromeGeorgia() {
            assertEquals(false, WordPlay.isPalindrome("Georgia"));
        }

        @Test
        @DisplayName("censor(\"That was a bad call\", \"bad\") gives That was a *** call")
        void censorOnce() {
            assertEquals("That was a *** call", WordPlay.censor("That was a bad call", "bad"));
        }

        @Test
        @DisplayName("censor(\"rain rain go away\", \"rain\") gives **** **** go away")
        void censorTwice() {
            assertEquals("**** **** go away", WordPlay.censor("rain rain go away", "rain"));
        }

        @Test
        @DisplayName("censor(\"sunny day\", \"rain\") gives sunny day")
        void censorNotThere() {
            assertEquals("sunny day", WordPlay.censor("sunny day", "rain"));
        }

        @Test
        @DisplayName("titleCase(\"ohio state buckeyes\") gives Ohio State Buckeyes")
        void titleCaseSmall() {
            assertEquals("Ohio State Buckeyes", WordPlay.titleCase("ohio state buckeyes"));
        }

        @Test
        @DisplayName("titleCase(\"THE BIG GAME\") gives The Big Game")
        void titleCaseCapitals() {
            assertEquals("The Big Game", WordPlay.titleCase("THE BIG GAME"));
        }
    }
}
