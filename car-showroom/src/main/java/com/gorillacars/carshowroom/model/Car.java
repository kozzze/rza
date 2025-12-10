package com.gorillacars.carshowroom.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Entity
@Table(name = "cars")  // Указываем имя таблицы
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Brand cannot be null")  // Бренд не может быть null
    @Size(min = 2, max = 255, message = "Brand must be between 2 and 255 characters")  // Размер строки
    private String brand;

    @NotNull(message = "Country cannot be null")
    @Size(min = 2, max = 255, message = "Country must be between 2 and 255 characters")
    private String country;

    @NotNull(message = "Engine volume cannot be null")
    @Min(value = 0, message = "Engine volume must be positive")  // Минимальное значение для объема двигателя
    private Double engineVolume;

    @NotNull(message = "Price cannot be null")
    @Min(value = 0, message = "Price must be positive")  // Минимальная цена
    private Double price;

    @NotNull(message = "Year cannot be null")
    @Min(value = 1900, message = "Year must be greater than or equal to 1900")  // Минимальный год
    private Integer year;

    private String status;

    // Геттеры и сеттеры
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Double getEngineVolume() {
        return engineVolume;
    }

    public void setEngineVolume(Double engineVolume) {
        this.engineVolume = engineVolume;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
