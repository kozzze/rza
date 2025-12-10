package com.gorillacars.carshowroom.repository;

import com.gorillacars.carshowroom.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByBrand(String brand);
    List<Car> findByYear(int year);
    List<Car> findByCountry(String country);
    List<Car> findByBrandAndYear(String brand, int year);
    List<Car> findByBrandAndCountry(String brand, String country);
    List<Car> findByYearAndCountry(int year, String country);
    List<Car> findByBrandAndYearAndCountry(String brand, int year, String country);
}
