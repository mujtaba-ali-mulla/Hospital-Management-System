package com.mulla.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mulla.app.entity.Bill;

@Repository
public interface BillRepo extends JpaRepository<Bill,Long> {

}
