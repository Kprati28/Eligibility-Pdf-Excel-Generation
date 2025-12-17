package com.el.app.entity;
import java.time.LocalDate;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name  = "ELIGIBILITY_DTLS")
public class EligibilityEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int eId;
	
	private long caseNum;
	
	private String planName;
	
	private String planStatus;
	
	private String holderName;
	
	private Double benefitAmt;
	
	private String denialReason;
	
	private LocalDate startDate;
	
	private LocalDate endDate;
	
	private Long holderSsn;

}
