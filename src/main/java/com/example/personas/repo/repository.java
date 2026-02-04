package com.example.personas.repo;

import com.example.personas.model.persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface repository extends JpaRepository<persona, Long> {}
