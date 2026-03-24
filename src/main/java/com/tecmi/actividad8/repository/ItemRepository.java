package com.tecmi.actividad8.repository;

import com.tecmi.actividad8.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}