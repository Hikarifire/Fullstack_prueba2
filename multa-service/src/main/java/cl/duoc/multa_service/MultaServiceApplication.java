package cl.duoc.multa_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MultaServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(MultaServiceApplication.class, args);
	}

}
