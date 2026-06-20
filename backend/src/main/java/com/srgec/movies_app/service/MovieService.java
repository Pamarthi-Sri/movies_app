package com.srgec.movies_app.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.srgec.movies_app.model.Movies;
import com.srgec.movies_app.repository.MovieRepository;

@Service
public class MovieService {
    private final MovieRepository repository;

    public MovieService(MovieRepository repository) {
        this.repository = repository;
    }
    //Pageable is a interface and pageRequest is a class that implements pageable interface
    
    public List<Movies> getMovies(int page,int size){
        Pageable request= PageRequest.of(page,size,Sort.by("title").descending());     //obj creation
        Page<Movies> pages= repository.findAll(request);    //it takes page request
        return pages.getContent();     //get the movies details
    }
    
}
