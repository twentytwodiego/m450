package org.example;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class SarcelTest {

    private static final double DELTA = 0.01;

    private Sarcel max() {
        return new Sarcel("Max", 25, 175, 70.0);
    }


    @Test
    public void neuerSarcelStartetMitEnergie50UndLevel1() {
        Sarcel s = max();
        assertEquals(50, s.getEnergie());
        assertEquals(1, s.getLevel());
    }


    @Test(expected = IllegalArgumentException.class)
    public void nameNullIstUngueltig() {
        new Sarcel(null, 25, 175, 70.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nameMitEinemZeichenIstUngueltig() {
        new Sarcel("A", 25, 175, 70.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void nameMitMehrAls20ZeichenIstUngueltig() {
        new Sarcel("AAAAAAAAAAAAAAAAAAAAA", 25, 175, 70.0); // 21 Zeichen
    }

    @Test
    public void nameMitGenau2Und20ZeichenIstGueltig() {
        assertEquals("Ab", new Sarcel("Ab", 25, 175, 70.0).getName());
        assertEquals("AAAAAAAAAAAAAAAAAAAA",
                new Sarcel("AAAAAAAAAAAAAAAAAAAA", 25, 175, 70.0).getName()); // 20 Zeichen
    }

    @Test
    public void nameWirdGetrimmt() {
        assertEquals("Max", new Sarcel("  Max  ", 25, 175, 70.0).getName());
    }

    @Test(expected = IllegalArgumentException.class)
    public void nameNachTrimmenZuKurzIstUngueltig() {
        new Sarcel("  A  ", 25, 175, 70.0);
    }


    @Test
    public void alterGrenzenSindGueltig() {
        assertEquals(0, new Sarcel("Max", 0, 175, 70.0).getAlter());
        assertEquals(120, new Sarcel("Max", 120, 175, 70.0).getAlter());
    }

    @Test(expected = IllegalArgumentException.class)
    public void negativesAlterIstUngueltig() {
        new Sarcel("Max", -1, 175, 70.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void alterUeber120IstUngueltig() {
        new Sarcel("Max", 121, 175, 70.0);
    }


    @Test
    public void groesseGrenzenSindGueltig() {
        assertEquals(50, new Sarcel("Max", 25, 50, 70.0).getGroesseCm());
        assertEquals(250, new Sarcel("Max", 25, 250, 70.0).getGroesseCm());
    }

    @Test(expected = IllegalArgumentException.class)
    public void groesseUnter50IstUngueltig() {
        new Sarcel("Max", 25, 49, 70.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void groesseUeber250IstUngueltig() {
        new Sarcel("Max", 25, 251, 70.0);
    }


    @Test
    public void gewichtGrenzenSindGueltig() {
        assertEquals(2.0, new Sarcel("Max", 25, 175, 2.0).getGewichtKg(), DELTA);
        assertEquals(300.0, new Sarcel("Max", 25, 175, 300.0).getGewichtKg(), DELTA);
    }

    @Test(expected = IllegalArgumentException.class)
    public void gewichtUnter2IstUngueltig() {
        new Sarcel("Max", 25, 175, 1.9);
    }

    @Test(expected = IllegalArgumentException.class)
    public void gewichtUeber300IstUngueltig() {
        new Sarcel("Max", 25, 175, 300.1);
    }


    @Test
    public void bmiBeispielAusDerDokumentation() {
        assertEquals(22.9, max().berechneBmi(), DELTA); // 70 kg, 175 cm
    }

    @Test
    public void bmiWirdAufEineNachkommastelleGerundet() {
        // 60 kg, 160 cm -> 23.4375 -> 23.4
        assertEquals(23.4, new Sarcel("Max", 25, 160, 60.0).berechneBmi(), DELTA);
    }

    @Test
    public void bmiKategorieUntergewicht() {
        // 18 kg, 100 cm -> BMI 18.0
        assertEquals("Untergewicht", new Sarcel("Max", 25, 100, 18.0).getBmiKategorie());
    }

    @Test
    public void bmiKategorieGenau18Komma5IstNormalgewicht() {
        // 74 kg, 200 cm -> BMI 18.5
        assertEquals("Normalgewicht", new Sarcel("Max", 25, 200, 74.0).getBmiKategorie());
    }

    @Test
    public void bmiKategorieNormalgewicht() {
        assertEquals("Normalgewicht", max().getBmiKategorie()); // BMI 22.9
    }

    @Test
    public void bmiKategorieUebergewicht() {
        // 27 kg, 100 cm -> BMI 27.0
        assertEquals("Übergewicht", new Sarcel("Max", 25, 100, 27.0).getBmiKategorie());
    }

    @Test
    public void bmiKategorieGenau30IstAdipositas() {
        // 30 kg, 100 cm -> BMI 30.0
        assertEquals("Adipositas", new Sarcel("Max", 25, 100, 30.0).getBmiKategorie());
    }


    @Test
    public void essenGibtProZehnKalorienEineEnergie() {
        Sarcel s = max();
        s.essen(100); // 100 / 10 = 10 Energie
        assertEquals(60, s.getEnergie());
    }

    @Test
    public void energieSteigtNieUeber100() {
        Sarcel s = max();
        s.essen(1000000);
        assertEquals(100, s.getEnergie());
    }

    @Test
    public void energieBleibtBei100AuchWennNochMehrGegessenWird() {
        Sarcel s = max();
        s.essen(500); // 50 + 50 = genau 100
        s.essen(10);  // +1 -> darf nicht 101 werden
        assertEquals(100, s.getEnergie());
    }

    @Test(expected = IllegalArgumentException.class)
    public void essenMitNullKalorienIstUngueltig() {
        max().essen(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void essenMitNegativenKalorienIstUngueltig() {
        max().essen(-10);
    }


    @Test
    public void trainierenKostetEineEnergieProZweiMinuten() {
        Sarcel s = max();
        s.trainieren(20); // Kosten 10
        assertEquals(40, s.getEnergie());
    }

    @Test
    public void proVolle30MinutenSteigtDasLevelUmEins() {
        Sarcel s = max();
        s.trainieren(60); // 60 / 30 = 2 Level -> Level 3
        assertEquals(3, s.getLevel());
    }

    @Test
    public void unter30MinutenGibtKeinLevel() {
        Sarcel s = max();
        s.trainieren(29);
        assertEquals(1, s.getLevel());
    }

    @Test
    public void genauGenugEnergieReichtAus() {
        Sarcel s = max(); // Energie 50
        s.trainieren(100); // Kosten genau 50
        assertEquals(0, s.getEnergie());
    }

    @Test
    public void zuWenigEnergieWirftIllegalStateExceptionUndAendertNichts() {
        Sarcel s = max(); // Energie 50
        try {
            s.trainieren(102); // Kosten 51
        } catch (IllegalStateException erwartet) {
            assertEquals(50, s.getEnergie());
            assertEquals(1, s.getLevel());
            return;
        }
        throw new AssertionError("IllegalStateException erwartet");
    }

    @Test(expected = IllegalArgumentException.class)
    public void trainierenMitNullMinutenIstUngueltig() {
        max().trainieren(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void trainierenMitNegativenMinutenIstUngueltig() {
        max().trainieren(-5);
    }

    @Test
    public void levelSteigtNieUeber10() {
        Sarcel s = max();
        for (int i = 0; i < 3; i++) {
            s.essen(1000000);
            s.trainieren(200); // je 6 Level
        }
        assertEquals(10, s.getLevel());
    }


    @Test
    public void geburtstagErhoehtDasAlterUmEins() {
        Sarcel s = max();
        s.hatGeburtstag();
        assertEquals(26, s.getAlter());
    }

    @Test
    public void alterSteigtNieUeber120() {
        Sarcel s = new Sarcel("Max", 120, 175, 70.0);
        s.hatGeburtstag();
        assertEquals(120, s.getAlter());
    }


    @Test
    public void beschreibungMehrereJahre() {
        assertEquals("Sarcel Max (25 Jahre, Level 1)", max().getBeschreibung());
    }

    @Test
    public void beschreibungEinJahr() {
        assertEquals("Sarcel Max (1 Jahr, Level 1)",
                new Sarcel("Max", 1, 175, 70.0).getBeschreibung());
    }
}