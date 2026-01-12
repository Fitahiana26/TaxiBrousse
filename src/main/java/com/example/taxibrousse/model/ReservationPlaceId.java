package com.example.taxibrousse.model;

import java.io.Serializable;
import java.util.Objects;

public class ReservationPlaceId implements Serializable {

    private Integer id;    // place
    private Integer id_1;  // reservation

    public ReservationPlaceId() {}

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ReservationPlaceId)) return false;
        ReservationPlaceId that = (ReservationPlaceId) o;
        return Objects.equals(id, that.id) &&
               Objects.equals(id_1, that.id_1);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, id_1);
    }
}
