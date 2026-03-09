package com.literalura;

import com.literalura.service.ConsoleMenuService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {

    private final ConsoleMenuService consoleMenuService;

    public LiterAluraApplication(ConsoleMenuService consoleMenuService) {
        this.consoleMenuService = consoleMenuService;
    }

    public static void main(String[] args) {
        SpringApplication.run(LiterAluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        consoleMenuService.showMenu();
    }
}
