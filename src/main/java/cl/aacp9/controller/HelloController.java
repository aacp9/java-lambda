package cl.aacp9.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.aacp9.dto.MessageDto;

@RestController
public class HelloController {

	@GetMapping("/hi")
	public ResponseEntity<MessageDto> hi(){
		return ResponseEntity.ok(new MessageDto("hi"));
	}
	
	@GetMapping("/hello")
	public ResponseEntity<MessageDto> hello(){
		return ResponseEntity.ok(new MessageDto("hello"));
	}
}
