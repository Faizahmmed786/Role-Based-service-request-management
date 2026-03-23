package com.company.authsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ServiceRequestDTO {
	
	@NotBlank(message = "Title is required")
    @Size(min = 5, max = 100)
    private String title;
	
	 @NotBlank(message = "Description is required")
	 @Size(min = 10, max = 500)
    private String description;
	 
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}

    
}