package com.pan.panservice;

import com.pan.panservice.model.PanDetails;
import com.pan.panservice.repository.PanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PanserviceApplication implements CommandLineRunner {

	@Autowired
	private PanRepository panRepository;

	public static void main(String[] args) {
		SpringApplication.run(PanserviceApplication.class, args);}

		@Override
		public void run(String... args) throws Exception {
			// TODO Auto-generated method stub
			PanDetails p1 = new PanDetails();
			p1.setPanId("ERIPA7042F");
			p1.setName("AKULA SRINADH REDDY");
			p1.setFname("AKULA VENKATESWARLU");
			p1.setCibilScore(700);
			panRepository.save(p1);

			PanDetails p2 = new PanDetails();
			p2.setPanId("BNZPA1234K");
			p2.setName("KUMAR RAVI TEJA");
			p2.setFname("KUMAR NARASIMHA RAO");
			p2.setCibilScore(750);
			panRepository.save(p2);

			PanDetails p3 = new PanDetails();
			p3.setPanId("DYTPA6789L");
			p3.setName("PRIYA SHARMA");
			p3.setFname("RAJESH SHARMA");
			p3.setCibilScore(720);
			panRepository.save(p3);

			PanDetails p4 = new PanDetails();
			p4.setPanId("MJHPA4567P");
			p4.setName("SNEHA PATIL");
			p4.setFname("MAHESH PATIL");
			p4.setCibilScore(680);
			panRepository.save(p4);

			PanDetails p5 = new PanDetails();
			p5.setPanId("QWOPA3456Z");
			p5.setName("MOHAMMED ARIF");
			p5.setFname("MOHAMMED RAHMAN");
			p5.setCibilScore(705);
			panRepository.save(p5);

	}

}
