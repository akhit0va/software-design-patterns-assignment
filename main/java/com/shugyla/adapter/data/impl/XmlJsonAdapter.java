package com.shugyla.adapter.data.impl;
import com.shugyla.adapter.data.api.DataParser;
import com.shugyla.adapter.data.legacy.FlatJsonLib;
import com.shugyla.adapter.data.legacy.FlatXmlLib;
import java.util.Map;
public class XmlJsonAdapter implements DataParser {
  private final FlatXmlLib xml = new FlatXmlLib();
  private final FlatJsonLib json = new FlatJsonLib();
  @Override public String toJson(String xmlString){ Map<String,String> map = xml.parseFlatXml(xmlString); return json.buildFlatJson(map); }
  @Override public String toXml(String jsonString, String rootName){ Map<String,String> map = json.parseFlatJson(jsonString); return xml.buildFlatXml(map, rootName); }
}