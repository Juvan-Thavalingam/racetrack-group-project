package ch.zhaw.pm2.racetrack;

import ch.zhaw.pm2.racetrack.given.ConfigSpecification.*;
import ch.zhaw.pm2.racetrack.given.TrackSpecification;

import static ch.zhaw.pm2.racetrack.given.ConfigSpecification.SpaceType.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

/**
 * This class represents the racetrack board.
 *
 * <p>The racetrack board consists of a rectangular grid of 'width' columns and 'height' rows.
 * The zero point of he grid is at the top left. The x-axis points to the right and the y-axis points downwards.</p>
 * <p>Positions on the track grid are specified using {@link PositionVector} objects. These are vectors containing an
 * x/y coordinate pair, pointing from the zero-point (top-left) to the addressed space in the grid.</p>
 *
 * <p>Each position in the grid represents a space which can hold an enum object of type {@link Config.SpaceType}.<br>
 * Possible Space types are:
 * <ul>
 *  <li>WALL : road boundary or off track space</li>
 *  <li>TRACK: road or open track space</li>
 *  <li>FINISH_LEFT, FINISH_RIGHT, FINISH_UP, FINISH_DOWN :  finish line spaces which have to be crossed
 *      in the indicated direction to winn the race.</li>
 * </ul>
 * <p>Beside the board the track contains the list of cars, with their current state (position, velocity, crashed,...)</p>
 *
 * <p>At initialization the track grid data is read from the given track file. The track data must be a
 * rectangular block of text. Empty lines at the start are ignored. Processing stops at the first empty line
 * following a non-empty line, or at the end of the file.</p>
 * <p>Characters in the line represent SpaceTypes. The mapping of the Characters is as follows:</p>
 * <ul>
 *   <li>WALL : '#'</li>
 *   <li>TRACK: ' '</li>
 *   <li>FINISH_LEFT : '&lt;'</li>
 *   <li>FINISH_RIGHT: '&gt;'</li>
 *   <li>FINISH_UP   : '^;'</li>
 *   <li>FINISH_DOWN: 'v'</li>
 *   <li>Any other character indicates the starting position of a car.<br>
 *       The character acts as the id for the car and must be unique.<br>
 *       There are 1 to {@link Config#MAX_CARS} allowed. </li>
 * </ul>
 *
 * <p>All lines must have the same length, used to initialize the grid width).
 * Beginning empty lines are skipped.
 * The the tracks ends with the first empty line or the file end.<br>
 * An {@link InvalidTrackFormatException} is thrown, if
 * <ul>
 *   <li>not all track lines have the same length</li>
 *   <li>the file contains no track lines (grid height is 0)</li>
 *   <li>the file contains more than {@link Config#MAX_CARS} cars</li>
 * </ul>
 *
 * <p>The Track can return a String representing the current state of the race (including car positons)</p>
 */
public class Track implements TrackSpecification {

    public static final char CRASH_INDICATOR = 'X';
    private Game game;

    private final HashMap<PositionVector, Character> trackMap = new HashMap<>();
    private final List<String> trackList = new ArrayList<>();
    private final List<Character> carCharList = new ArrayList<>();

    /**
     * Initialize a Track from the given track file.
     *
     * @param trackFile Reference to a file containing the track data
     * @throws FileNotFoundException       if the given track file could not be found
     * @throws InvalidTrackFormatException if the track file contains invalid data (no tracklines, ...)
     */
    public Track(File trackFile) throws FileNotFoundException, InvalidTrackFormatException {
        initList(trackFile);
        initMap();

        //Test Main
        // System.out.println(trackMap.get(new PositionVector(25, 25)));
        // System.out.println(trackMap.get(new PositionVector(25, 23)));
        // System.out.println(trackList.get(0));
        // System.out.println(checkValidTrack(new File("C:\\Users\\tjuva\\git\\gruppe5-WeDontByte-projekt1-racetrack\\tracks\\challenge.txt")));

       /* System.out.println(trackMap.containsKey(new PositionVector(24,22)));
        System.out.println(trackMap.get(new PositionVector(24,22)));
        System.out.println(trackList.get(0).length());
        System.out.println(trackMap.get(new PositionVector(62,0)));*/
        //getCarsOfTrack();
    }

