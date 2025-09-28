package com.shugyla.adapter.unit.impl;

import com.shugyla.adapter.unit.api.*;
import com.shugyla.adapter.unit.legacy.*;

public class UniversalUnitAdapter implements UnitConverter {
  private final MetricLengthLib metricLength = new MetricLengthLib();
  private final ImperialLengthLib imperialLength = new ImperialLengthLib();
  private final MetricWeightLib metricWeight = new MetricWeightLib();
  private final ImperialWeightLib imperialWeight = new ImperialWeightLib();
  private final MetricTemperatureLib metricTemp = new MetricTemperatureLib();
  private final ImperialTemperatureLib imperialTemp = new ImperialTemperatureLib();

  @Override public double convertLength(double v, LengthUnit from, LengthUnit to){ if(from==to)return v; double m = toMeters(v, from); return fromMeters(m, to); }
  @Override public double convertWeight(double v, WeightUnit from, WeightUnit to){ if(from==to)return v; double kg = toKilograms(v, from); return fromKilograms(kg, to); }
  @Override public double convertTemperature(double v, TemperatureUnit from, TemperatureUnit to){ if(from==to)return v; double K = toKelvin(v, from); return fromKelvin(K, to); }

  private double toMeters(double v, LengthUnit u){ switch(u){ case METER: return v; case KILOMETER: return metricLength.kilometersToMeters(v); case INCH: return v*0.0254; case FOOT: return v*0.3048; case YARD: return v*0.9144; case MILE: return v*1609.344; default: throw new IllegalArgumentException("Unsupported unit: "+u);}}
  private double fromMeters(double m, LengthUnit u){ switch(u){ case METER: return m; case KILOMETER: return metricLength.metersToKilometers(m); case INCH: return m/0.0254; case FOOT: return m/0.3048; case YARD: return m/0.9144; case MILE: return m/1609.344; default: throw new IllegalArgumentException("Unsupported unit: "+u);}}
  private double toKilograms(double v, WeightUnit u){ switch(u){ case KILOGRAM: return v; case GRAM: return metricWeight.gramsToKilograms(v); case OUNCE: return v*0.028349523125; case POUND: return v*0.45359237; default: throw new IllegalArgumentException("Unsupported unit: "+u);}}
  private double fromKilograms(double kg, WeightUnit u){ switch(u){ case KILOGRAM: return kg; case GRAM: return metricWeight.kilogramsToGrams(kg); case OUNCE: return kg/0.028349523125; case POUND: return kg/0.45359237; default: throw new IllegalArgumentException("Unsupported unit: "+u);}}
  private double toKelvin(double v, TemperatureUnit u){ switch(u){ case KELVIN: return v; case CELSIUS: return metricTemp.celsiusToKelvin(v); case FAHRENHEIT: double R = imperialTemp.fahrenheitToRankine(v); return R*5.0/9.0; default: throw new IllegalArgumentException("Unsupported unit: "+u);}}
  private double fromKelvin(double K, TemperatureUnit u){ switch(u){ case KELVIN: return K; case CELSIUS: return metricTemp.kelvinToCelsius(K); case FAHRENHEIT: double R = K*9.0/5.0; return imperialTemp.rankineToFahrenheit(R); default: throw new IllegalArgumentException("Unsupported unit: "+u);}}
}