package app.components;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.User;
import app.repositories.UserRepository;

@Component
public class UserInitializer {
	
	@Autowired
	private UserRepository userRepo;
	
	@PostConstruct
	public void init() {
		if (userRepo.count() == 0) {
			userRepo.save(new User(null, "Jacob Nash",    "BS CS",   "tutee", "+639170505555"));
			userRepo.save(new User(null, "Juan Dela Cruz",     "BS CS",   "tutor", "+639172223333"));
			userRepo.save(new User(null, "Cres Wiyc",    "BS ME",   "tutee", "+639176776767"));
			userRepo.save(new User(null, "Jia Mint",    "BS MIS",  "tutor", "+639178005000"));
			userRepo.save(new User(null, "Rosita Lopez",     "BS Math", "tutee", "+639170000000"));
		}
	}
	
}