   /* public static void main(String[] args) throws InvalidTrackFormatException, FileNotFoundException {
        Track track = new Track(new File("C:\\Users\\tjuva\\git\\gruppe5-WeDontByte-projekt1-racetrack\\tracks\\challenge.txt"));
    }*/

    private void initList(File trackFile) throws FileNotFoundException, InvalidTrackFormatException{
        if (!trackFile.exists()){
            throw new FileNotFoundException();
        }
        if (false) {
            //TODO: invalidTrackFormatException
            String key = "error";
            throw new InvalidTrackFormatException(key);
        }
        Scanner scan = new Scanner(trackFile);
        while (scan.hasNextLine()) {
            trackList.add(scan.nextLine());
        }
        scan.close();
    }

    private void initMap() {
        String lineText;
        for (int line = 0; line < trackList.size(); line++) {
            lineText = trackList.get(line);
            for (int split = 0; split < lineText.length(); split++) {
                trackMap.put(new PositionVector(split, line), lineText.charAt(split));
            }
        }
    }

    private boolean checkValidTrack(File trackFile) throws InvalidTrackFormatException {
        //Case: 1. Zeile keine #?
        //TODO: Key for InvalidTrackFormatException
        for (int index = 0; index < trackList.get(0).length(); index++) {
            if (!(trackList.get(0).charAt(index) == "#".charAt(0))) {
                throw new InvalidTrackFormatException("Falsch");
            }
        }

        //Case 2: letzte Zeile keine #?
        int letzteZeile = trackList.size() - 1;
        for (int index = 0; index < trackList.get(letzteZeile).length(); index++) {
            if (!(trackList.get(letzteZeile).charAt(index) == "#".charAt(0))) {
                throw new InvalidTrackFormatException("Falsch");
            }
        }

        //Case 3: 1. Spalte keine #?
        for (int index = 0; index < trackList.size(); index++) {
            if (!(trackList.get(index).charAt(0) == "#".charAt(0))) {
                throw new InvalidTrackFormatException("Falsch");
            }
        }

        //Case 4: letze Spalte keine #?
        for (int index = 0; index < trackList.size(); index++) {
            if (!(trackList.get(index).charAt(trackList.get(index).length() - 1) == "#".charAt(0))) {
                throw new InvalidTrackFormatException("Falsch");
            }
        }


        // TODO Zielgerade verkehrtcheck


        return true;
    }

    public Map<Character, PositionVector> getCarsOfTrack() {
        //TODO: Fertig machen.
        Map<Character, PositionVector> carMap = new HashMap<>();
        for (int indexLine = 0; indexLine < 25; indexLine++) {
            for (int indexColumn = 0; indexColumn < 62; indexColumn++) {
                if (!(trackMap.get(new PositionVector(indexColumn, indexLine)).toString().matches("[s#^>v<\s]"))) {
                    carMap.put(trackMap.get(new PositionVector(indexColumn, indexLine)), new PositionVector(indexColumn, indexLine));
                }
            }
        }
        return carMap;
    }

    /**
     * Return the type of space at the given position.
     * If the location is outside the track bounds, it is considered a wall.
     *
     * @param position The coordinates of the position to examine
     * @return The type of track position at the given location
     */
    @Override
    public Config.SpaceType getSpaceType(PositionVector position) {

        return switch (trackMap.get(position)) {
            case ' ' -> TRACK;
            case 'v' -> FINISH_DOWN;
            case '<' -> FINISH_LEFT;
            case '>' -> FINISH_RIGHT;
            case '^' -> FINISH_UP;
            default -> WALL;
        };
    }

