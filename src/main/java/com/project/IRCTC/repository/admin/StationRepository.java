package com.project.IRCTC.repository.admin;

import com.project.IRCTC.entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StationRepository extends JpaRepository<Station, Long> {
    boolean existsByStationCode(String stationCode);
}
