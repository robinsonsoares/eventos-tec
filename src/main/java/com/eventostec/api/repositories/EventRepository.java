package com.eventostec.api.repositories;

import com.eventostec.api.domain.event.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {
    @Query("SELECT e FROM Event e WHERE e.date >= :currentDate")
    public Page<Event> findUpcomingEvents(@Param("currentDate")Date currentDate, Pageable pageable);

    @Query("SELECT e FROM Event e " +
            "LEFT JOIN e.address a " +
            "WHERE e.date >= :currentDate AND " +
            "(:title IS NULL OR e.tittle LIKE %:tittle%) AND " +
            "(:city IS NULL OR e.city LIKE %:city%) AND " +
            "(:uf IS NULL OR e.uf LIKE %:uf%) AND " +
            "(:startedDate IS NULL OR e.date >= :startedDate) AND " +
            "(:endDate IS NULL OR e.date >= :endDate)")
    public Page<Event> findFilteredEvents(@Param("currentDate")Date currentDate,
                                          @Param("tittle") String tittle,
                                          @Param("city") String city,
                                          @Param("uf") String uf,
                                          @Param("startDate") String startDate,
                                          @Param("endDate") String endDate,
                                          Pageable pageable);
}
