package com.shrujal.placement.Repository;

import com.shrujal.placement.Entity.Connection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConnectionRepository extends JpaRepository<Connection, Long> {
    Optional<Connection> findByFromUserIdAndToUserId(Long id1 , Long id2);
    Optional<Connection> findByIdAndFromUserId(Long cid , Long id);
}