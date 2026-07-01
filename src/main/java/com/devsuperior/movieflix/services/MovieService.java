package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.projections.MovieProjection;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.repositories.ReviewRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;
import com.devsuperior.movieflix.util.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Transactional(readOnly = true)
    public MovieDetailsDTO findById(Long id) {

        Optional<Movie> movie = movieRepository.findById(id);
        Movie entity = movie.orElseThrow(() -> new ResourceNotFoundException("Entity not Found"));

        return new MovieDetailsDTO(entity);
    }

    @SuppressWarnings("unchecked")
    @Transactional(readOnly = true)
    public Page<MovieDetailsDTO> findByGenderIdPaged(String genreId, Pageable pageable) {

        List<Long> genreIds = null;
        if (!"0".equals(genreId)) {
            genreIds = Arrays.stream(genreId.split(",")).map(Long::parseLong).toList();
        }

        Page<MovieProjection> page = movieRepository.searchMovie(genreIds, pageable);
        List<Long> movieIds = page.map(x -> x.getId()).toList();

        List<Movie> entities = movieRepository.searchMovieWithGenres(movieIds);
        entities = (List<Movie>) Utils.replace(page.getContent(), entities);

        List<MovieDetailsDTO> dto = entities.stream().map(MovieDetailsDTO::new).toList();

        return new PageImpl<>(dto, page.getPageable(), page.getTotalElements());
    }


    @Transactional(readOnly = true)
    public List<ReviewDTO> searchReviewByMovieId(Long movieIds) {
        List<Review> reviews = reviewRepository.searchReviewByMovieID(movieIds);
        return reviews.stream().map(ReviewDTO::new).toList();
    }


}
