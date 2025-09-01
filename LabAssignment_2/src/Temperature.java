public class Temperature
{
    private double ftemp;   // A Double that hold a Fahrenheit temperature

    //Constructor accepts a Fahrenheit temperature and stores it in the ftemp field
    public Temperature(double fahrenheit)
    {
        ftemp = fahrenheit;
    }

    //setFahrenheit method accepts a Fahrenheit temperature (as a double) and stores it in the ftemp field
    public void setFahrenheit(double fahrenheit)
    {
        ftemp = fahrenheit;
    }

    //getFahrenheit method: returns the value of ftemp field,
    public double getFahrenheit()
    {
        return ftemp;
    }

    //getCelsius method to return the value of the ftemp field converted to Celsius
    public double getCelsius()
    {
        //Declare the celsius variable to hold the converted celsius value(for reuse and updates in this method if needed)
        double celsius = (5.0/9.0)*(ftemp-32);
        return celsius;
    }

    //create getKelvin method to return the value of ftemp field converted to Kevin
    public double getKelvin()
    {
        //Declare the celsius variable to hold the converted celsius value(for reuse and updates in this method if needed)
        double kelvin = ((5.0/9.0)*(ftemp-32)) + 273;
        return kelvin;
    }
}
