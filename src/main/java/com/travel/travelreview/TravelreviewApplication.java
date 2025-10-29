package com.travel.travelreview;

import com.travel.travelreview.model.Destination;
import com.travel.travelreview.repository.DestinationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TravelreviewApplication {

	public static void main(String[] args) {
		SpringApplication.run(TravelreviewApplication.class, args);
	}

	@Bean
	CommandLineRunner initData(DestinationRepository repo) {
		return args -> {
			// Clears old data on every restart
			repo.deleteAll();

			// Tamil Nadu & India
			repo.save(new Destination("Ooty", "Beautiful hill station with tea gardens and lakes", "Tamil Nadu, India"));
			repo.save(new Destination("Kodaikanal", "Popular destination with misty hills", "Tamil Nadu, India"));
			repo.save(new Destination("Chennai", "Capital city famous for Marina Beach and temples", "Tamil Nadu, India"));
			repo.save(new Destination("Madurai", "City of temples, home to Meenakshi Amman Temple", "Tamil Nadu, India"));
			repo.save(new Destination("Rameswaram", "Sacred island city connected by Pamban Bridge", "Tamil Nadu, India"));

			// International
			repo.save(new Destination("Paris", "City of love, home to the Eiffel Tower and Louvre Museum", "France"));
			repo.save(new Destination("Dubai", "Futuristic city known for Burj Khalifa and luxury shopping", "United Arab Emirates"));
			repo.save(new Destination("Tokyo", "Vibrant city blending modern tech with rich culture", "Japan"));
			repo.save(new Destination("Bali", "Tropical island paradise with beaches and temples", "Indonesia"));
			repo.save(new Destination("Switzerland", "Picturesque country with the Alps and scenic lakes", "Europe"));
		};
	}
}
