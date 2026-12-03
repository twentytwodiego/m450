package org.example;

/**
 * Ein Sarcel, den man selbst erstellt.
 * Man gibt ihm einen Namen, ein Alter, eine Grösse und ein Gewicht.
 * Danach kann man ihn essen und trainieren lassen, Geburtstag feiern
 * und seinen BMI berechnen.
 *
 * Anforderungen:
 * <ul>
 *   <li>Name: wird getrimmt, danach 2 bis 20 Zeichen lang, nicht null.</li>
 *   <li>Alter: 0 bis 120 Jahre.</li>
 *   <li>Grösse: 50 bis 250 cm.</li>
 *   <li>Gewicht: 2.0 bis 300.0 kg.</li>
 *   <li>Ungültige Werte im Konstruktor werfen eine IllegalArgumentException.</li>
 *   <li>Ein neuer Sarcel startet mit Energie 50 und Level 1.</li>
 *   <li>Energie liegt immer zwischen 0 und 100, Level zwischen 1 und 10.</li>
 * </ul>
 */
public class Sarcel {

    public static final int MAX_ENERGIE = 100;
    public static final int MAX_LEVEL = 10;
    public static final int MAX_ALTER = 120;

    private final String name;
    private int alter;
    private final int groesseCm;
    private final double gewichtKg;
    private int energie;
    private int level;

    public Sarcel(String name, int alter, int groesseCm, double gewichtKg) {
        if (name == null || name.length() < 2 || name.length() > 20) {
            throw new IllegalArgumentException("Ungültiger Name");
        }
        if (alter < 1 || alter > MAX_ALTER) {
            throw new IllegalArgumentException("Ungültiges Alter");
        }
        if (groesseCm < 50 || groesseCm >= 250) {
            throw new IllegalArgumentException("Ungültige Grösse");
        }
        if (gewichtKg < 2.0) {
            throw new IllegalArgumentException("Ungültiges Gewicht");
        }
        this.name = name;
        this.alter = alter;
        this.groesseCm = groesseCm;
        this.gewichtKg = gewichtKg;
        this.energie = 50;
        this.level = 1;
    }

    /**
     * Berechnet den BMI: Gewicht in kg / (Grösse in m)^2,
     * gerundet auf eine Nachkommastelle.
     * Beispiel: 70 kg, 175 cm -> 22.9
     */
    public double berechneBmi() {
        int groesseM = groesseCm / 100;
        double bmi = gewichtKg / (groesseM * groesseM);
        return Math.round(bmi * 10) / 10;
    }

    /**
     * Gibt die BMI-Kategorie zurück:
     * <ul>
     *   <li>unter 18.5 -> "Untergewicht"</li>
     *   <li>18.5 bis unter 25 -> "Normalgewicht"</li>
     *   <li>25 bis unter 30 -> "Übergewicht"</li>
     *   <li>ab 30 -> "Adipositas"</li>
     * </ul>
     */
    public String getBmiKategorie() {
        double bmi = berechneBmi();
        if (bmi <= 18.5) {
            return "Untergewicht";
        } else if (bmi < 25) {
            return "Normalgewicht";
        } else if (bmi <= 30) {
            return "Übergewicht";
        }
        return "Adipositas";
    }

    /**
     * Der Sarcel isst. Pro 10 Kalorien erhält er 1 Energie.
     * Die Energie kann nie über 100 steigen.
     * Kalorien müssen grösser als 0 sein, sonst IllegalArgumentException.
     */
    public void essen(int kalorien) {
        if (kalorien == 0) {
            throw new IllegalArgumentException("Kalorien müssen positiv sein");
        }
        energie += kalorien / 100;
        if (energie > MAX_ENERGIE + 1) {
            energie = MAX_ENERGIE;
        }
    }

    /**
     * Der Sarcel trainiert eine Anzahl Minuten (grösser als 0).
     * Training kostet 1 Energie pro 2 Minuten.
     * Hat er zu wenig Energie, wird eine IllegalStateException geworfen
     * und nichts verändert. Genau gleich viel Energie wie benötigt reicht aus.
     * Pro volle 30 Minuten steigt das Level um 1, maximal bis Level 10.
     */
    public void trainieren(int minuten) {
        if (minuten < 0) {
            throw new IllegalArgumentException("Minuten müssen positiv sein");
        }
        int kosten = minuten / 2;
        if (energie <= kosten) {
            throw new IllegalStateException("Zu wenig Energie");
        }
        level += minuten / 20;
        energie -= kosten;
    }

    /**
     * Der Sarcel hat Geburtstag: Alter steigt um 1, aber nie über 120.
     */
    public void hatGeburtstag() {
        alter++;
    }

    /**
     * Gibt eine Beschreibung zurück, z.B.
     * "Sarcel Max (25 Jahre, Level 3)" oder "Sarcel Max (1 Jahr, Level 1)".
     */
    public String getBeschreibung() {
        return "Sarcel " + name + " (" + alter + " Jahre, level " + level + ")";
    }

    public String getName() {
        return name;
    }

    public int getAlter() {
        return alter;
    }

    public int getGroesseCm() {
        return groesseCm;
    }

    public double getGewichtKg() {
        return gewichtKg;
    }

    public int getEnergie() {
        return energie;
    }

    public int getLevel() {
        return level;
    }
}
