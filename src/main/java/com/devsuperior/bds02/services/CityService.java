package com.devsuperior.bds02.services;

import com.devsuperior.bds02.dto.CityDTO;
import com.devsuperior.bds02.entities.City;
import com.devsuperior.bds02.exceptions.DataBaseException;
import com.devsuperior.bds02.exceptions.ResourceNotFoundException;
import com.devsuperior.bds02.repositories.CityRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityService {

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public List<CityDTO> findAll() {
        List<City> cities = cityRepository.findAll(Sort.by("name"));
        return cities.stream().map(city -> new CityDTO(city)).toList();
    }

    public CityDTO insert(CityDTO dto) {
        City city = new City(null, dto.getName());
        city = cityRepository.save(city);
        return new CityDTO(city);
    }

    public void delete(Long id) {
        City city = searchCity(id);
        try {
            cityRepository.delete(city);
        }
        catch (DataIntegrityViolationException e) {
            throw new DataBaseException("Your cannot delete an city who has events");
        }
    }

    private City searchCity(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("City not found, id: " + id));
    }
}
