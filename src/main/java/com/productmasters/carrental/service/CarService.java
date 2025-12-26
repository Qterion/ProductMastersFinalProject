package com.productmasters.carrental.service;

import com.productmasters.carrental.dto.CarDto;
import com.productmasters.carrental.dto.CreateCarRequest;
import com.productmasters.carrental.dto.UpdateCarRequest;
import com.productmasters.carrental.model.Car;
import com.productmasters.carrental.model.User;
import com.productmasters.carrental.repository.CarRepository;
import com.productmasters.carrental.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    @CacheEvict(value = "cars", allEntries = true)
    public CarDto createCar(String ownerEmail, CreateCarRequest request) {
        User owner = userRepository.findByEmail(ownerEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Car car = new Car();
        car.setBrand(request.getBrand());
        car.setModel(request.getModel());
        car.setYear(request.getYear());
        car.setColor(request.getColor());
        car.setLicensePlate(request.getLicensePlate());
        car.setDailyPrice(request.getDailyPrice());
        car.setDescription(request.getDescription());
        car.setAvailable(true);
        car.setOwner(owner);

        car = carRepository.save(car);
        return convertToDto(car);
    }

    @Cacheable(value = "cars")
    public List<CarDto> getAllCars() {
        return carRepository.findByAvailableTrue().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    public CarDto getCarById(Long id) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));
        return convertToDto(car);
    }

    @Transactional
    @CacheEvict(value = "cars", allEntries = true)
    public CarDto updateCar(Long id, String ownerEmail, UpdateCarRequest request) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (!car.getOwner().getEmail().equals(ownerEmail)) {
            throw new RuntimeException("You don't have permission to update this car");
        }

        if (request.getBrand() != null) {
            car.setBrand(request.getBrand());
        }
        if (request.getModel() != null) {
            car.setModel(request.getModel());
        }
        if (request.getYear() != null) {
            car.setYear(request.getYear());
        }
        if (request.getColor() != null) {
            car.setColor(request.getColor());
        }
        if (request.getLicensePlate() != null) {
            car.setLicensePlate(request.getLicensePlate());
        }
        if (request.getDailyPrice() != null) {
            car.setDailyPrice(request.getDailyPrice());
        }
        if (request.getAvailable() != null) {
            car.setAvailable(request.getAvailable());
        }
        if (request.getDescription() != null) {
            car.setDescription(request.getDescription());
        }

        car = carRepository.save(car);
        return convertToDto(car);
    }

    @Transactional
    @CacheEvict(value = "cars", allEntries = true)
    public void deleteCar(Long id, String ownerEmail) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found"));

        if (!car.getOwner().getEmail().equals(ownerEmail)) {
            throw new RuntimeException("You don't have permission to delete this car");
        }

        carRepository.delete(car);
    }

    private CarDto convertToDto(Car car) {
        return new CarDto(
                car.getId(),
                car.getBrand(),
                car.getModel(),
                car.getYear(),
                car.getColor(),
                car.getLicensePlate(),
                car.getDailyPrice(),
                car.getAvailable(),
                car.getDescription(),
                car.getOwner().getId(),
                car.getOwner().getFirstName() + " " + car.getOwner().getLastName(),
                car.getCreatedAt()
        );
    }
}

