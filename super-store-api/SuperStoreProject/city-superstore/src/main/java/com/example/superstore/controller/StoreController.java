
package com.example.superstore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.superstore.model.Store;
import com.example.superstore.service.StoreService;



import jakarta.validation.Valid;

@RestController
@RequestMapping("/stores")
public class StoreController {

	@Autowired
	private  StoreService storeService;
	

	
	
	@GetMapping("/hello")
     public String sayHello() {
		return "Hello World!";
	}
	
	

    @PostMapping
    public ResponseEntity<?> createStore( @RequestBody Store store) {
    	Store savedStore = storeService.createStore(store);
      return ResponseEntity.ok(savedStore);
}

    
    
    @GetMapping
    public List<Store> getAllStores(){
    	return storeService.getAllStores();
    }
    
   
    @GetMapping("/{code}")
    public Store getStoreByCode(@PathVariable String code){
    	return storeService.getStoreByCode(code);
    }
    
}
