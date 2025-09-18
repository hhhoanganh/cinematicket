package com.cinema.repository;

import com.cinema.entity.BookingSeat;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingSeatRepository extends CrudRepository<BookingSeat, Long> {}
