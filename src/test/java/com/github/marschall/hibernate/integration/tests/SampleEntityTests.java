package com.github.marschall.hibernate.integration.tests;

import org.hibernate.cfg.AvailableSettings;
import org.hibernate.testing.orm.junit.EntityManagerFactoryScope;
import org.hibernate.testing.orm.junit.Jpa;
import org.hibernate.testing.orm.junit.Setting;
import org.junit.jupiter.api.Test;

@Jpa(
    annotatedClasses = SampleEntity.class,
    integrationSettings = {
        @Setting(name = AvailableSettings.SHOW_SQL, value = "true"),
        @Setting(name = AvailableSettings.FORMAT_SQL, value = "true")})
class SampleEntityTests {

  @Test
  void persist(EntityManagerFactoryScope scope) {
    scope.inTransaction(entityManager -> entityManager.persist(new SampleEntity()));
  }

}
