package com.mipt.fullstack.estore.repository;

import com.mipt.fullstack.estore.data.Item;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ItemRepository extends JpaRepository<Item, Long> {
}
