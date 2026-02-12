package com.example.reload_basic_topics;

import android.content.Context;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

/**
 * This instrumented test runs on the Android device to verify the app context.
 */
@RunWith(AndroidJUnit4.class)
public class AppContextTest {
    @Test
    public void verifyAppPackageName() {
        // Retrieve application context
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        
        // Assert that the package name is correct
        assertNotNull("App context should not be null", context);
        assertEquals("com.example.reload_basic_topics", context.getPackageName());
    }
}
