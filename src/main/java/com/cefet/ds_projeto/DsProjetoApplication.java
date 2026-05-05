package com.cefet.ds_projeto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class DsProjetoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DsProjetoApplication.class, args);

		 BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	        String hash = encoder.encode("123456");
	        System.out.println(hash);
	}
}