package com.CSV.File_Management;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherRepository extends JpaRepository<WeatherEntity, Long>, JpaSpecificationExecutor<WeatherEntity> {

    List<WeatherEntity> findByTempmGreaterThan(Double temp);
    
}