package ch.zhaw.pm2.racetrack;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CarTest {
    private Car newCar;

    @BeforeEach
    void setup() {
        newCar = new Car('a', new PositionVector(5, 3));
    }

    @Test
    void nextPosition() {
        PositionVector startingPosition = new PositionVector(newCar.getPosition());
        PositionVector currentPosition = new PositionVector(5, 3);
        PositionVector currentAcceleration = new PositionVector(PositionVector.Direction.DOWN_LEFT.vector);

        newCar.accelerate(PositionVector.Direction.DOWN_LEFT);
        PositionVector expectedResult = new PositionVector(
                currentPosition.getX() + currentAcceleration.getX(),
                currentPosition.getY() + currentAcceleration.getY());
        PositionVector calculatedResult = newCar.nextPosition();
        PositionVector endingPosition = new PositionVector(newCar.getPosition());

        assertEquals(expectedResult, calculatedResult);
        // Checks if the current Position ist still the same as at the beginning.
        assertEquals(startingPosition, endingPosition);
    }

    @Test
    void accelerate() {
        PositionVector startingVelocity = new PositionVector(newCar.getCurrentVelocity());
        PositionVector currentVelocity = new PositionVector(0, 0);
        PositionVector currentAcceleration = new PositionVector(PositionVector.Direction.UP_LEFT.vector);
        PositionVector expectedResult = new PositionVector(PositionVector.add(currentVelocity, currentAcceleration));

        newCar.accelerate(PositionVector.Direction.UP_LEFT);

        PositionVector calculatedResult = newCar.getCurrentVelocity();
        PositionVector endingVelocity = new PositionVector(newCar.getCurrentVelocity());
        PositionVector expectedVelocity = new PositionVector(PositionVector.add(startingVelocity, currentAcceleration));

        assertEquals(expectedResult, calculatedResult);
        assertEquals(expectedVelocity, endingVelocity);
    }

    @Test
    void testIfCarMove() {
        PositionVector endPosition = new PositionVector(4, 4);
        newCar.accelerate(PositionVector.Direction.DOWN_LEFT);
        newCar.move();

        PositionVector actualEndposition = newCar.getPosition();
        assertEquals(endPosition, actualEndposition);
    }

    @Test
    public void testSetPosition() {
        PositionVector newPosition = new PositionVector(3, 4);
        newCar.setPosition(newPosition);
        Assertions.assertEquals(newPosition, newCar.getPosition());
    }

    @Test
    public void testCrash() {
        Assertions.assertFalse(newCar.isCrashed());
        newCar.crash();
        Assertions.assertTrue(newCar.isCrashed());
    }
}
