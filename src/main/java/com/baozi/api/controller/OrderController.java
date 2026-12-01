package com.baozi.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozi.api.model.Order;
import com.baozi.api.repository.CustomerRepository;
import com.baozi.api.repository.OrderRepository;
import com.baozi.api.repository.ProductRepository;

@RestController
@RequestMapping({ "/pedidos" })
public class OrderController {
	private OrderRepository orderRepository;
	private CustomerRepository customerRepository;
	private ProductRepository productRepository;

	OrderController(OrderRepository orderRepository, CustomerRepository customerRepository,
			ProductRepository productRepository) {
		this.orderRepository = orderRepository;
		this.customerRepository = customerRepository;
		this.productRepository = productRepository;
	}

	@GetMapping
	public List<?> findAll() {
		return orderRepository.findAll();
	}

	@GetMapping(path = { "/{id}" })
	public ResponseEntity<?> findById(@PathVariable long id) {
		return orderRepository.findById(id).map(record -> ResponseEntity.ok().body(record))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<?> create(@RequestBody Order order) {
		if (order.getClienteId() == null || !customerRepository.existsById(order.getClienteId())) {
			return ResponseEntity.badRequest().body("Cliente nao encontrado");
		}
		if (order.getProdutoId() == null || !productRepository.existsById(order.getProdutoId())) {
			return ResponseEntity.badRequest().body("Produto nao encontrado");
		}
		Order created = orderRepository.save(order);
		return ResponseEntity.ok().body(created);
	}

	@DeleteMapping(path = { "/{id}" })
	public ResponseEntity<?> delete(@PathVariable long id) {
		return orderRepository.findById(id).map(record -> {
			orderRepository.deleteById(id);
			return ResponseEntity.ok().build();
		}).orElse(ResponseEntity.notFound().build());
	}
}
