package com.hub.pojo;

public class TrainerProfile {
	  private Long id; 
	  private String bio;
	  private Integer experienceYears;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getBio() {
		return bio;
	}
	public void setBio(String bio) {
		this.bio = bio;
	}
	public Integer getExperienceYears() {
		return experienceYears;
	}
	public void setExperienceYears(Integer experienceYears) {
		this.experienceYears = experienceYears;
	}
	public TrainerProfile(Long id, String bio, Integer experienceYears) {
		super();
		this.id = id;
		this.bio = bio;
		this.experienceYears = experienceYears;
	}
	@Override
	public String toString() {
		return "TrainerProfile [id=" + id + ", bio=" + bio + ", experienceYears=" + experienceYears + "]";
	}
	
	
}
