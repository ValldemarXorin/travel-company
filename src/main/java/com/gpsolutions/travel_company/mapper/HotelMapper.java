package com.gpsolutions.travel_company.mapper;

import java.util.Set;
import java.util.stream.Collectors;

import com.gpsolutions.travel_company.dto.request.AddressRequest;
import com.gpsolutions.travel_company.dto.request.ArrivalTimeRequest;
import com.gpsolutions.travel_company.dto.request.ContactsRequest;
import com.gpsolutions.travel_company.dto.request.CreateHotelRequest;
import com.gpsolutions.travel_company.dto.response.AddressResponse;
import com.gpsolutions.travel_company.dto.response.ArrivalTimeResponse;
import com.gpsolutions.travel_company.dto.response.ContactsResponse;
import com.gpsolutions.travel_company.dto.response.HotelFullResponse;
import com.gpsolutions.travel_company.dto.response.HotelShortResponse;
import com.gpsolutions.travel_company.entity.Address;
import com.gpsolutions.travel_company.entity.Amenity;
import com.gpsolutions.travel_company.entity.ArrivalTime;
import com.gpsolutions.travel_company.entity.Contacts;
import com.gpsolutions.travel_company.entity.Hotel;

public class HotelMapper {
    public static HotelShortResponse toHotelShortResponse(Hotel hotel) {
        if (hotel.equals(null)) return null;

        HotelShortResponse hotelShortResponse = HotelShortResponse.builder()
                                                .id(hotel.getId())
                                                .name(hotel.getName())
                                                .description(hotel.getDescription())
                                                .address(toShortAddress(hotel.getAddress()))
                                                .phone(hotel.getContacts().getPhone())
                                                .build();
        return hotelShortResponse;
    }

    public static HotelFullResponse toHotelFullResponse(Hotel hotel) {
        if (hotel.equals(null)) return null;

        HotelFullResponse hotelFullResponse = HotelFullResponse.builder()
                                                .id(hotel.getId())
                                                .name(hotel.getName())
                                                .description(hotel.getDescription())
                                                .brand(hotel.getBrand())
                                                .address(toAddressResponse(hotel.getAddress()))
                                                .contacts(toContactsResponse(hotel.getContacts()))
                                                .arrivalTime(toArrivalTimeResponse(hotel.getArrivalTime()))
                                                .amenities(amenitiesToSetString(hotel.getAmenities()))
                                                .build();
        return hotelFullResponse;
    }

    public static Hotel createHotelRequestToHotel(CreateHotelRequest createHotelRequest) {
        Hotel hotel = Hotel.builder()
                        .id(null)
                        .name(createHotelRequest.getName())
                        .description(createHotelRequest.getDescription())
                        .brand(createHotelRequest.getBrand())
                        .address(addressRequestToAddress(createHotelRequest.getAddress()))
                        .contacts(contactsRequestToContacts(createHotelRequest.getContacts()))
                        .arrivalTime(arrivalTimeRequestToArrivalTime(createHotelRequest.getArrivalTime()))
                        .build();

        return hotel;
    }

    private static String toShortAddress(Address address) {
        return address.getHouseNumber() + " " + address.getStreet() + ", " + address.getCity() +
                ", " + address.getPostCode() + ", " + address.getCountry();
    }

    private static AddressResponse toAddressResponse(Address address) {
        return AddressResponse.builder()
                .houseNumber(address.getHouseNumber())
                .street(address.getStreet())
                .city(address.getCity())
                .country(address.getCountry())
                .postCode(address.getPostCode())
                .build();
    }

    private static ContactsResponse toContactsResponse(Contacts contacts) {
        return ContactsResponse.builder()
                .phone(contacts.getPhone())
                .email(contacts.getEmail())
                .build();
    }

    private static ArrivalTimeResponse toArrivalTimeResponse(ArrivalTime arrivalTime) {
        return ArrivalTimeResponse.builder()
                .checkIn(arrivalTime.getCheckIn())
                .checkOut(arrivalTime.getCheckOut())
                .build();
    }

    private static Set<String> amenitiesToSetString(Set<Amenity> amenities) {
        if (amenities.equals(null)) {
            return java.util.Collections.emptySet();
        }

        return amenities.stream().map(Amenity::getName).collect(Collectors.toSet());
    }

    private static Address addressRequestToAddress(AddressRequest addressRequest) {
        return Address.builder()
                .houseNumber(addressRequest.getHouseNumber())
                .street(addressRequest.getStreet())
                .city(addressRequest.getCity())
                .country(addressRequest.getCountry())
                .postCode(addressRequest.getPostCode())
                .build();
    }
    
    private static Contacts contactsRequestToContacts(ContactsRequest contactsRequest) {
        return new Contacts(contactsRequest.getPhone(), contactsRequest.getEmail());
    }

    private static ArrivalTime arrivalTimeRequestToArrivalTime(ArrivalTimeRequest arrivalTimeRequest) {
        return new ArrivalTime(arrivalTimeRequest.getCheckIn(), arrivalTimeRequest.getCheckOut());
    }
}
