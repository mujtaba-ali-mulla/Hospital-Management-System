package com.mulla.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mulla.app.entity.Bill;
import com.mulla.app.repository.BillRepo;
@Service
public class BillService {
	private final BillRepo billRepo;
	
public BillService(BillRepo billRepo) {
		super();
		this.billRepo = billRepo;
	}

public List<Bill> getAllBill() {
	
	List<Bill> bill  = billRepo.findAll();
	if(bill.isEmpty()) {
		throw new RuntimeException("Bill List is not found");
	}
	return bill;
}
public Bill createListBill(Bill bill) {
	return billRepo.save(bill);
}
public Bill getBillById(Long id) {
	return billRepo.findById(id).orElseThrow(()->new RuntimeException("Bill with this id is not found"));
}
public Bill updateBill(Long id,Bill bill) {
	Bill existingBill = billRepo.findById(id).orElseThrow(()-> new RuntimeException("Bill with this id is not found"));
	existingBill.setPatientId(bill.getPatientId());
	existingBill.setAmount(bill.getAmount());
	return billRepo.save(existingBill);

}
public String deleteBill(Long id) {
	if(billRepo.existsById(id)) {
		billRepo.deleteById(id);
		return "bill is deleted Successfully";
	}
	return "bill is not present with that";
}
}
