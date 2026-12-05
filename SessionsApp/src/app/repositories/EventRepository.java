package app.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import app.entity.Events;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository <Events, Long> {
	
	public Events findBySessionTitle(String sessionTitle);
	
	@Query(value = "SELECT * FROM events WHERE course = :course ORDER BY RAND() LIMIT 1", nativeQuery = true) 
	Events findRandomByCourse(@Param("course") String course);
	//query that uses mysql rand to get random events
	
	@Query("SELECT i FROM Item i WHERE i.currentStudents != i.maxStudents")
    List<Events> findAllWhereCurrentStudentsNotEqualToMaxStudents();
	
	List<Events> findByOrgIsNotNull();
}
