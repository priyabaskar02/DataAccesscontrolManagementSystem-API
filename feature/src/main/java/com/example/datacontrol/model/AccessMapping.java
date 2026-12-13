package com.example.datacontrol.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.Instant;

@Document(collection="access_mappings")
@CompoundIndex(name="user_dataset_unique", def="{'userId':1,'datasetId':1}", unique=true)
public class AccessMapping {
    @Id private String id;
    private String userId;
    private String datasetId;
    private String assignedBy;
    private Instant assignedAt;
    public AccessMapping() {}
    public AccessMapping(String userId,String datasetId,String assignedBy){this.userId=userId;this.datasetId=datasetId;this.assignedBy=assignedBy;this.assignedAt=Instant.now();}
    public String getId(){return id;} public void setId(String id){this.id=id;}
    public String getUserId(){return userId;} public void setUserId(String userId){this.userId=userId;}
    public String getDatasetId(){return datasetId;} public void setDatasetId(String datasetId){this.datasetId=datasetId;}
    public String getAssignedBy(){return assignedBy;} public void setAssignedBy(String assignedBy){this.assignedBy=assignedBy;}
    public Instant getAssignedAt(){return assignedAt;} public void setAssignedAt(Instant assignedAt){this.assignedAt=assignedAt;}
}
