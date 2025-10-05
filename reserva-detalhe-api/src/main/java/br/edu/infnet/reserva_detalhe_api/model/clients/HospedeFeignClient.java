package br.edu.infnet.reserva_detalhe_api.model.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import br.edu.infnet.reserva_detalhe_api.model.domain.Hospede;

@FeignClient(name = "HospedeFeignClient", url = "${hospede.url}")
public interface HospedeFeignClient {

    @GetMapping("/faker")
    Hospede obterHospede(@RequestParam("token") String token, @RequestParam("fields") String fields);
}

