package com.redsocial.repository;

import com.redsocial.model.Like;
import com.redsocial.model.LikeId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeRepository extends JpaRepository<Like, LikeId> {

    int countByPostId(Long postId);
    boolean existsByUsuarioIdAndPostId(Long usuarioId, Long postId);
}
