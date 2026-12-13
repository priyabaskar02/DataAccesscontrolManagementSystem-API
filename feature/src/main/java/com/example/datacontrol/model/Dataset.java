package com.example.datacontrol.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Document(collection = "datasets")
public class Dataset {
    @Id private String id;
    private String name;
    private String description;
    private String source;
    private String createdBy;
    private Instant createdAt;
    private Instant updatedAt;
    public Dataset() {}
    public Dataset(String name,String description,String source,String createdBy){this.name=name;this.description=description;this.source=source;this.createdBy=createdBy;this.createdAt=Instant.now();this.updatedAt=this.createdAt;}
    public String getId(){return id;} public void setId(String id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public String getSource(){return source;} public void setSource(String source){this.source=source;}
    public String getCreatedBy(){return createdBy;} public void setCreatedBy(String createdBy){this.createdBy=createdBy;}
    public Instant getCreatedAt(){return createdAt;} public void setCreatedAt(Instant createdAt){this.createdAt=createdAt;}
    public Instant getUpdatedAt(){return updatedAt;} public void setUpdatedAt(Instant updatedAt){this.updatedAt=updatedAt;}
}
