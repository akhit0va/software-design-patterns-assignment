package com.shugyla.adapter.data;
import com.shugyla.adapter.data.api.DataParser;
import com.shugyla.adapter.data.impl.XmlJsonAdapter;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class XmlJsonAdapterTest {
  private final DataParser p = new XmlJsonAdapter();
  @Test void xmlToJson(){ String xml="<root><name>Bob</name><age>30</age></root>"; String json=p.toJson(xml); assertEquals("{\"name\":\"Bob\",\"age\":\"30\"}", json); }
  @Test void jsonToXml(){ String json="{\"city\":\"Almaty\",\"code\":\"050000\"}"; String xml=p.toXml(json, "data"); assertEquals("<data><city>Almaty</city><code>050000</code></data>", xml); }
  @Test void emptyObjects(){ assertEquals("{}", p.toJson("<r></r>")); assertEquals("<r></r>", p.toXml("{}", "r")); }
}