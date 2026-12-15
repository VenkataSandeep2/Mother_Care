package com.mothercare.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "baby_care_content" )
public class BabyCareContent 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "content_id")
	private Long contentId;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "category_id", nullable = false)
	private BabyCareCategory category;
	
    @Column(name = "title", nullable = false, length = 200)
	private String title;
	
    @Column(name = "slug", nullable = false, unique = true, length = 220)
	private String slug;
	
    @Column(name = "short_description", columnDefinition = "TEXT")
	private String shortDescription;
	
    @Column(name = "thumbnail_url", length = 500)
	private String thumbnailUrl;
	
    @Column(name = "detailed_content", columnDefinition = "LONGTEXT")
	private String detailedContent;
	
    @Column(name = "featured", nullable = false)
	private Boolean featured;
	
    @Column(name = "status", nullable = false, length = 20)
	private String status="DRAFT";
	
    @Column(name = "published_at")
	private LocalDateTime publishedAt;
	
    @Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;
	
    @Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@PrePersist
	 protected void onCreate() 
	 {
		 createdAt = LocalDateTime.now();
		 updatedAt = LocalDateTime.now();
	    }

	    @PreUpdate
	    protected void onUpdate() 
	    {
	    	updatedAt = LocalDateTime.now();
	    }
	
	public Long getContentId() {
		return contentId;
	}

	public void setContentId(Long contentId) {
		this.contentId = contentId;
	}

	public BabyCareCategory getCategory() {
		return category;
	}

	public void setCategory(BabyCareCategory category) {
		this.category = category;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSlug() {
		return slug;
	}

	public void setSlug(String slug) {
		this.slug = slug;
	}

	public String getShortDescription() {
		return shortDescription;
	}

	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}

	public String getThumbnailUrl() {
		return thumbnailUrl;
	}

	public void setThumbnailUrl(String thumbnailUrl) {
		this.thumbnailUrl = thumbnailUrl;
	}

	public String getDetailedContent() {
		return detailedContent;
	}

	public void setDetailedContent(String detailedContent) {
		this.detailedContent = detailedContent;
	}

	public Boolean getFeatured() {
		return featured;
	}

	public void setFeatured(Boolean featured) {
		this.featured = featured;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getPublishedAt() {
		return publishedAt;
	}

	public void setPublishedAt(LocalDateTime publishedAt) {
		this.publishedAt = publishedAt;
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
