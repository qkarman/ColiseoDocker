package com.coliseo;

import com.coliseo.entity.Centinela;
import com.coliseo.repository.CentinelaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ColiseoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ColiseoApplication.class, args);
	}

	@Bean
	public CommandLineRunner init(CentinelaRepository centinelaRepository)
	{
	//Aqui se crea un objeto Enemigo y se le asignas sus atributos mediante los setters
	return args ->
	{
		System.out.println("Hola desde docker");
			Centinela centinela = new Centinela();
			centinela.setName("Esqueleto");
			centinela.setLife(50);
			centinela.setDamage(3);
			//centinela.set(2);
			//centinela.setHabilidad("Hachazo");
			centinela.setDescripcion("Orco de los montes");



	centinelaRepository.save(centinela); //Se guarda el enemigo en la base de datos

	//Imprimir el objeto se llama con toString de lombok
	System.out.println(centinela);
	};
	}
}