    /**
     * Return the number of cars.
     *
     * @return Number of cars
     */
    @Override
    public int getCarCount() {
        return game.getCarList().size();
    }

    /**
     * Get instance of specified car.
     *
     * @param carIndex The zero-based carIndex number
     * @return The car instance at the given index
     */
    @Override
    public Car getCar(int carIndex) {
        return game.getCarList().get(carIndex);
    }

    /**
     * Get the id of the specified car.
     *
     * @param carIndex The zero-based carIndex number
     * @return A char containing the id of the car
     */
    @Override
    public char getCarId(int carIndex) {
        return getCar(carIndex).getCarID();
    }

    /**
     * Get the position of the specified car.
     *
     * @param carIndex The zero-based carIndex number
     * @return A PositionVector containing the car's current position
     */
    @Override
    public PositionVector getCarPos(int carIndex) {
        return game.getCarPosition(carIndex);
    }

    /**
     * Get the velocity of the specified car.
     *
     * @param carIndex The zero-based carIndex number
     * @return A PositionVector containing the car's current velocity
     */
    @Override
    public PositionVector getCarVelocity(int carIndex) {
        return game.getCarVelocity(carIndex);
    }

    /**
     * Gets character at the given position.
     * If there is a crashed car at the position, {@link #CRASH_INDICATOR} is returned.
     *
     * @param y            position Y-value
     * @param x            position X-vlaue
     * @param currentSpace char to return if no car is at position (x,y)
     * @return character representing position (x,y) on the track
     */
    @Override
    public char getCharAtPosition(int y, int x, Config.SpaceType currentSpace) {
       /* for (int index = 0; index < spaceTypeList.size(); index++) {
            if (trackMap.get(new PositionVector(x, y)) == (spaceTypeList.get(index).toString().charAt(0))) {
                String spaceType = spaceTypeList.get(index).toString();
                char spaceTypeChar = spaceType.charAt(0);
                return spaceTypeChar;
            }
        }*/
        //TODO: ändern wegen getCarsOfTrack zu map.
        for (int carIndex = 0; carIndex < carCharList.size(); carIndex++) {
            if (trackMap.get(new PositionVector(x, y)).equals(carCharList.get(carIndex))) {
                if (game.getCarList().get(carIndex).isCrashed()) {
                    return CRASH_INDICATOR;
                } else {
                    return carCharList.get(carIndex);
                }
            }
        }
        return currentSpace.getValue();
    }

    /**
     * Return a String representation of the track, including the car locations.
     *
     * @return A String representation of the track
     */
    @Override
    public String toString() {
        StringBuilder track = new StringBuilder();

        int width = getMaxMapX();
        int high = getMaxMapY();

        for (int y = 0; y <= high; y++) {
            for (int x = 0; x <= width; x++) {
                track.append(trackMap.get(new PositionVector(x, y)));
                if (x == width) {
                    track.append("\n");
                }
            }
        }
        return track.toString();
    }

    /**
     * Get the max X of the trackMap.
     *
     * @return the max X as int.
     */
    private int getMaxMapX() {
        int maxX = 0;

        for (Map.Entry<PositionVector, Character> entry : trackMap.entrySet()) {
            if (entry.getKey().getX() > maxX) {
                maxX = entry.getKey().getX();
            }
        }
        return maxX;
    }

    /**
     * Get the max Y of the trackMap.
     *
     * @return the max Y as int.
     */
    private int getMaxMapY() {
        int maxY = 0;

        for (Map.Entry<PositionVector, Character> entry : trackMap.entrySet()) {
            if (entry.getKey().getY() > maxY) {
                maxY = entry.getKey().getY();
            }
        }
        return maxY;
    }

    /**
     * Get the direction of the finish line.
     * @return SpaceType of the finish line.
     */
    public SpaceType getEntryFinishLine() {
        return SpaceType.FINISH_DOWN; // TODO: Implement
    }
}

