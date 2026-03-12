
package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="delivery")
public class Delivery {

 @Id
 private Long deliveryId;

 private String name;
 private String date;
 private String status;

 public Delivery(){}

 public Long getDeliveryId(){ return deliveryId; }
 public void setDeliveryId(Long deliveryId){ this.deliveryId = deliveryId; }

 public String getName(){ return name; }
 public void setName(String name){ this.name = name; }

 public String getDate(){ return date; }
 public void setDate(String date){ this.date = date; }

 public String getStatus(){ return status; }
 public void setStatus(String status){ this.status = status; }
}
