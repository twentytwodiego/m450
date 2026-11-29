# Übung 3 – Bank-Software: Testfälle und Code-Review

Analysiert wurde `bank-software-mvn` (Konsolen-App mit `Main`, `Counter`, `Bank`, `Account`, `ExchangeRateOkhttp`).
Startkonten: 1 Rockefeller USD 1500 · 2 Gates EUR 2000 · 3 Musk CHF 23500 · 4 Bezos EUR 100.50 · 5 Branson USD 1500000.
Mit ✔ markierte Resultate habe ich am laufenden Programm bestätigt, die übrigen stammen aus der Code-Analyse.

## 1. Black-Box-Testfälle

| ID | Beschreibung | Erwartetes Resultat | Effektives Resultat | Status |
|---|---|---|---|---|
| B1 | Konto 1 wählen | Details von Konto 1 werden angezeigt | wie erwartet | OK |
| B2 | Nicht vorhandenes Konto `99` wählen | Meldung «Konto nicht vorhanden» | wie erwartet | OK |
| B3 | Konto erstellen (`e`, Name, `CHF`) | Neues Konto mit Saldo 0.00 CHF | wie erwartet | OK |
| B4 | Konto mit Währung `GBP` erstellen | Ablehnung | Meldung, dann wird still USD verwendet | Fehler |
| B5 | Einzahlen `500` auf Konto 1 | Saldo 2000.00 USD | wie erwartet | OK |
| B6 | Einzahlen `-500` | Ablehnung | Saldo sinkt auf 1000.00 USD ✔ | **Fehler** |
| B7 | Abheben `500` auf Konto 1 | Saldo 1000.00 USD | wie erwartet | OK |
| B8 | Abheben mehr als Guthaben (Konto 4, `100.51`) | Meldung «Kontostand zu niedrig», Saldo unverändert | wie erwartet | OK |
| B9 | Abheben `-500` | Ablehnung | Saldo steigt auf 2000.00 USD ✔ | **Fehler** |
| B10 | Überweisung USD → USD (Konto 1 → 5, `100`) | 100 abgebucht und gutgeschrieben | wie erwartet | OK |
| B11 | Überweisung EUR → CHF (Konto 2 → 3, `100`) | Umrechnung in CHF | Keine Umrechnung, 100 EUR = 100 CHF ✔ | **Fehler** |
| B12 | Überweisung `-100` (Konto 1 → 2) | Ablehnung | Absender erhält Geld (Saldo 1600.00 USD) ✔ | **Fehler** |
| B13 | Überweisung auf dasselbe Konto | Meldung «anderes Konto wählen» | wie erwartet | OK |
| B14 | Konto löschen (`l`, `j`) | Konto verschwindet aus der Liste | wie erwartet | OK |
| B15 | Leere Eingabe (nur Enter) im Kontomenü | Fehlermeldung «Ungültige Eingabe» | Programmabsturz `StringIndexOutOfBoundsException` ✔ | **Fehler** |
| B16 | Eingabe `12abc` im Hauptmenü | Fehlermeldung | Keine Meldung, Menü erscheint kommentarlos erneut | Fehler |
| B17 | Wechselkurs `CHF USD` abfragen | Anzeige «1 CHF = x USD» | abhängig von externer API | nicht prüfbar offline |
| B18 | Programm beenden (`q`) | «Auf Wiedersehen!», Programm endet | wie erwartet | OK |

## 2. White-Box-Testfälle: geeignete Methoden

| Methode | Warum geeignet | Zu testende Pfade |
|---|---|---|
| `Account.withdraw` | Verzweigung `amount > balance` | kleiner, gleich, grösser als Saldo; negativer Betrag |
| `Account.deposit` | Berechnung | positiv, 0, negativ (deckt B6 auf) |
| `Bank.getAccount` | Schleife mit Treffer oder `null` | Treffer, kein Treffer, leere Liste |
| `Bank.deleteAccount` / `createAccount` | Zustandsänderung | Anzahl Konten steigt bzw. sinkt |
| `Counter.convertCurrency` | 3 `if`-Zweige plus Fall-through | USD→CHF, USD→EUR, CHF→USD; die übrigen Paare ohne Umrechnung (deckt B11 auf) |
| `Counter.transferAmount` | mehrere Pfade mit Exceptions | Erfolg, Saldo zu niedrig, ungültige Zahl, Währungswechsel |
| `ExchangeRateOkhttp.getExchangeRate` | `try/catch` | Erfolg und Fehler, nur mit Mocking testbar |

`Account` und `Bank` lassen sich am einfachsten testen. `Counter` ist schwer testbar, weil es direkt `System.in` und `System.out` verwendet.

## 3. Verbesserungen und Best Practices

**Fehler beheben:**
- Negative Beträge, `NaN` und `Infinity` bei Einzahlen, Abheben und Überweisen ablehnen.
- Leere Eingaben abfangen, bevor `substring(0,1)` aufgerufen wird (`editAccount`, `getConfirmation`).
- `convertCurrency` für alle Währungspaare ergänzen oder die Überweisung abbrechen, statt 1:1 zu buchen.
- Hauptmenü-Eingabe mit `matches()` statt `find()` prüfen. Die Fehlermeldung nennt ausserdem «u», gemeint ist «w».
- Unbekannte Währungen und leere Namen bei der Kontoerstellung ablehnen.

**Code-Qualität:**
- Geld nicht als `double` speichern, sondern als `BigDecimal` oder in Rappen als `long`.
- Logik und Benutzeroberfläche trennen: Die Umrechnung und Überweisung gehören nicht in `Counter`.
- `Scanner` und die Wechselkurs-API von aussen übergeben (Dependency Injection), damit man sie testen kann.
- Den API-Key nicht im Quellcode ablegen (steht im Klartext in `ExchangeRateOkhttp`), sondern in einer Umgebungsvariable. Den bestehenden Key erneuern.
- Wechselkurse nicht hartcodieren, die API ist ja vorhanden.
- Verschluckte Exceptions und `catch (Exception e)` mit `instanceof` durch gezielte `catch`-Blöcke ersetzen.
- Tippfehler `AccountExeption` korrigieren, ungenutzten Code (`pseudoDeleteAccount`) entfernen, `enum Currency` in eine eigene Datei verschieben.
- JUnit-Tests in `src/test/java` ergänzen (z. B. `AccountTest`, `BankTest`).
