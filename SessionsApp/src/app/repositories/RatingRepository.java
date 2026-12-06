package app.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import app.entity.Rating;

@Repository
public interface RatingRepository extends JpaRepository <Rating, Long> {

	public List<Rating> findByTutorPk(Long pk);

	public List<Rating> findBySession(Long pk);

}
