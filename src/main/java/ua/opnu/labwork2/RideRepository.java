package ua.opnu.labwork2;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByEndTimeIsNull(); // Для активних поїздок
}
