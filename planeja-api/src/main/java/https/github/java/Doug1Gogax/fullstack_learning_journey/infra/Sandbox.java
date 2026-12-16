package https.github.java.Doug1Gogax.fullstack_learning_journey.infra;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import https.github.java.Doug1Gogax.fullstack_learning_journey.dominio.cartao.CartaoRepository;
import https.github.java.Doug1Gogax.fullstack_learning_journey.dominio.cartao.model.BandeiraCartao;
import https.github.java.Doug1Gogax.fullstack_learning_journey.dominio.cartao.model.CartaoEntity;

@Component
public class Sandbox {

    @Autowired
    private CartaoRepository repository;

    public void salvarCartão(){
        CartaoEntity cartao = new CartaoEntity(){};
        cartao.setNome("ITAU Personalité");
        cartao.setBandeira(BandeiraCartao.AMERICAN_EXPRESS);

        repository.save(cartao);
    }

}
