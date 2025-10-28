package com.example.hospital.repository;
import com.example.hospital.model.Appointment;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.time.LocalDateTime;
import java.util.Optional;

public interface AppointmentRepository extends MongoRepository<Appointment, String> {
    Optional<Appointment> findByDoctorIdAndDateTime(String doctorId, LocalDateTime dateTime);
}
