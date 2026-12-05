package app.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import app.entity.Events;

@Repository
public interface EventRepository extends JpaRepository <Events, Long> {
	
	public List<Events> findBySessionTitle(String sessionTitle);

}
