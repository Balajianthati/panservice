package com.pan.panservice.repository;


import com.pan.panservice.DTO.PersonDTO;
import com.pan.panservice.model.PanDetails;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;


public interface PanRepository extends CrudRepository<PanDetails, String>{

	@Query("select new com.pan.panservice.DTO.PersonDTO(s.panId, s.Name, s.cibilScore) from PanDetails s where panId = ?1")
	public PersonDTO read(String panId);

}
