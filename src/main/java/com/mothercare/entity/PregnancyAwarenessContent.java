package com.mothercare.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name ="pregnancy_awareness_content")
public class PregnancyAwarenessContent {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="content_id")
	private long contentId;
	
	  @Column(name = "content_key", nullable = false,
	            unique = true, length = 100)
	private String contentKey;
	
	  @Column(name = "category_code", nullable = false,
	            length = 50)
	private String categoryCode;
	  
	  @Column(name = "image_path", length = 255)
	private String imagePath;
	
	  @Column(name = "display_order", nullable = false)
	private Integer displayOrder;
	
	  @Column(name ="status",nullable = false,length = 20)
	private String status = "DRAFT";
	
	  @Column(name = "created_at", nullable = false,
	            updatable = false)
	 private LocalDateTime createdAt;
	 
	  @Column(name = "updated_at", nullable = false)
	 private LocalDateTime updatedAt;

	  @PrePersist
	  protected void onCreate()
	  {
		  LocalDateTime now = LocalDateTime.now();
		  createdAt =now;
		  updatedAt =now;
	  }
	  @PreUpdate
	  protected void onUpdate() {
		updatedAt=LocalDateTime.now();
	}
	  public long getContentId() {
		  return contentId;
	  }
	  public void setContentId(long contentId) {
		  this.contentId = contentId;
	  }
	  public String getContentKey() {
		  return contentKey;
	  }
	  public void setContentKey(String contentKey) {
		  this.contentKey = contentKey;
	  }
	  public String getCategoryCode() {
		  return categoryCode;
	  }
	  public void setCategoryCode(String categoryCode) {
		  this.categoryCode = categoryCode;
	  }
	  public String getImagePath() {
		  return imagePath;
	  }
	  public void setImagePath(String imagePath) {
		  this.imagePath = imagePath;
	  }
	  public Integer getDisplayOrder() {
		  return displayOrder;
	  }
	  public void setDisplayOrder(Integer displayOrder) {
		  this.displayOrder = displayOrder;
	  }
	  public String getStatus() {
		  return status;
	  }
	  public void setStatus(String status) {
		  this.status = status;
	  }
	  public LocalDateTime getCreatedAt() {
		  return createdAt;
	  }
	  public void setCreatedAt(LocalDateTime createdAt) {
		  this.createdAt = createdAt;
	  }
	  public LocalDateTime getUpdatedAt() {
		  return updatedAt;
	  }
	  public void setUpdatedAt(LocalDateTime updatedAt) {
		  this.updatedAt = updatedAt;
	  }
	
	  
	

}
