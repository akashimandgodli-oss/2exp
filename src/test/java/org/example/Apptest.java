package org.example;

import org.junit.Assert;
import org.junit.Test;
public class Apptest {


    @Test
    public void testAdd() {
        App app = new App();
        int result = app.add(3, 2);
        System.out.println("Running test 3+2 = " + result);

        Assert.assertEquals(5, result);
    }
}
