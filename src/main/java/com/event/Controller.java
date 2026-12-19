package com.event;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class Controller {

	private volatile long request = 0;

	@GetMapping
	public String getData() {
		ZonedDateTime dateTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
		request++;
		log.info(" EC2 instance request number {} at {} ", request, dateTime);
		return dateTime.toString();
	}
	
	
}
