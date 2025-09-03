package com.sonuit.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
@Controller
public class MessageController {
	@GetMapping("/welcome")
	@ResponseBody
	public String getWelcomeMsg() {
		return "Hi Welcome sonu";
	}

}
//through response body send the request directly without any view file
