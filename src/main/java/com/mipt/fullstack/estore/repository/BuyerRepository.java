package com.mipt.fullstack.estore.repository;

import com.mipt.fullstack.estore.data.Buyer;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BuyerRepository extends JpaRepository<Buyer, Long> {

}
