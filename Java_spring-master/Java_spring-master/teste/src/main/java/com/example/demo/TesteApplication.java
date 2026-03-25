package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@SpringBootApplication
public class TesteApplication {
	
	@RequestMapping("/hello")
	public String helloWorld(){
		return "Hello World!" ;
		
			
	}
	
		
		@PostMapping("/contato")
		public String criaContato(){
			return "Contato criado com sucesso" ;
			
				
		}
		
		
		@PutMapping("/Atualizar")
		public String atualizarContato(){
			return "Atualização de Contato Concluida" ;
		}
		
			@DeleteMapping("/Deletar")
			public String deletarContato(){
				return "Contato Deletado" ;
				
		}
	public static void main(String[] args) {
		SpringApplication.run(TesteApplication.class, args);
	}

}
