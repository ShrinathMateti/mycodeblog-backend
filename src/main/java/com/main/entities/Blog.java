package com.main.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;

@Entity
@Table
public class Blog {
  
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column
	private int pid;
	
	@Column
	private String title;
	
	@Lob
	@Column
	private String description;
	
	@Column
	private String url;
	
	@Column
	private String postby;
	
	
	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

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

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getPostby() {
		return postby;
	}

	public void setPostby(String postby) {
		this.postby = postby;
	}

}
