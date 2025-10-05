package br.edu.infnet.reserva_detalhe_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ReservaDetalheApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReservaDetalheApiApplication.class, args);
	}

}
