package com.pan.panservice.DTO;

public class PersonDTO {

	 	private String panId;
	    private String name;
	    private Integer cibilScore;

	    public PersonDTO(String panId, String name, Integer cibilScore) {
	        this.panId = panId;
	        this.name = name;
	        this.cibilScore = cibilScore;
	    }

		public String getPanId() {
			return panId;
		}

		public void setPanId(String panId) {
			this.panId = panId;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public Integer getCibilScore() {
			return cibilScore;
		}

		public void setCibilScore(Integer cibilScore) {
			this.cibilScore = cibilScore;
		}
	    	   
}
