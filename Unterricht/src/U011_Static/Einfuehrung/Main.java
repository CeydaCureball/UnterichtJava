package U011_Static.Einfuehrung;

public class Main {
    public static void Main(String[] args)
    {
        /*
        Thermometer thermometer = new Thermometer();
        thermometer.celsius = -30.0;

        Console.WriteLine(thermometer.celsius);

        // wird nur angezeigt, da die Methode public ist
        thermometer.SetPrivateCelsius(-23.0);

        double tempCelsius = thermometer.GetPrivateCelsius();

        Console.WriteLine(tempCelsius);*/

        Thermometer thermometer1 = new Thermometer(90.0);
        Thermometer thermometer2 = new Thermometer(120.0);
        Thermometer thermometer3 = new Thermometer(-24.0);
        Thermometer thermometer4 = new Thermometer(-250.0);

        /*
        // für private/public Attribute brauchen wir ein Objekt, um darauf zugreifen zu können
        thermometer1.celsius = 30.0;
        thermometer2.celsius = 123.0;
        thermometer3.celsius = 70.0;
        thermometer4.celsius = -90.0;*/

        // bei static attributen brauchen wir kein Objekt, sondern greifen über die Klasse zu
        Thermometer.misstDieTemperatur = false;

        System.out.println(thermometer1.GetPrivateCelsius());
        System.out.println(thermometer2.GetPrivateCelsius());
        System.out.println(thermometer3.GetPrivateCelsius());
        System.out.println(thermometer4.GetPrivateCelsius());

        //Console.WriteLine(Thermometer.termometherCounter);

        double temp = 20.0;

        System.out.println("Die Temp davor: " + temp);

        temp = TemperatureConverter.CelsiusToKelvin(temp);
        System.out.println("Die Temperatur wurd umgerechnet von Celsius in Kelvin: " + temp);

        temp = TemperatureConverter.KelvinToCelsius(temp);
        System.out.println("Die Temperatur wurd umgerechnet von Kelvin in Celsius: " + temp);
    }
}