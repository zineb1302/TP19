package Service_Client.client;

import entities.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import repositories.ClientRepository;


@Configuration

public class H2InitConfig {
	
	private final ClientRepository clientRepository;
	
	@Autowired
	public H2InitConfig(ClientRepository clientRepository) {
		this.clientRepository = clientRepository;
	}
	
	@Bean
	CommandLineRunner initialiserBaseH2() {
		return args -> {
			clientRepository.save(new Client(null, "Rabab SELIMANI", 23f));
			clientRepository.save(new Client(null, "Amal RAMI", 22f));
			clientRepository.save(new Client(null, "Samir SAFI", 22f));
		};
	}
}
