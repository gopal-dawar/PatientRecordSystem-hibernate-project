package org.patientsercordsystem.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Patients {
	@Id
	private int id;
	private String name;
	private int age;
	private String disease;
	private LocalDate admitteddDate;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public LocalDate getAdmitteddDate() {
		return admitteddDate;
	}

	public void setAdmitteddDate(LocalDate admitteddDate) {
		this.admitteddDate = admitteddDate;
	}

	@Override
	public String toString() {
		return "Id : " + id + "\nName : " + name + "\nAge : " + age + "\nDisease : " + disease + "\nAdmitteddDate : "
				+ admitteddDate + "\n";
	}

}
