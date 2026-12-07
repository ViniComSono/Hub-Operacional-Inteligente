package com.Project.Hub_Operacional_Inteligente;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class HubOperacionalInteligenteApplication {

	public static void main(String[] args) {
		SpringApplication.run(HubOperacionalInteligenteApplication.class, args);
	}

}
