package Day2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class reverseTest {

    @Test
    public void testReverse_NormalString() {
        String input = "hello";
        String expected = "olleh";
        String actual = stringReverse.reverse(input);
        Assert.assertEquals(actual, expected, "Test Failed for Normal String");
    }

    @Test
    public void testReverse_NullInput() {
        String input = null;
        String actual = stringReverse.reverse(input);
        Assert.assertNull(actual, "Null input should return null");
    }

    @Test
    public void testReverse_EmptyString() {
        String input = "";
        String expected = "";
        String actual = stringReverse.reverse(input);
        Assert.assertEquals(actual, expected, "Empty string should return empty string");
    }

    @Test
    public void testReverse_SingleChar() {
        String input = "A";
        String expected = "A";
        String actual = stringReverse.reverse(input);
        Assert.assertEquals(actual, expected, "Single character string should be same when reversed");
    }

    @Test
    public void testReverse_SpecialCharacters() {
        String input = "123! abc";
        String expected = "cba !321";
        String actual = stringReverse.reverse(input);
        Assert.assertEquals(actual, expected, "Special characters should be reversed correctly");
    }
}
