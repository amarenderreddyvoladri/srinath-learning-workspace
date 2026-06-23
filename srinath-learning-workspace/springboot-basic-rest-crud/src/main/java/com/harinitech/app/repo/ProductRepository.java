package com.harinitech.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.harinitech.app.entity.Product;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
	
//	we doesnot write any single methods herea...
	
//	but still sprikng app provide all basic crud operations to us... because of jpa repository...
	
//	100 imports problems ?
	
//	ctrl+shift+o
	
//	we have to write the customized methods here if we want 
//	to do some specific operations... like find by name or find by price etc...

}
