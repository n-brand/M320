# V1 Serie A: Angestellten-Management

Start: im Ordner `javac -d out *.java`, dann `java -cp out Main`.

## Task 2: Rechenbeispiele

Jede Spezialklasse hat `calculateMonthlyPay()`. Die Basisklasse `Employee` hat keine solche Methode.

| Kategorie | Beispiel | Rechnung | Erwartet |
|---|---|---|---|
| Vollzeit | monthlySalary 6500, bonusAmount 500, bonusEligible true | 6500 + 500 | 7000.0 |
| Vollzeit | monthlySalary 6500, bonusAmount 500, bonusEligible false | 6500 | 6500.0 |
| Teilzeit | hourlyRate 35, hoursWorked 80 | 35 x 80 | 2800.0 |
| Teilzeit | hourlyRate 40.5, hoursWorked 100 | 40.5 x 100 | 4050.0 |
| Praktikum | fixedMonthlyPay 1200, maxHours 160, hoursWorked 120 | fixer Monatslohn | 1200.0 |
| Praktikum | fixedMonthlyPay 800, maxHours 100, hoursWorked 0 | fixer Monatslohn | 800.0 |

Beim Praktikum darf `hoursWorked` nicht über `maxHours` liegen. Beispiel: maxHours 160, hoursWorked 170 wirft eine `IllegalArgumentException` mit der Meldung `hoursWorked must be between 0 and maxHours (160), but was 170`.

## Task 3: Menü

`Main` startet das Menü (`Menu.java`). Funktionen: Mitarbeitende erfassen, je Kategorie anzeigen, nach ID oder Namen suchen, entfernen, Lohnauswertung, beenden. Ungültige Eingaben (Text statt Zahl, falsche Kategorie, ungültige Werte, doppelte ID) zeigen eine Fehlermeldung und das Menü läuft weiter.
