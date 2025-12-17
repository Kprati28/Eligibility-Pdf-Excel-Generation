package com.el.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.el.app.entity.EligibilityEntity;
import com.el.app.repository.EligibilityRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EligibilityServiceImpl implements EligibilityService {

	private final EligibilityRepository eRepository;

	@Override
	public List<EligibilityEntity> getAllEligibleapplicant() {
		return eRepository.findAll();
	}
}
