package com.leangsim.phoneshope.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;

public class GeneralUtilsTest {

    @Test
    public void testToIntegerList(){
        //Given
        List<String> names = List.of("Kim","Meyo","Jimly");
        //When
        List<Integer> list = GeneralUtils.toIntegerList(names);
        //Then
        //[3,4,5]
        assertEquals(3, list.size());
        assertEquals(3,list.get(0));
        assertEquals(4,list.get(1));
        assertEquals(5,list.get(2));
    }

    @Test
    public void testGetEvenNumber(){
        //Given
        List<Integer> list = List.of(4,5,3,20,6,8);
        //When
        List<Integer> evenNumbers = GeneralUtils.getEvenNumber(list);
        //Then
        assertEquals(4,evenNumbers.size());
        assertEquals(4, evenNumbers.get(0));

    }
}