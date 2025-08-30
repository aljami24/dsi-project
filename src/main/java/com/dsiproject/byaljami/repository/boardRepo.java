package com.dsiproject.byaljami.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dsiproject.byaljami.entities.Board;

public interface boardRepo extends JpaRepository<Board, Long> {

}
