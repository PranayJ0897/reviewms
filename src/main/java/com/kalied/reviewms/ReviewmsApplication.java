package com.kalied.reviewms;

import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class ReviewmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReviewmsApplication.class, args);
		TimeZone tz = TimeZone.getDefault();
		System.out.println("JVM Timezone ID: " + tz.getID());
	}



}
