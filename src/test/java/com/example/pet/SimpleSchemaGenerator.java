package com.example.pet;
import com.fasterxml.jackson.databind.JsonNode; import com.fasterxml.jackson.databind.ObjectMapper; import com.fasterxml.jackson.databind.node.*;
public class SimpleSchemaGenerator { private static final ObjectMapper M=new ObjectMapper();
  public static ObjectNode generate(JsonNode instance){ ObjectNode s=M.createObjectNode(); s.put("$schema","http://json-schema.org/draft-07/schema#"); build(instance,s); return s; }
  private static void build(JsonNode n,ObjectNode s){ if(n==null||n.isNull()){s.put("type","null");}
    else if(n.isObject()){ s.put("type","object"); ObjectNode props=s.putObject("properties"); ArrayNode req=s.putArray("required");
      n.fieldNames().forEachRemaining(k->{ req.add(k); ObjectNode c=props.putObject(k); build(n.get(k),c); }); }
    else if(n.isArray()){ s.put("type","array"); if(n.size()>0){ ObjectNode items=s.putObject("items"); build(n.get(0),items);} else s.putObject("items"); }
    else if(n.isNumber()){ s.put("type", n.isIntegralNumber()? "integer":"number"); }
    else if(n.isBoolean()){ s.put("type","boolean"); } else s.put("type","string"); }
}