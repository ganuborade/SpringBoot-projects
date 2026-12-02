package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "ans")
@Data
public class Answer {

	@Id
	@Column(name = "ans_id")
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int ansId;
	
	@Column(name = "answer",length = 100)
	private String answer;
	
	@OneToOne(mappedBy = "answer")
	//@JoinColumn(name = "ans_id")
	private Question question;
}
