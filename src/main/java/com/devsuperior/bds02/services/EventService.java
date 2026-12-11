package com.devsuperior.bds02.services;

import com.devsuperior.bds02.dto.EventDTO;
import com.devsuperior.bds02.entities.City;
import com.devsuperior.bds02.entities.Event;
import com.devsuperior.bds02.exceptions.ResourceNotFoundException;
import com.devsuperior.bds02.repositories.CityRepository;
import com.devsuperior.bds02.repositories.EventRepository;
import org.springframework.stereotype.Service;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final CityRepository cityRepository;

    public EventService(EventRepository eventRepository, CityRepository cityRepository) {
        this.eventRepository = eventRepository;
        this.cityRepository = cityRepository;
    }

    public EventDTO update(Long id, EventDTO dto) {
        Event event = searchEvent(id);
        copyDtoToEntity(event, dto);
        event = eventRepository.save(event);
        return new EventDTO(event);
    }

    private void copyDtoToEntity(Event event, EventDTO dto) {
        event.setName(dto.getName());
        event.setDate(dto.getDate());
        event.setUrl(dto.getUrl());
        event.setCity(searchCity(dto.getCityId()));
    }

    private Event searchEvent(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() ->new ResourceNotFoundException("Event not found, id: " + id));
    }

    private City searchCity(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("City not found, id: " + id));
    }
}
