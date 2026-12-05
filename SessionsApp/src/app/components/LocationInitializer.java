package app.components;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.Location;
import app.repositories.LocationRepository;

@Component
public class LocationInitializer {
	
	@Autowired
	private LocationRepository locRepo;
	
	@PostConstruct
	public void init() {
		if (locRepo.count() == 0) {
			locRepo.save(new Location(null, "SEC A", "210"));
			locRepo.save(new Location(null, "SEC B", "305"));
			locRepo.save(new Location(null, "CTC", "102"));
			locRepo.save(new Location(null, "Faura Hall", "201"));
			locRepo.save(new Location(null, "Rizal Library", "SR-3"));
		}
	}
}
