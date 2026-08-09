package com.mulla.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mulla.app.entity.Bill;
import com.mulla.app.service.BillService;

@RestController
@RequestMapping("/api/v1/bills")
public class BillController {
	private final BillService billService;
	
public BillController(BillService billService) {
		super();
		this.billService = billService;
	}

@GetMapping
public List<Bill> getAllBill() {
	return billService.getAllBill();
}
@PostMapping
public Bill createBillList(@RequestBody Bill bill) {
	return billService.createListBill(bill);
}
@GetMapping("/{id}")
public Bill getBillById(@PathVariable Long id) {
	return billService.getBillById(id);
}
@PutMapping("/{id}")
public Bill updateBill(@PathVariable Long id,@RequestBody Bill bill) {
	 return billService.updateBill(id, bill);
}
@DeleteMapping("/{id}")
public String deleteBill(@PathVariable Long id) {
	return  billService.deleteBill(id);
}
}
