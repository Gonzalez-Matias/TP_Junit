package org.src.conversor;

public class ConversorTemperatura {
    public static double celsiusAFahrenheit(double tempCelsius){
        return (tempCelsius * 9 / 5) + 32;
    }
    public static double fahrenheitACelsius(double tempFahrenheit){
        return (tempFahrenheit - 32) * 5 / 9;
    }
}
