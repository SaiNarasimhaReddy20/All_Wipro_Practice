package com.example.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "apps")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class App {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank
    @Column(nullable = false, length = 100)
    private String name;
    
    @NotBlank
    @Column(nullable = false, length = 500)
    private String description;
    
    @Column(name = "release_date")
    private LocalDate releaseDate;
    
    @NotBlank
    @Column(nullable = false, length = 20)
    private String version;
    
    @Column
    private Double rating;
    
    @Column
    private Boolean visible = true;
    
    @Column(name = "download_count")
    private Long downloadCount = 0L;
    
    @Column(name = "owner_id", nullable = false)
    private Long ownerId;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "app", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Review> reviews = new ArrayList<>();
    
    @ElementCollection
    @CollectionTable(name = "app_categories", joinColumns = @JoinColumn(name = "app_id"))
    @Column(name = "category")
    private List<String> categories = new ArrayList<>();
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (rating == null) rating = 0.0;
        if (downloadCount == null) downloadCount = 0L;
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public void addCategory(String category) {
        this.categories.add(category);
    }
    
    public void removeCategory(String category) {
        this.categories.remove(category);
    }
}