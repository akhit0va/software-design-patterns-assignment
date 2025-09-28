package com.shugyla.adapter.unit.api;
public interface UnitConverter {
  double convertLength(double value, LengthUnit from, LengthUnit to);
  double convertWeight(double value, WeightUnit from, WeightUnit to);
  double convertTemperature(double value, TemperatureUnit from, TemperatureUnit to);
}