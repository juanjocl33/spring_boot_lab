package com.example.servingwebcontent.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.servingwebcontent.entity.CompraEntity;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

@Repository
public interface CompraRepository extends CrudRepository<CompraEntity, Integer> {
    @Query("""
        SELECT c 
        FROM CompraEntity c 
        JOIN FETCH c.cliente ci
        JOIN FETCH c.videojuego v
        """)
    List<CompraEntity> findComprasConDetalle();
}
