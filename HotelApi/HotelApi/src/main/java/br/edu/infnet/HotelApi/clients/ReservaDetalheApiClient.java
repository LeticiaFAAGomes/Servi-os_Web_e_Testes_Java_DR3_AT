package br.edu.infnet.HotelApi.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import br.edu.infnet.HotelApi.model.domain.CartaoCredito;

@FeignClient(name = "ReservaDetalheApiClient", url="${url.filme.detalhe}")
public interface ReservaDetalheApiClient {
	
	@GetMapping("/cartao/{id}")
	CartaoCredito obterPorId(@PathVariable Integer id);
}
