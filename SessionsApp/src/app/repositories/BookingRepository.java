package app.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long>{
	
	List<Booking> findByBooking(Long pk);
	
	List<Booking> findByEventsPk(Long eventPk);
	
	List<Booking> findByPk(Long pk);

}
