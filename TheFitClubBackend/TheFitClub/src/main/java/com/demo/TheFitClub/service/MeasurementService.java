package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Measurement;

import java.util.List;
import java.util.Optional;

public interface MeasurementService {

	Optional<List<Measurement>> getById(int user_id);

	Measurement updateMeasurement(int user_id, Measurement m);

}
