package hu.mik.pte.prog5.etterem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin
@SpringBootApplication
public class EtteremApplication {

	public static void main(String[] args) {
		SpringApplication.run(EtteremApplication.class, args);
	}

}
