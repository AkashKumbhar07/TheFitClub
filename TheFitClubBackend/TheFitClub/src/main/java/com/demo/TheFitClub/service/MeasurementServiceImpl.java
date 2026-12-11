package com.demo.TheFitClub.service;

import com.demo.TheFitClub.model.Measurement;
import com.demo.TheFitClub.repository.MeasurementRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MeasurementServiceImpl implements MeasurementService {

	@Autowired
	private MeasurementRepository measurementrepository;

	

	@Override
	public Measurement updateMeasurement(int user_id, Measurement m) {
		Optional<Measurement> exsitingMeasurement = measurementrepository.getMeasureById(user_id);

		if (exsitingMeasurement.isPresent()) {
			Measurement measure = exsitingMeasurement.get();

			measure.setArm(m.getArm());
			measure.setCalf(m.getCalf());
			measure.setChest(m.getChest());
			measure.setMdate(m.getMdate());
			measure.setThigh(m.getThigh());
			measure.setWaist(m.getWaist());
			measure.setUser_id(m.getUser_id());
			return measurementrepository.save(m);
		} else
			return measurementrepository.save(m);
	}



	@Override
	public Optional<List<Measurement>> getById(int user_id) {
		Optional<List<Measurement>> mlist= measurementrepository.getMeasurementByUserId(user_id);
		if(mlist.isEmpty()) {
	     return Optional.empty();
		}else
		return mlist;
	}

}
