package edu.jsp.Product_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.jsp.Product_app.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	//save(T t)      	//save(Product t)
	//findById(ID id)	//findById(Long id)
	//findAll()
	//delete(T t)		//delete(Product t)
	//deleteById(ID id) //deleteById(Long id)
	
	
}
