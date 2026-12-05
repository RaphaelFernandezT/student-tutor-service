package app.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import app.entity.Events;
import app.entity.TutoringSession;

@Repository
public interface TutoringSessionRepository extends JpaRepository <TutoringSession, Long >{
	
	public List<TutoringSession> findByCourse(String course);
	
	public TutoringSession findByPk(Long pk);
	
	@Query("select t FROM Events t WHERE t.time BETWEEN :start AND :end")
	List<Events> getSessionsToRemind(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

}
