package com.example.Annotation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.example.model.Book;

@SpringBootApplication
public class AnnotationApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(AnnotationApplication.class, args);
		Book book = context.getBean(Book.class);
		book.setTitle("Tell Me Your Dreams");
		System.out.println("The tittle of the book is: " + book.getTitle());
	
	}

}
