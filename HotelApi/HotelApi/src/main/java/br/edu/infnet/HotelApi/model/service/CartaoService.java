package br.edu.infnet.HotelApi.model.service;

import org.springframework.stereotype.Service;

import br.edu.infnet.HotelApi.clients.ReservaDetalheApiClient;
import br.edu.infnet.HotelApi.model.domain.CartaoCredito;

@Service
public class CartaoService {

    private final ReservaDetalheApiClient reservaDetalheApiClient;

    public CartaoService(ReservaDetalheApiClient reservaDetalheApiClient) {
        this.reservaDetalheApiClient = reservaDetalheApiClient;
    }
	
	public CartaoCredito obterPorId(Integer id) {
		return reservaDetalheApiClient.obterPorId(id);
	}
}
