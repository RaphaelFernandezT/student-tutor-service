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
			locRepo.save(new Location(null, "Kostka Hall", "301"));
			locRepo.save(new Location(null, "Kostka Hall", "302"));
			locRepo.save(new Location(null, "Gonzaga Hall", "312"));
			locRepo.save(new Location(null, "CTC", "106"));
			locRepo.save(new Location(null, "CTC", "107"));
			locRepo.save(new Location(null, "SOM", "202"));
			locRepo.save(new Location(null, "SOM", "203"));
			locRepo.save(new Location(null, "SOM", "204"));
			locRepo.save(new Location(null, "Sec A", "210"));
			locRepo.save(new Location(null, "Sec A", "211"));
		}
	}
}
