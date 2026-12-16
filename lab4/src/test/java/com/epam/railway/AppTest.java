package com.epam.railway;

import static org.junit.Assert.assertNotNull;
import org.junit.Test;

public class AppTest 
{
    @Test
    public void mainShouldRunWithDataFile() {
        App.main(new String[0]);
    }

    @Test
    public void appShouldBeInstantiable() {
        assertNotNull(new App());
    }
}
