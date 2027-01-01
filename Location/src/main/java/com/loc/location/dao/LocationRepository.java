package com.loc.location.dao;

import com.loc.location.entites.Location;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


public interface LocationRepository  extends JpaRepository<Location ,Long> {
}
