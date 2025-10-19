package com.diyipingce.data;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RandomHelperTest {
    @Test
    void testGetIntWithMinAndMax() {
        int min = 10;
        int max = 20;
        int result = RandomHelper.getInt(min, max);
        assertTrue(result >= min && result <= max);
    }

    @Test
    void testGetIntWithMax() {
        int max = 100;
        int result = RandomHelper.getInt(max);
        assertTrue(result >= 0 && result <= max);
    }

    @Test
    void testGetIntWithoutParams() {
        int result = RandomHelper.getInt();
        // noinspection all
        assertTrue(result >= 0 && result <= Integer.MAX_VALUE);
    }

    @Test
    void testGetDoubleWithMinAndMax() {
        double min = 10.0;
        double max = 20.0;
        double result = RandomHelper.getDouble(min, max);
        assertTrue(result >= min && result <= max);
    }

    @Test
    void testGetDoubleWithMax() {
        double max = 100.0;
        double result = RandomHelper.getDouble(max);
        assertTrue(result >= 0.0 && result <= max);
    }

    @Test
    void testGetDoubleWithoutParams() {
        double result = RandomHelper.getDouble();
        assertTrue(result >= 0.0 && result <= Double.MAX_VALUE);
    }

    @Test
    void testGetFractionalPart() {
        double result = RandomHelper.getFractionalPart();
        assertTrue(result >= 0.0 && result < 1.0);
    }

    @Test
    void testGetElementFromArray() {
        String[] arr = {"apple", "banana", "cherry"};
        String result = RandomHelper.getElement(arr);
        assertTrue(Arrays.asList(arr).contains(result));
    }

    @Test
    void testGetElementFromNullArray() {
        // noinspection all
        String result = RandomHelper.getElement((String[]) null);
        assertNull(result);
    }

    @Test
    void testGetElementFromList() {
        List<String> list = Arrays.asList("apple", "banana", "cherry");
        String result = RandomHelper.getElement(list);
        assertTrue(list.contains(result));
    }

    @Test
    void testGetElementFromNullList() {
        // noinspection all
        String result = RandomHelper.getElement((List<String>) null);
        assertNull(result);
    }
}
