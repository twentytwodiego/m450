# Testarten

## Unit Tests
Bei Unit Tests wird jeweils eine einzelne Funktion für sich allein geprüft, ohne andere Teile des Systems. Weil sie schnell laufen und keine Bedienung brauchen, kann man sie leicht automatisch ausführen lassen, etwa in einer CI/CD-Pipeline.

## Manuelle Tests
Hier übernimmt ein Mensch die Rolle des Anwenders: Er bedient die Anwendung selbst und prüft, ob sie sich wie vorgesehen verhält. Bei Web-Anwendungen kann man diese Abläufe auch automatisieren, zum Beispiel mit Playwright.

## Integrationstests
Integrationstests untersuchen, ob mehrere Komponenten oder Systeme richtig zusammenarbeiten, etwa ob der Server Daten korrekt in die Datenbank speichert und sie danach wieder richtig ausliest. Auch diese Tests lassen sich automatisieren wie Unit Tests, die Vorbereitung der Testumgebung ist aber meist aufwendiger.