package com.example.servingwebcontent.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.servingwebcontent.entity.VideojuegoEntity;

@Repository
public interface VideoJuegoRepository extends CrudRepository<VideojuegoEntity, Integer> {

}
