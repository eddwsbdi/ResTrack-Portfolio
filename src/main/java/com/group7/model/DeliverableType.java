
package com.group7.model;

import jakarta.persistence.*;

@Entity
@Table(name = "deliverable_types")
public class DeliverableType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "deliverable_type_id")
    private Integer deliverableTypeId;

    @Column(name = "type_name", nullable = false)
    private String typeName;

    @Column(name = "description")
    private String description;

    public DeliverableType() {
    }

    public Integer getDeliverableTypeId() {
        return deliverableTypeId;
    }

    public void setDeliverableTypeId(Integer deliverableTypeId) {
        this.deliverableTypeId = deliverableTypeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
