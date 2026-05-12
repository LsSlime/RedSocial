package com.redsocial.repository;

import com.redsocial.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    // Posts de un usuario concreto ordenados del mas nuevo al mas viejo
    List<Post> findByUsuarioIdOrderByFechaCreacionDesc(Long usuarioId);
}
