package com.example.pet;
import com.networknt.schema.*; import com.fasterxml.jackson.databind.*; import java.util.Set;
public class SchemaValidator { private static final ObjectMapper M=new ObjectMapper();
  public static void validate(String schemaJson,String body){ try{ JsonSchemaFactory f=JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V201909);
    JsonSchema schema=f.getSchema(schemaJson); Set<ValidationMessage> errs=schema.validate(M.readTree(body));
    if(!errs.isEmpty()){ StringBuilder sb=new StringBuilder("Schema errors:\n"); for(ValidationMessage e:errs){ sb.append(" - ").append(e.getMessage()).append("\n"); } throw new AssertionError(sb.toString()); }
  }catch(RuntimeException|AssertionError e){ throw e; }catch(Exception e){ throw new RuntimeException("Schema validation failed: "+e.getMessage(), e);} } }