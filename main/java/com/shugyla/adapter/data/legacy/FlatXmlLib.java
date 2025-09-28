package com.shugyla.adapter.data.legacy;
import java.util.LinkedHashMap; import java.util.Map; import java.util.regex.*;
public class FlatXmlLib {
  private static final Pattern TAG = Pattern.compile("<([a-zA-Z0-9_]+)>([^<>]*)</\\1>");
  public Map<String,String> parseFlatXml(String xml){ Map<String,String> map=new LinkedHashMap<>(); Matcher m=TAG.matcher(xml); while(m.find()) map.put(m.group(1), m.group(2)); return map; }
  public String buildFlatXml(Map<String,String> map, String root){ StringBuilder sb=new StringBuilder(); sb.append("<").append(root).append(">"); for(Map.Entry<String,String> e: map.entrySet()){ sb.append("<").append(e.getKey()).append(">") .append(escape(e.getValue())).append("</").append(e.getKey()).append(">"); } sb.append("</").append(root).append(">"); return sb.toString(); }
  private String escape(String s){ return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;"); }
}