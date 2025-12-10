package com.gorillacars.carshowroom.repository;

import com.gorillacars.carshowroom.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    // Поиск машин по бренду
    List<Car> findByBrand(String brand);

    // Поиск машин по году
    List<Car> findByYear(int year);

    // Поиск машин по стране
    List<Car> findByCountry(String country);

    // Поиск машин по бренду и году
    List<Car> findByBrandAndYear(String brand, int year);

    // Поиск машин по бренду и стране
    List<Car> findByBrandAndCountry(String brand, String country);

    // Поиск машин по году и стране
    List<Car> findByYearAndCountry(int year, String country);

    // Поиск машин по бренду, году и стране
    List<Car> findByBrandAndYearAndCountry(String brand, int year, String country);

    // Добавляем метод для поиска машин по статусу
    List<Car> findByStatus(String status);  // Поиск машин по статусу
}
