package com.example.swigger

import com.example.swigger.model.Role
import com.example.swigger.model.Snack
import com.example.swigger.model.SnackType
import com.example.swigger.model.User
import com.example.swigger.repository.RoleRepository
import com.example.swigger.repository.SnackRepository
import com.example.swigger.repository.SnackTypeRepository
import com.example.swigger.repository.UserRepository
import groovy.json.JsonSlurper
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.http.HttpHeaders
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.test.web.servlet.MockMvc
import spock.lang.Specification

import static org.springframework.http.MediaType.APPLICATION_JSON
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = Application.class)
class ListSnackSpec extends Specification {

  @Autowired
  MockMvc webTester

  @Autowired
  SnackTypeRepository snackTypeRepository

  @Autowired
  SnackRepository snackRepository

  @Autowired
  UserRepository userRepository

  @Autowired
  RoleRepository roleRepository

  @Autowired
  PasswordEncoder passwordEncoder

  def testSnackTypeA, testSnackTypeB, testSnackTypeC

  def setup() {
    given: "3 snack types in the database"
    testSnackTypeA = new SnackType()
    testSnackTypeA.setId(UUID.randomUUID().toString())
    testSnackTypeA.setName("Fruit")
    snackTypeRepository.save(testSnackTypeA)

    testSnackTypeB = new SnackType()
    testSnackTypeB.setId(UUID.randomUUID().toString())
    testSnackTypeB.setName("Coffee")
    snackTypeRepository.save(testSnackTypeB)

    testSnackTypeC = new SnackType()
    testSnackTypeC.setId(UUID.randomUUID().toString())
    testSnackTypeC.setName("Doughnut")
    snackTypeRepository.save(testSnackTypeC)

    and: "Some snacks in the database"
    def testSnackA = new Snack()
    testSnackA.setId(UUID.randomUUID().toString())
    testSnackA.setName("Apple")
    testSnackA.setType(testSnackTypeA)
    snackRepository.save(testSnackA)

    def testSnackB = new Snack()
    testSnackB.setId(UUID.randomUUID().toString())
    testSnackB.setName("Cappuccino")
    testSnackB.setType(testSnackTypeB)
    snackRepository.save(testSnackB)

    def testSnackC = new Snack()
    testSnackC.setId(UUID.randomUUID().toString())
    testSnackC.setName("Glazed Doughnut")
    testSnackC.setType(testSnackTypeC)
    snackRepository.save(testSnackC)
  }

  def cleanup() {
    userRepository.deleteAll()
    roleRepository.deleteAll()
    snackRepository.deleteAll()
    snackTypeRepository.deleteAll()
  }

  def "Should return all snacks based on the role logged in"() {
    given: "Rola and user in the database"
    def testRole = new Role()
    testRole.setId(UUID.randomUUID().toString())
    testRole.setName("Role")
    testRole.setAllowedSnackTypes([testSnackTypeA, testSnackTypeB, testSnackTypeC])
    roleRepository.save(testRole)

    def testUser = new User()
    testUser.setId(UUID.randomUUID().toString())
    testUser.setName("Test User")
    testUser.setEmail("user@example.com")
    testUser.setPassword(passwordEncoder.encode("password01"))
    testUser.setRole(testRole)
    userRepository.save(testUser)

    and: "login as an user"
    def loginResponse = webTester.perform(
      post("/login")
        .contentType(APPLICATION_JSON)
        .content("""{"username": "user@example.com","password": "password01"}""")
    )
    def loginResp = loginResponse.andReturn().getResponse().getContentAsString()
    def loginRespJson = new JsonSlurper().parseText(loginResp)

    when: "Calling the getting snack list API endpoint with JWT"
    def response = webTester.perform(
      get("/snacks")
        .contentType(APPLICATION_JSON)
        .header(HttpHeaders.AUTHORIZATION, "Bearer " + loginRespJson.token)
    )

    then: "Should return available snacks"
    response.andExpect(status().isOk())
      .andExpect(jsonPath("\$.length()").value(3))
  }

  def "Should return two types of snacks based on the role logged in"() {
    given: "Rola and user in the database"
    def testRole = new Role()
    testRole.setId(UUID.randomUUID().toString())
    testRole.setName("Role")
    testRole.setAllowedSnackTypes([testSnackTypeA, testSnackTypeB])
    roleRepository.save(testRole)

    def testUser = new User()
    testUser.setId(UUID.randomUUID().toString())
    testUser.setName("Test User")
    testUser.setEmail("user@example.com")
    testUser.setPassword(passwordEncoder.encode("password01"))
    testUser.setRole(testRole)
    userRepository.save(testUser)

    and: "login as an user"
    def loginResponse = webTester.perform(
      post("/login")
        .contentType(APPLICATION_JSON)
        .content("""{"username": "user@example.com","password": "password01"}""")
    )
    def loginResp = loginResponse.andReturn().getResponse().getContentAsString()
    def loginRespJson = new JsonSlurper().parseText(loginResp)

    when: "Calling the getting snack list API endpoint with JWT"
    def response = webTester.perform(
      get("/snacks")
        .contentType(APPLICATION_JSON)
        .header(HttpHeaders.AUTHORIZATION, "Bearer " + loginRespJson.token)
    )

    then: "Should return available snacks"
    response.andExpect(status().isOk())
      .andExpect(jsonPath("\$.length()").value(2))
  }

  def "Should return one type of snacks based on the role logged in"() {
    given: "Rola and user in the database"
    def testRole = new Role()
    testRole.setId(UUID.randomUUID().toString())
    testRole.setName("Role")
    testRole.setAllowedSnackTypes([testSnackTypeA])
    roleRepository.save(testRole)

    def testUser = new User()
    testUser.setId(UUID.randomUUID().toString())
    testUser.setName("Test User")
    testUser.setEmail("user@example.com")
    testUser.setPassword(passwordEncoder.encode("password01"))
    testUser.setRole(testRole)
    userRepository.save(testUser)

    and: "login as an user"
    def loginResponse = webTester.perform(
      post("/login")
        .contentType(APPLICATION_JSON)
        .content("""{"username": "user@example.com","password": "password01"}""")
    )
    def loginResp = loginResponse.andReturn().getResponse().getContentAsString()
    def loginRespJson = new JsonSlurper().parseText(loginResp)

    when: "Calling the getting snack list API endpoint with JWT"
    def response = webTester.perform(
      get("/snacks")
        .contentType(APPLICATION_JSON)
        .header(HttpHeaders.AUTHORIZATION, "Bearer " + loginRespJson.token)
    )

    then: "Should return available snacks"
    response.andExpect(status().isOk())
      .andExpect(jsonPath("\$.length()").value(1))
  }

  def "Should return HTTP status 401 when not logged in"() {
    when: "Calling the getting snack list API endpoint without passing the JWT"
    def response = webTester.perform(
      get("/snacks")
        .contentType(APPLICATION_JSON)
    )

    then: "Should return HTTP status 401"
    response.andDo(print())
      .andExpect(status().isUnauthorized())
  }
}
