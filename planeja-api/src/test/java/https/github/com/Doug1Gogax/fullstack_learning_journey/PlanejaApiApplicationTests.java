package https.github.com.Doug1Gogax.fullstack_learning_journey;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@AutoConfigureMockMvc
@SpringBootTest(
		classes = https.github.java.Doug1Gogax.fullstack_learning_journey.PlanejaApiApplication.class,
		webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PlanejaApiApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test 
	void contextoCarregado() {
	}

	@Test
	void rotaRaizRetornaStatusDaApi() throws Exception {
		MvcResult result = mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andReturn();

		assertThat(result.getResponse().getContentAsString())
				.contains("A API Planeja esta funcionando");
	}

}
