package br.edu.infnet.reserva_detalhe_api.model.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Hospede {

    private CartaoCredito credit_card;
	
    public CartaoCredito getCredit_card() {
        return credit_card;
    }

    public void setCredit_card(CartaoCredito credit_card) {
        this.credit_card = credit_card;
    }
	
}
