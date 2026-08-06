package com.itb.tcc.mif3an.pizzariamodelo;

import com.itb.tcc.mif3an.pizzariamodelo.auth.AuthenticationService;
import com.itb.tcc.mif3an.pizzariamodelo.dto.auth.RegisterRequest;
import com.itb.tcc.mif3an.pizzariamodelo.model.enums.TipoUsuario;
import com.itb.tcc.mif3an.pizzariamodelo.model.services.UsuarioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PizzariamodeloApplication {

    private final UsuarioService usuarioService;
    private final AuthenticationService authenticationService;

    public PizzariamodeloApplication(UsuarioService usuarioService, AuthenticationService authenticationService) {
        this.usuarioService = usuarioService;
        this.authenticationService = authenticationService;
    }

	public static void main(String[] args) {

        SpringApplication.run(PizzariamodeloApplication.class, args);

        System.out.println("Servidor respondendo da porta 8080");
	}

    @Bean
    CommandLineRunner run() {

        return args -> {

            try {
                String emailAdmin = "admin@pizzaria.com.br";
                usuarioService.findByEmail(emailAdmin);
                System.out.println("Admin padrão já está cadastrado");
            } catch (Exception e) {
                authenticationService.register(new RegisterRequest("Administrador", "admin@pizzaria.com.br", "123", TipoUsuario.ADMIN));
            }
        };
    }
}
