package com.gpsolutions.travel_company.service;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.gpsolutions.travel_company.dto.request.CreateHotelRequest;
import com.gpsolutions.travel_company.dto.request.HotelSearchRequest;
import com.gpsolutions.travel_company.dto.response.HotelFullResponse;
import com.gpsolutions.travel_company.dto.response.HotelShortResponse;
import com.gpsolutions.travel_company.entity.Amenity;
import com.gpsolutions.travel_company.entity.Hotel;
import com.gpsolutions.travel_company.exception.DuplicateHotelException;
import com.gpsolutions.travel_company.exception.EmptyAmenityListException;
import com.gpsolutions.travel_company.exception.HotelNotFoundException;
import com.gpsolutions.travel_company.exception.InvalidHistogramFieldException;
import com.gpsolutions.travel_company.mapper.HotelMapper;
import com.gpsolutions.travel_company.repository.AmenityRepository;
import com.gpsolutions.travel_company.repository.HotelRepository;
import com.gpsolutions.travel_company.repository.projection.HistogramRow;
import com.gpsolutions.travel_company.repository.specification.HotelSpecification;

import jakarta.transaction.Transactional;

@Service
public class HotelService {
    private final HotelRepository hotelRepository;
    private final AmenityRepository amenityRepository;

    public HotelService(HotelRepository hotelRepository, AmenityRepository amenityRepository) {
        this.hotelRepository = hotelRepository;
        this.amenityRepository = amenityRepository;
    }

    public List<HotelShortResponse> getAllHotels() {
        List<Hotel> hotels = hotelRepository.findAll();
        return hotels.stream().map(HotelMapper::toHotelShortResponse).toList();
    }

    public HotelFullResponse getHotel(Long id) throws HotelNotFoundException {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException(id));
        return HotelMapper.toHotelFullResponse(hotel);
    }

    public List<HotelShortResponse> getHotelsByCriteria(HotelSearchRequest hotelSearchRequest) {
        Specification<Hotel> specification = Specification.where(
                                                HotelSpecification.nameContains(hotelSearchRequest.getName()))
                                                .and(HotelSpecification.brandContains(hotelSearchRequest.getBrand()))
                                                .and(HotelSpecification.cityContains(hotelSearchRequest.getCity()))
                                                .and(HotelSpecification.countryContains(hotelSearchRequest.getCountry()))
                                                .and(HotelSpecification.hasAnyAmenity(hotelSearchRequest.getAmenities()));

        return hotelRepository.findAll(specification).stream()
                .map(HotelMapper::toHotelShortResponse).toList();
    }

    public HotelShortResponse createHotel(CreateHotelRequest createHotelRequest) {
        boolean exists = hotelRepository.existsByNameAndAddressCityAndAddressStreetAndAddressHouseNumber(
                createHotelRequest.getName(),
                createHotelRequest.getAddress().getCity(),
                createHotelRequest.getAddress().getStreet(),
                createHotelRequest.getAddress().getHouseNumber()
        );

        if (exists) {
            throw new DuplicateHotelException(createHotelRequest.getName());
        }
        Hotel hotel = HotelMapper.createHotelRequestToHotel(createHotelRequest);
        try {
            hotel = hotelRepository.save(hotel);
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateHotelException(createHotelRequest.getName());
        }
        return HotelMapper.toHotelShortResponse(hotel);
    }

    @Transactional
    public HotelFullResponse addListAmenitiesToHotel(Long hotelId, Set<String> amenitiesRequest) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new HotelNotFoundException(hotelId));
        if (amenitiesRequest == null || amenitiesRequest.isEmpty()) {
            throw new EmptyAmenityListException();
        }

        Set<String> cleanedNames = amenitiesRequest.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isBlank())
                .collect(Collectors.toSet());
        if (cleanedNames.isEmpty()) {
            throw new EmptyAmenityListException();
        }

        List<Amenity> existingAmenities = amenityRepository.findByNameIn(cleanedNames);
        Set<String> existingNames = existingAmenities.stream()
                .map(Amenity::getName)
                .collect(Collectors.toSet());

        Set<Amenity> newAmenities = cleanedNames.stream()
                .filter(name -> !existingNames.contains(name))
                .map(name -> new Amenity(name))
                .collect(Collectors.toSet());

        if (!newAmenities.isEmpty()) {
            amenityRepository.saveAll(newAmenities);
        }
        Set<Amenity> allAmenities = new HashSet<>(existingAmenities);
        allAmenities.addAll(newAmenities);
        hotel.getAmenities().addAll(allAmenities);

        return HotelMapper.toHotelFullResponse(hotel);
    }

    public Map<String, Long> getHistogramByField(String field) {
        List<HistogramRow> rows = switch (field) {
            case "brand" -> hotelRepository.getBrandHistogram();
            case "city" -> hotelRepository.getCityHistogram();
            case "country" -> hotelRepository.getCountryHistogram();
            case "amenities" -> hotelRepository.getAmenitiesHistogram();
            default -> throw new InvalidHistogramFieldException(field);
        };

        return rows.stream()
            .collect(Collectors.toMap(
                        HistogramRow::getValue,
                        HistogramRow::getCount
            ));
    }
}
