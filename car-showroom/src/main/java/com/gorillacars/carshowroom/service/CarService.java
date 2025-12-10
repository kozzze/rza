package com.gorillacars.carshowroom.service;

import com.gorillacars.carshowroom.model.Car;
import com.gorillacars.carshowroom.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Car getCarById(Long id) {
        Optional<Car> car = carRepository.findById(id);
        return car.orElse(null);  // Возвращаем null, если не найдено
    }

    public void addCar(Car car) {
        carRepository.save(car);  // Сохраняем новый автомобиль в базе данных
    }

    // Обновление автомобиля
    public Car updateCar(Long id, Car car) {
        Optional<Car> existingCar = carRepository.findById(id);  // Проверяем, существует ли автомобиль с таким ID
        if (existingCar.isPresent()) {
            Car updatedCar = existingCar.get();
            updatedCar.setBrand(car.getBrand());
            updatedCar.setCountry(car.getCountry());
            updatedCar.setEngineVolume(car.getEngineVolume());
            updatedCar.setPrice(car.getPrice());
            updatedCar.setYear(car.getYear());
            updatedCar.setStatus(car.getStatus());  // Обновляем статус
            return carRepository.save(updatedCar);  // Сохраняем обновленные данные
        }
        return null;  // Возвращаем null, если автомобиль не найден
    }

    // Удаление автомобиля
    public void deleteCar(Long id) {
        if (carRepository.existsById(id)) {  // Проверяем, существует ли автомобиль с таким ID
            carRepository.deleteById(id);  // Удаляем автомобиль
        } else {
            throw new RuntimeException("Car not found with id: " + id);  // Бросаем исключение, если автомобиль не найден
        }
    }

    // Поиск автомобилей по параметрам
    public List<Car> searchCars(String brand, Integer year, String country) {
        if (brand != null && year != null && country != null) {
            return carRepository.findByBrandAndYearAndCountry(brand, year, country);
        } else if (brand != null && year != null) {
            return carRepository.findByBrandAndYear(brand, year);
        } else if (brand != null && country != null) {
            return carRepository.findByBrandAndCountry(brand, country);
        } else if (year != null && country != null) {
            return carRepository.findByYearAndCountry(year, country);
        } else if (brand != null) {
            return carRepository.findByBrand(brand);
        } else if (year != null) {
            return carRepository.findByYear(year);
        } else if (country != null) {
            return carRepository.findByCountry(country);
        }
        return carRepository.findAll();  // Если нет параметров, возвращаем все
    }

    // Обновление статуса автомобиля
    public void updateCarStatus(Long id, String status) {
        Optional<Car> existingCar = carRepository.findById(id);
        if (existingCar.isPresent()) {
            Car car = existingCar.get();
            // Проверяем, что статус является допустимым
            if ("available".equals(status) || "reserved".equals(status) || "sold".equals(status)) {
                car.setStatus(status);
                carRepository.save(car);
            } else {
                throw new IllegalArgumentException("Invalid status: " + status);
            }
        } else {
            throw new RuntimeException("Car not found with id: " + id);
        }
    }

    // Получение автомобилей по статусу
    public List<Car> getCarsByStatus(String status) {
        // Проверяем, что статус является допустимым
        if ("available".equals(status) || "reserved".equals(status) || "sold".equals(status)) {
            return carRepository.findByStatus(status);
        } else {
            throw new IllegalArgumentException("Invalid status: " + status);
        }
    }
}
