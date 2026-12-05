package app.components;
import java.util.List;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import app.entity.Location;
import app.repositories.LocationRepository;

@Component
public class LocationComponent {
	
	@Autowired
	private LocationRepository repo;
	
	@PostConstruct
	public void init() {
		if (repo.count() < 10) {
			Location l1 = new Location();
			l1.setBuildingName("Kostka Hall");
			l1.setRoomNumber("301");
			repo.save(l1);
			
			Location l2 = new Location();
			l1.setBuildingName("Kostka Hall");
			l1.setRoomNumber("302");
			repo.save(l2);
			
			Location l3 = new Location();
			l1.setBuildingName("Gonzaga Hall");
			l1.setRoomNumber("312");
			repo.save(l3);

			Location l4 = new Location();
			l1.setBuildingName("CTC");
			l1.setRoomNumber("106");
			repo.save(l4);
			
			Location l5 = new Location();
			l1.setBuildingName("CTC");
			l1.setRoomNumber("107");
			repo.save(l5);
			
			Location l6 = new Location();
			l1.setBuildingName("SOM");
			l1.setRoomNumber("202");
			repo.save(l6);
			
			Location l7 = new Location();
			l1.setBuildingName("SOM");
			l1.setRoomNumber("203");
			repo.save(l7);
			
			Location l8 = new Location();
			l1.setBuildingName("SOM");
			l1.setRoomNumber("204");
			repo.save(l8);
			
			Location l9 = new Location();
			l1.setBuildingName("Sec A");
			l1.setRoomNumber("210");
			repo.save(l9);
			
			Location l10 = new Location();
			l1.setBuildingName("Sec A");
			l1.setRoomNumber("211");
			repo.save(l10);
		}
	}
	
	public List<Location> getLocation() {
		List<Location> allLocation = repo.findAll();
		return allLocation;
	}
	
	public Location makeLocation(String building, String roomNo) {
		Location newL = new Location();
		newL.setBuildingName(building);
		newL.setRoomNumber(roomNo);
		repo.save(newL);
		return newL;
	}
	
}
