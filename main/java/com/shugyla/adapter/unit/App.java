package com.shugyla.adapter.unit;

import com.shugyla.adapter.unit.api.*;
import com.shugyla.adapter.unit.impl.UniversalUnitAdapter;

public class App {
  public static void main(String[] args){
    UnitConverter c = new UniversalUnitAdapter();
    System.out.printf("10 km = %.4f miles%n", c.convertLength(10, LengthUnit.KILOMETER, LengthUnit.MILE));
    System.out.printf("5 lb = %.4f kg%n", c.convertWeight(5, WeightUnit.POUND, WeightUnit.KILOGRAM));
    System.out.printf("100 °C = %.2f °F%n", c.convertTemperature(100, TemperatureUnit.CELSIUS, TemperatureUnit.FAHRENHEIT));
  }
}