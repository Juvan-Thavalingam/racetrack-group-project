# Gruppe 5 We don't Byte RaceTrack
Dieses Projekt beinhaltet das Spiel RaceTrack als Textvariante.

## Beschreibung

### Regeln
1. Spielfeld
   - Ist ein rechteckiges Raster
   - Umrandet mit einer Wand (**#**)
   - Jedes Autozeichen kommt nur einmal vor
   - Das Auto hat eine möglichen Weg zum Ziel
   - Das Ziellinien-Zeichen ist immer gleich & auf der gesamten Streckenbreite
2. Züge
   - Autos haben eine aktuelle Position & eine Gewschwindigkeit
   - Die Geschwindigkeit zu Beginn ist (0,0)
   - Die Beschleunigung kann auf jeder Achse [-1,0,+1] annehmen
4. Kollisionen
   - Wenn das Auto die Position eines anderen Autos überquert
   - Wenn das Auto die Strecke verlässt (Kollision mit der Wand)
5. Ermittlung des Gewinners
   - Gewinner ist, wer die vorgesehene Strecke in korrekter Richtung absolviert und die Ziellinie erreicht
   - Oder es ist das einzige "überlebende" (noch nicht kollidiert) Auto

### Ablauf
1. Spielvorbereitung
   - Spielfeld (Track) auswählen
   - Jeder Spieler wählt seine Strategie aus
2. Hauptablauf
   - Das erste Auto (resp. nächste Auto) ist am Zug
   - Wählen des Spielzugs
   - Überprüft, ob jemand gewonnen
     * Falls ja, Spiel vorbei. Der aktive Spieler hat gewonnen.
     * Falls nein, ist der nächste Spieler dran.

## Tests
All unsere Test sind in einer Übersicht [hier]() verfügbar.
Die Tests wurden mit der aktuellen JUnit Version (5) umgesetzt.<br /><br />

# Diagramme

## Klassendiagramm
![Klassendiagramm]()
   
## Flowchart
![Flowchart]()

## Package Struktur
![Package Struktur]()
