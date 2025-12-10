package com.gorillacars.carshowroom.controller;

import com.gorillacars.carshowroom.model.Car;
import com.gorillacars.carshowroom.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


import javax.validation.Valid;
import java.util.List;

@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})

@RestController
@RequestMapping("/api/cars")  // API endpoint для работы с автомобилями
public class CarController {

    @Autowired
    private CarService carService;

    // Получение всех машин
    @GetMapping
    public List<Car> getAllCars() {
        return carService.getAllCars();
    }

    // Получение машины по ID
    @GetMapping("/{id}")
    public Car getCarById(@PathVariable Long id) {
        return carService.getCarById(id);
    }

    // Добавление нового автомобиля
    @PostMapping
    public ResponseEntity<String> addCar(@Valid @RequestBody Car car, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            // Если есть ошибки валидации, возвращаем 400 с сообщениями об ошибках
            String errorMessages = bindingResult.getAllErrors().stream()
                    .map(error -> error.getDefaultMessage())
                    .reduce((error1, error2) -> error1 + ", " + error2)
                    .orElse("Validation error");
            return new ResponseEntity<>(errorMessages, HttpStatus.BAD_REQUEST);
        }
        carService.addCar(car);
        return new ResponseEntity<>("Car added successfully", HttpStatus.CREATED);
    }

    // Обновление информации о автомобиле
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCar(@PathVariable Long id, @Valid @RequestBody Car car, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            // Если есть ошибки валидации, возвращаем 400 с сообщениями об ошибках
            String errorMessages = bindingResult.getAllErrors().stream()
                    .map(error -> error.getDefaultMessage())
                    .reduce((error1, error2) -> error1 + ", " + error2)
                    .orElse("Validation error");
            return new ResponseEntity<>(errorMessages, HttpStatus.BAD_REQUEST);
        }

        Car updatedCar = carService.updateCar(id, car);
        if (updatedCar != null) {
            return new ResponseEntity<>("Car updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Car not found", HttpStatus.NOT_FOUND);
        }
    }

    // Удаление автомобиля по ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCar(@PathVariable Long id) {
        try {
            carService.deleteCar(id);
            return new ResponseEntity<>("Car deleted successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Car not found", HttpStatus.NOT_FOUND);
        }
    }

    // Поиск автомобилей по параметрам
    @GetMapping("/search")
    public List<Car> searchCars(@RequestParam(required = false) String brand,
                                @RequestParam(required = false) Integer year,
                                @RequestParam(required = false) String country) {
        return carService.searchCars(brand, year, country);
    }
}
