package com.devsuperior.movieflix.repositories;

import com.devsuperior.movieflix.entities.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {


    @Query("SELECT obj FROM Review obj JOIN FETCH obj.movie WHERE obj.movie.id IN :movieId")
    List<Review> searchReviewByMovieID(
            @PathVariable Long movieId
    );
}
