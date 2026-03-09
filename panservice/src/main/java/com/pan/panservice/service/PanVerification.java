package com.pan.panservice.service;


import com.pan.panservice.DTO.PersonDTO;
import com.pan.panservice.repository.PanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PanVerification {

	@Autowired
	private PanRepository panRepository;
	
	public String verifyPan(String panNo) {
	    PersonDTO p = panRepository.read(panNo);
	    if (p == null) return "Invalid Pan";
	    if (p.getPanId().equals(panNo))
	        return p.getName()+"<--->"+p.getPanId()+"<---->"+p.getCibilScore();
	    return "Invalid Pan";
	}
}
