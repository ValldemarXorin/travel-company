package com.gpsolutions.travel_company.repository.specification;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.domain.Specification;

import com.gpsolutions.travel_company.entity.Hotel;

import jakarta.persistence.criteria.JoinType;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class HotelSpecification {

    public static Specification<Hotel> nameContains(String name) {
        return (root, query, cb) ->
                name == null || name.isBlank()
                        ? null
                        : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Hotel> brandContains(String brand) {
        return (root, query, cb) ->
                brand == null || brand.isBlank()
                        ? null
                        : cb.like(cb.lower(root.get("brand")), "%" + brand.toLowerCase() + "%");
    }

    public static Specification<Hotel> cityContains(String city) {
        return (root, query, cb) ->
                city == null || city.isBlank()
                        ? null
                        : cb.like(cb.lower(root.get("address").get("city")), "%" + city.toLowerCase() + "%");
    }

    public static Specification<Hotel> countryContains(String country) {
        return (root, query, cb) ->
                country == null || country.isBlank()
                        ? null
                        : cb.like(cb.lower(root.get("address").get("country")), "%" + country.toLowerCase() + "%");
    }

    public static Specification<Hotel> hasAnyAmenity(List<String> amenities) {
        return (root, query, cb) -> {
            if (amenities == null || amenities.isEmpty()) {
                return null;
            }

            query.distinct(true);

            return root.join("amenities", JoinType.LEFT)
                    .get("name")
                    .in(amenities);
        };
    }
}
