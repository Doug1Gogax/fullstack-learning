package https.github.java.Doug1Gogax.fullstack_learning_journey.dominio.cartao;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import https.github.java.Doug1Gogax.fullstack_learning_journey.dominio.cartao.model.CartaoEntity;

public interface CartaoRepository extends JpaRepository <CartaoEntity, UUID> {

}
