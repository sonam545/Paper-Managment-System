package com.example.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Entity.BaseEntity;
public interface BaseRepository extends JpaRepository<BaseEntity, Long> {
}
