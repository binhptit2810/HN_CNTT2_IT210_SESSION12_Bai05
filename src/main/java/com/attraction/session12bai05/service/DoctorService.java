package com.attraction.session12bai05.service;

import com.attraction.session12bai05.model.Doctor;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class DoctorService {
	private final Map<Integer, Doctor> doctorStore = new ConcurrentHashMap<>();

	@PostConstruct
	void initData() {
		save(new Doctor(1, "Nguyen Minh Anh", "Noi tim mach", 8,
				"0901002001", "Ha Noi", LocalDate.of(2019, 3, 15), "doctor-1.svg"));
		save(new Doctor(2, "Tran Thu Ha", "Noi than kinh", 5,
				"0901002002", "Hai Phong", LocalDate.of(2021, 7, 10), "doctor-2.svg"));
		save(new Doctor(3, "Le Quang Huy", "Da lieu", 11,
				"0901002003", "Da Nang", LocalDate.of(2017, 11, 5), "doctor-3.svg"));
	}

	public List<Doctor> findAll() {
		List<Doctor> doctors = new ArrayList<>(doctorStore.values());
		doctors.sort(Comparator.comparing(Doctor::getDoctorId));
		return doctors;
	}

	public Optional<Doctor> findById(Integer doctorId) {
		return Optional.ofNullable(doctorStore.get(doctorId));
	}

	public Optional<Doctor> findByPhone(String phone) {
		return doctorStore.values().stream()
				.filter(doctor -> doctor.getPhone() != null && doctor.getPhone().equals(phone))
				.findFirst();
	}

	public Doctor save(Doctor doctor) {
		doctorStore.put(doctor.getDoctorId(), doctor);
		return doctor;
	}

	public boolean updateById(Integer doctorId, Doctor updatedDoctor) {
		if (!doctorStore.containsKey(doctorId)) {
			return false;
		}
		updatedDoctor.setDoctorId(doctorId);
		doctorStore.put(doctorId, updatedDoctor);
		return true;
	}
}

