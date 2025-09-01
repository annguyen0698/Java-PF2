/*
This program will build a system to simulate traffic light signals.
The system will need to handle three traffic light states: RED, YELLOW, GREEN
 -- TrafficLight enum will be created with three values
 -- TrafficLightSimulator will simulate the traffic light system

Written by: An Nguyen
Date: 04/03/2025
*/
public class MainTrafficLight
{
    public static void main(String[] args)
    {
        // Create object of class TrafficLightSimulator
        TrafficLightSimulator light = new TrafficLightSimulator();

        light.simulateTrafficLight(TrafficLightEnum.RED);
        light.simulateTrafficLight(TrafficLightEnum.GREEN);
        light.simulateTrafficLight(TrafficLightEnum.YELLOW);
    }
}
