package com.example;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class ExamTest {

    private static final float DELTA = 0.01f;

    @Test
    public void vollePunktzahlGibtNote6() {
        assertEquals(6.0f, Exam.note((byte) 10, (byte) 10), DELTA);
    }

    @Test
    public void nullPunkteGibtNote1() {
        assertEquals(1.0f, Exam.note((byte) 0, (byte) 10), DELTA);
    }

    @Test
    public void halbePunktzahlGibtNote3Komma5() {
        assertEquals(3.5f, Exam.note((byte) 5, (byte) 10), DELTA);
    }

    @Test
    public void ergebnisIstKeineGanzzahlDivision() {
        // 1/3 * 5 + 1 = 2.67
        assertEquals(2.67f, Exam.note((byte) 1, (byte) 3), DELTA);
    }

    @Test
    public void maximalerByteWertFunktioniert() {
        assertEquals(6.0f, Exam.note((byte) 127, (byte) 127), DELTA);
    }

    @Test(expected = IllegalArgumentException.class)
    public void moeglichePunkteNullWirftIllegalArgumentException() {
        Exam.note((byte) 5, (byte) 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void negativeErzieltePunkteSindUngueltig() {
        Exam.note((byte) -5, (byte) 10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void negativeMoeglichePunkteSindUngueltig() {
        Exam.note((byte) 5, (byte) -10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void mehrErzieltAlsMoeglichIstUngueltig() {
        Exam.note((byte) 11, (byte) 10);
    }
}