public class TrafficLightSimulator
{
    // Method simulate given traffic light signal
    public void simulateTrafficLight(TrafficLightEnum light)
    {
        // Display current light signal
        System.out.println("Current Light: " + light);
        // Display duration of current light signal by calling the getDuration method
        System.out.println("Duration: " + light.getDuration() + " seconds");
    }
}
