package com.devsuperior.movieflix.repositories;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.projections.MovieProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Long> {




    @Query(nativeQuery = true, value = """
            SELECT tb_movie.id AS id,
            tb_movie.title,                   
            tb_movie.sub_title,
            tb_movie.movie_year, 
            tb_movie.img_url,
            tb_genre.id AS genre_id, 
            tb_genre.name AS genre_name
            FROM tb_movie
            INNER JOIN tb_genre ON tb_genre.id = tb_movie.genre_id
            WHERE (:genreId IS NULL OR  tb_genre.id IN (:genreId))
            ORDER BY tb_movie.title ASC
            """, countQuery = """
              SELECT COUNT(*)
               FROM tb_movie
               INNER JOIN tb_genre ON tb_genre.id = tb_movie.genre_id
               WHERE (:genreId IS NULL OR tb_genre.id IN (:genreId))
            """)
    Page<MovieProjection> searchMovie(
            @PathVariable List<Long> genreId,
            Pageable pageable
    );

    @Query("SELECT obj FROM Movie obj JOIN FETCH obj.genre WHERE obj.id IN :movieIds")
    List<Movie> searchMovieWithGenres(
            List<Long> movieIds
    );


}
