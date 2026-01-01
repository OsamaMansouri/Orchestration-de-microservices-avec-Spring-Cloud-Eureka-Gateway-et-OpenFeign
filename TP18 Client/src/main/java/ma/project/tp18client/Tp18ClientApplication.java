package ma.project.tp18client;

import ma.project.tp18client.entities.Client;
import ma.project.tp18client.repositories.ClientRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableDiscoveryClient
public class Tp18ClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp18ClientApplication.class, args);
    }

    @Bean
    CommandLineRunner initialiserBaseH2(ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(new Client(null, "Jean Dupont", 28f));
            clientRepository.save(new Client(null, "Marie Martin", 32f));
            clientRepository.save(new Client(null, "Pierre Bernard", 25f));
        };
    }
}
