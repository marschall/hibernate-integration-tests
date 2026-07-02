package com.github.marschall.hibernate.integration.tests;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class SampleEntity implements Serializable {
  
  @Id
  @GeneratedValue
  private Integer id;

}
