package com.example.pet;
import io.cucumber.java.en.*; import io.restassured.response.Response;
import com.fasterxml.jackson.databind.*; import com.fasterxml.jackson.databind.node.ObjectNode;
import static org.hamcrest.MatcherAssert.assertThat; import static org.hamcrest.Matchers.*; 
public class PetSteps { private final ObjectMapper M=new ObjectMapper(); private Long petId; private String schema;
  @Given("a new pet named {string} with status {string}") public void create(String name,String status) throws Exception{
    ObjectNode p=M.createObjectNode(); p.put("id",System.currentTimeMillis()); p.put("name",name); p.put("status",status); p.putArray("photoUrls").add("https://x");
    petId=p.get("id").asLong(); Response r=BaseApi.givenSpec().body(p.toString()).post("/pet");
    assertThat(r.statusCode(), anyOf(is(200), is(201))); schema = SimpleSchemaGenerator.generate(M.readTree(r.asString())).toString();
  }
  @When("I get the pet by id") public void get(){ Response r=BaseApi.givenSpec().get("/pet/{id}", petId); assertThat(r.statusCode(), is(200)); SchemaValidator.validate(schema, r.asString()); }
  @And("I update the pet name to {string} and status to {string}") public void upd(String n,String s)throws Exception{
    ObjectNode p=M.createObjectNode(); p.put("id",petId); p.put("name",n); p.put("status",s); p.putArray("photoUrls").add("https://y");
    Response r=BaseApi.givenSpec().body(p.toString()).put("/pet"); assertThat(r.statusCode(), anyOf(is(200), is(201))); SchemaValidator.validate(schema, r.asString());
  }
  @And("I can find the pet by status {string}") public void find(String st){ Response r=BaseApi.givenSpec().queryParam("status",st).get("/pet/findByStatus"); assertThat(r.statusCode(), is(200)); assertThat(r.asString(), containsString(String.valueOf(petId))); }
  @Then("I delete the pet and verify it is gone") public void del(){ Response d=BaseApi.givenSpec().delete("/pet/{id}",petId); assertThat(d.statusCode(), anyOf(is(200), is(204))); Response g=BaseApi.givenSpec().get("/pet/{id}",petId); assertThat(g.statusCode(), anyOf(is(404), is(400))); }
  @When("I get a pet with non-existing id {long}") public void getNeg(Long id){ Response r=BaseApi.givenSpec().get("/pet/{id}", id); assertThat(r.statusCode(), anyOf(is(404), is(400))); }
  @When("I create a pet with missing mandatory fields") public void createNeg(){ Response r=BaseApi.givenSpec().body("{}").post("/pet"); assertThat(r.statusCode(), anyOf(is(400), is(405), is(500))); }

}