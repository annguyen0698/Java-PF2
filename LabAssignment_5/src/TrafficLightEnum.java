public enum TrafficLightEnum
{
    RED(60),        //Red light 60 secs
    GREEN(45),      //Green light 45 secs
    YELLOW(5);      //Yellow light 5 secs

    final int duration;
    // Enum constructor initialize duration for each signal
    TrafficLightEnum(int duration)
    {
        this.duration = duration;
    }
    // Getter method to return duration of signal
    public int getDuration()
    {
        return duration;
    }
}
