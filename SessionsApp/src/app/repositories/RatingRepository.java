package app.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import app.entity.Rating;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long>{

}
