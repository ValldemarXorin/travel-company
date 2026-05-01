package com.gpsolutions.travel_company.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.gpsolutions.travel_company.entity.Hotel;
import com.gpsolutions.travel_company.repository.projection.HistogramRow;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long>, JpaSpecificationExecutor<Hotel> {
    public List<Hotel> findByNameContainingIgnoreCase(String name);
    public List<Hotel> findByBrandContainingIgnoreCase(String brand);
    public List<Hotel> findByAddressCityContainingIgnoreCase(String city);
    public List<Hotel> findByAddressCountryContainingIgnoreCase(String country);
    boolean existsByNameAndAddressCityAndAddressStreetAndAddressHouseNumber(String name, String city, 
                                                                            String street, Integer houseNumber);

    @Query("""
           select distinct h
           from Hotel h
           join h.amenities a
           where a.name in :amenities
           """)
    List<Hotel> findByAmenityNames(@Param("amenities") List<String> amenities);

    @Query("""
           select h.brand as value, count(h.id) as count
           from Hotel h
           group by h.brand
           order by h.brand
           """)
    List<HistogramRow> getBrandHistogram();

    @Query("""
           select h.address.city as value, count(h.id) as count
           from Hotel h
           group by h.address.city
           order by h.address.city
           """)
    List<HistogramRow> getCityHistogram();

    @Query("""
           select h.address.country as value, count(h.id) as count
           from Hotel h
           group by h.address.country
           order by h.address.country
           """)
    List<HistogramRow> getCountryHistogram();

    @Query("""
           select a.name as value, count(distinct h.id) as count
           from Hotel h
           join h.amenities a
           group by a.name
           order by a.name
           """)
    List<HistogramRow> getAmenitiesHistogram();
}
