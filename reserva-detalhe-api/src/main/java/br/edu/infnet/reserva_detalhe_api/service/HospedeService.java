package br.edu.infnet.reserva_detalhe_api.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import br.edu.infnet.reserva_detalhe_api.model.clients.HospedeFeignClient;
import br.edu.infnet.reserva_detalhe_api.model.domain.CartaoCredito;
import br.edu.infnet.reserva_detalhe_api.model.domain.Hospede;

@Service
public class HospedeService {

    private final HospedeFeignClient hospedeFeignClient;

    @Value("${hospede.token}")
    private String token;

    private Map<Long, CartaoCredito> cartoes = new HashMap<>();

    public HospedeService(HospedeFeignClient hospedeFeignClient) {
        this.hospedeFeignClient = hospedeFeignClient;
    }

    public CartaoCredito buscarPorId(Long id) {
        if (!cartoes.containsKey(id)) {
            Hospede hospede = hospedeFeignClient.obterHospede(token, "credit_card");
            CartaoCredito cartao = hospede.getCredit_card();
            cartao.setId(id);
            cartoes.put(id, cartao);
        }
        return cartoes.get(id);
    }
}




