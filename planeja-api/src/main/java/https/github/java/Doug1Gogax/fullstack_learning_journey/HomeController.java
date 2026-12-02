package https.github.java.Doug1Gogax.fullstack_learning_journey;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/")
	public String home() {
		return "A API Planeja esta funcionando. Acesse /h2-console para abrir o console H2.";
	}
}
