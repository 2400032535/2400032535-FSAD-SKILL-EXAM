
package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryService {

 @Autowired
 private DeliveryRepository repository;

 public Delivery addDelivery(Delivery delivery){
  return repository.save(delivery);
 }

 public void deleteDelivery(Long id){
  repository.deleteById(id);
 }
}
