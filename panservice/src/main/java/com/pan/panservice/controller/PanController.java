package com.pan.panservice.controller;

import com.pan.panservice.service.PanVerification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class PanController {

	@Autowired
	private PanVerification panVerification;
	
	@RequestMapping("/verifyPan")  // ✅ Must match the client request
    public String verify(@RequestParam String pan) {
        // handle verification
        return panVerification.verifyPan(pan);
    }
}


