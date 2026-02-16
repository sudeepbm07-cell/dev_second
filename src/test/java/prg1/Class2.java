package prg1;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Class2 {

    @Test
    public void testPass() {
        Assert.assertEquals(Class2.display(75), "Pass");
    }

    @Test
    public void testFail() {
        Assert.assertEquals(Class2.display(40), "Fail");
    }

    @Test
    public void testInvalid() {
        Assert.assertEquals(Class2.display(-10), "invalid");
    }
}
