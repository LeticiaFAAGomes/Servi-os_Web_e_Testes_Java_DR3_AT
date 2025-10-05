package br.edu.infnet.reserva_detalhe_api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import br.edu.infnet.reserva_detalhe_api.model.clients.HospedeFeignClient;
import br.edu.infnet.reserva_detalhe_api.model.domain.CartaoCredito;
import br.edu.infnet.reserva_detalhe_api.model.domain.Hospede;

@Component
public class DetalheReservaLoader implements ApplicationRunner {

    private final HospedeFeignClient hospedeFeignClient;

    @Value("${hospede.token}")
    private String token;

    public DetalheReservaLoader(HospedeFeignClient hospedeFeignClient) {
        this.hospedeFeignClient = hospedeFeignClient;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        Hospede hospede = hospedeFeignClient.obterHospede(token, "credit_card");

        CartaoCredito cartao = hospede.getCredit_card();

        System.out.println("Cartão de Crédito:");
        System.out.println("Tipo: " + cartao.getType());
        System.out.println("Número: " + cartao.getNumber());

        System.out.println("Validade: " + cartao.getExpiration());
    }
}

