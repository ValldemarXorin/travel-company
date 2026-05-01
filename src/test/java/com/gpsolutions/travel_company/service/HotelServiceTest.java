package com.gpsolutions.travel_company.service;

import com.gpsolutions.travel_company.dto.request.AddressRequest;
import com.gpsolutions.travel_company.dto.request.ArrivalTimeRequest;
import com.gpsolutions.travel_company.dto.request.ContactsRequest;
import com.gpsolutions.travel_company.dto.request.CreateHotelRequest;
import com.gpsolutions.travel_company.dto.request.HotelSearchRequest;
import com.gpsolutions.travel_company.dto.response.HotelFullResponse;
import com.gpsolutions.travel_company.dto.response.HotelShortResponse;
import com.gpsolutions.travel_company.entity.*;
import com.gpsolutions.travel_company.exception.*;
import com.gpsolutions.travel_company.repository.AmenityRepository;
import com.gpsolutions.travel_company.repository.HotelRepository;
import com.gpsolutions.travel_company.repository.projection.HistogramRow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private AmenityRepository amenityRepository;

    @InjectMocks
    private HotelService hotelService;

    private Hotel hotel;

    @BeforeEach
    void setUp() {
        hotel = Hotel.builder()
                .id(1L)
                .name("Hilton")
                .brand("Hilton")
                .description("Nice hotel")
                .address(new Address(9, "Street", "Minsk", "Belarus", "220000"))
                .contacts(new Contacts("+375 17 309-80-00", "mail@test.com"))
                .arrivalTime(new ArrivalTime(LocalTime.of(14, 0), LocalTime.of(12, 0)))
                .amenities(new HashSet<>())
                .build();
    }

    @Test
    void getHotel_shouldReturnHotel() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));

        HotelFullResponse response = hotelService.getHotel(1L);

        assertNotNull(response);
        verify(hotelRepository).findById(1L);
    }

    @Test
    void getHotel_shouldThrowWhenNotFound() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(HotelNotFoundException.class,
                () -> hotelService.getHotel(1L));
    }

    @Test
    void createHotel_shouldThrowDuplicateIfExists() {
        CreateHotelRequest request = mock(CreateHotelRequest.class);
        when(request.getName()).thenReturn("Hilton");
        when(request.getAddress()).thenReturn(
                new com.gpsolutions.travel_company.dto.request.AddressRequest(
                        9, "Street", "Minsk", "Belarus", "220000"));

        when(hotelRepository.existsByNameAndAddressCityAndAddressStreetAndAddressHouseNumber(
                any(), any(), any(), any())).thenReturn(true);

        assertThrows(DuplicateHotelException.class,
                () -> hotelService.createHotel(request));
    }

    @Test
    void createHotel_shouldThrowDuplicateOnDataIntegrityViolation() {
    
        CreateHotelRequest request = new CreateHotelRequest(
                "Hilton",
                "desc",
                "Brand",
                new AddressRequest(9, "Street", "Minsk", "Belarus", "220000"),
                new ContactsRequest("+375 17 309-80-00", "mail@test.com"),
                new ArrivalTimeRequest(LocalTime.of(14,0), LocalTime.of(12,0))
        );
    
        when(hotelRepository.existsByNameAndAddressCityAndAddressStreetAndAddressHouseNumber(
                any(), any(), any(), any()))
                .thenReturn(false);
    
        when(hotelRepository.save(any()))
                .thenThrow(DataIntegrityViolationException.class);
    
        assertThrows(DuplicateHotelException.class,
                () -> hotelService.createHotel(request));
    }

    @Test
    void addListAmenities_shouldAddNewAmenities() {

        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));
        when(amenityRepository.findByNameIn(any())).thenReturn(Collections.emptyList());

        Set<String> amenities = Set.of("WiFi");

        HotelFullResponse response =
                hotelService.addListAmenitiesToHotel(1L, amenities);

        assertNotNull(response);
        verify(amenityRepository).saveAll(any());
    }

    @Test
    void addListAmenities_shouldThrowWhenEmpty() {
        when(hotelRepository.findById(1L)).thenReturn(Optional.of(hotel));

        assertThrows(EmptyAmenityListException.class,
                () -> hotelService.addListAmenitiesToHotel(1L, Set.of()));
    }

    @Test
    void getHistogram_shouldReturnMap() {

        HistogramRow row = mock(HistogramRow.class);
        when(row.getValue()).thenReturn("Hilton");
        when(row.getCount()).thenReturn(5L);

        when(hotelRepository.getBrandHistogram()).thenReturn(List.of(row));

        Map<String, Long> result =
                hotelService.getHistogramByField("brand");

        assertEquals(5L, result.get("Hilton"));
    }

    @Test
    void getHistogram_shouldThrowWhenInvalidField() {
        assertThrows(InvalidHistogramFieldException.class,
                () -> hotelService.getHistogramByField("invalid"));
    }

    @Test
    void search_shouldReturnHotels() {

        when(hotelRepository.findAll(any(Specification.class)))
                .thenReturn(List.of(hotel));

        HotelSearchRequest request =
                new HotelSearchRequest(null, null, null, null, null);

        List<HotelShortResponse> result =
                hotelService.getHotelsByCriteria(request);

        assertEquals(1, result.size());
    }
}