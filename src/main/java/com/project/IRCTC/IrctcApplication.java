package com.project.IRCTC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Predicate;

@SpringBootApplication
public class IrctcApplication  {

	public static void main(String[] args) {
		SpringApplication.run(IrctcApplication.class, args);

		ExecutorService service = Executors.newFixedThreadPool(5);
		service.submit(() -> System.out.println(Thread.currentThread().getName()));
		service.shutdown();

	}


}
