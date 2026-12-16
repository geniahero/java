package com.epam.pharmacy;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class AppTest {

    @Test
    public void mainShouldRun() {
        App.main(new String[0]);
    }

    @Test
    public void appShouldBeInstantiable() {
        assertNotNull(new App());
    }
}
