package com.produtoapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

@SpringBootApplication
public class ProdutoApiApplication {
    
    private static final String URL = "http://localhost:8080";
    
    public static void main(String[] args) {
        SpringApplication.run(ProdutoApiApplication.class, args);
    }
    
    @EventListener(ApplicationReadyEvent.class)
    public void abrirNavegador() {
        System.out.println("\n===============================================");
        System.out.println("Aplicação iniciada com sucesso!");
        System.out.println("Abrindo navegador em: " + URL);
        System.out.println("===============================================\n");
        
        try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                Desktop.getDesktop().browse(new URI(URL));
            } else {
                // Fallback para sistemas que não suportam Desktop.browse
                Runtime runtime = Runtime.getRuntime();
                String os = System.getProperty("os.name").toLowerCase();
                
                if (os.contains("win")) {
                    runtime.exec("rundll32 url.dll,FileProtocolHandler " + URL);
                } else if (os.contains("mac")) {
                    runtime.exec("open " + URL);
                } else if (os.contains("nix") || os.contains("nux")) {
                    runtime.exec("xdg-open " + URL);
                }
            }
        } catch (IOException | URISyntaxException e) {
            System.err.println("Não foi possível abrir o navegador automaticamente.");
            System.err.println("Por favor, acesse manualmente: " + URL);
            e.printStackTrace();
        }
    }
}
