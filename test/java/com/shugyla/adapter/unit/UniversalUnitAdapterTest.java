package com.shugyla.adapter.unit;

import com.shugyla.adapter.unit.api.*;
import com.shugyla.adapter.unit.impl.UniversalUnitAdapter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UniversalUnitAdapterTest {
  private final UnitConverter c = new UniversalUnitAdapter();
  @Test void kmToMiles(){ assertEquals(3.10686, c.convertLength(5, LengthUnit.KILOMETER, LengthUnit.MILE), 1e-5); }
  @Test void lbToKg(){ assertEquals(4.5359237, c.convertWeight(10, WeightUnit.POUND, WeightUnit.KILOGRAM), 1e-7); }
  @Test void fToC(){ assertEquals(0.0, c.convertTemperature(32, TemperatureUnit.FAHRENHEIT, TemperatureUnit.CELSIUS), 1e-12); }
  @Test void sameUnit(){ assertEquals(42.0, c.convertWeight(42.0, WeightUnit.KILOGRAM, WeightUnit.KILOGRAM)); }
}