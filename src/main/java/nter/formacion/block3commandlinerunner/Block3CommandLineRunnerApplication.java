package nter.formacion.block3commandlinerunner;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Block3CommandLineRunnerApplication {

    public static void main(String[] args) {
        SpringApplication.run(Block3CommandLineRunnerApplication.class, args);
    }

    @PostConstruct
    public void init(){
        System.out.println("Hola desde la clase inicial");
    }
}
