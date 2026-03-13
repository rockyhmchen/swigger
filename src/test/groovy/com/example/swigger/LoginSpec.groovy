package com.example.swigger

import com.example.swigger.model.Role
import com.example.swigger.model.User
import com.example.swigger.repository.RoleRepository
import com.example.swigger.repository.UserRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.test.web.servlet.MockMvc
import spock.lang.Specification

import static org.hamcrest.Matchers.is
import static org.hamcrest.Matchers.notNullValue
import static org.springframework.http.MediaType.APPLICATION_JSON
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, classes = Application.class)
class LoginSpec extends Specification {

  @Autowired
  MockMvc webTester

  @Autowired
  UserRepository userRepository

  @Autowired
  RoleRepository roleRepository

  @Autowired
  PasswordEncoder passwordEncoder

  def cleanup() {
    userRepository.deleteAll()
    roleRepository.deleteAll()
  }

  def "Should successfully log in"() {
    given: "A role and an user in the database"
    def testRole = new Role()
    testRole.setId(UUID.randomUUID().toString())
    testRole.setName("Culture")
    roleRepository.save(testRole)

    def testUser = new User()
    testUser.setId(UUID.randomUUID().toString())
    testUser.setName("Test User")
    testUser.setEmail("carol@example.com")
    testUser.setPassword(passwordEncoder.encode("culture123"))
    testUser.setRole(testRole)
    userRepository.save(testUser)

    and: "A valid login request json"
    def requestJson = """
{
  "username": "carol@example.com",
  "password": "culture123"
}
"""

    when: "Calling the login API endpoint"
    def response = webTester.perform(
      post("/login")
        .contentType(APPLICATION_JSON)
        .content(requestJson)
    )

    then: "Should return HTTP status 200"
    response.andDo(print())
      .andExpect(status().isOk())
      .andExpect(jsonPath("token", is(notNullValue())))
  }

  def "Should fail the log in when the password is invalid"() {
    given: "A role and an user in the database"
    def testRole = new Role()
    testRole.setId(UUID.randomUUID().toString())
    testRole.setName("Culture")
    roleRepository.save(testRole)

    def testUser = new User()
    testUser.setId(UUID.randomUUID().toString())
    testUser.setName("Test User")
    testUser.setEmail("carol@example.com")
    testUser.setPassword(passwordEncoder.encode("culture123"))
    testUser.setRole(testRole)
    userRepository.save(testUser)

    and: "A login request json with an invalid password"
    def requestJson = """
{
  "username": "carol@example.com",
  "password": "invalid"
}
"""

    when: "Calling the login API endpoint"
    def response = webTester.perform(
      post("/login")
        .contentType(APPLICATION_JSON)
        .content(requestJson)
    )

    then: "Should return HTTP status 401"
    response.andDo(print())
      .andExpect(status().isUnauthorized())
  }

  def "Should fail the log in when the email doesn't exist in the database"() {
    given: "A role and an user in the database"
    def testRole = new Role()
    testRole.setId(UUID.randomUUID().toString())
    testRole.setName("Culture")
    roleRepository.save(testRole)

    def testUser = new User()
    testUser.setId(UUID.randomUUID().toString())
    testUser.setName("Test User")
    testUser.setEmail("carol@example.com")
    testUser.setPassword(passwordEncoder.encode("culture123"))
    testUser.setRole(testRole)
    userRepository.save(testUser)

    and: "A login request json with an invalid username"
    def requestJson = """
{
  "username": "something@example.com",
  "password": "culture123"
}
"""

    when: "Calling the login API endpoint"
    def response = webTester.perform(
      post("/login")
        .contentType(APPLICATION_JSON)
        .content(requestJson)
    )

    then: "Should return HTTP status 401"
    response.andDo(print())
      .andExpect(status().isUnauthorized())
  }
}
