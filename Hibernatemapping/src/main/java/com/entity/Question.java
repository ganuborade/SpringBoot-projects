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
import lombok.Setter;

@Entity
@Table(name = "que")
//@Data
@Setter
public class Question {

	@Id
	@Column(name = "que_id")
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int questionId;
	
	@Column(name = "question",length = 100)
	private String question;
	
	@OneToOne
	@JoinColumn(name = "ans_id")
	private Answer answer;
}
