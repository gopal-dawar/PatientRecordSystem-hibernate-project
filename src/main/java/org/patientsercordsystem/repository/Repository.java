package org.patientsercordsystem.repository;

import java.time.LocalDate;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.patientsercordsystem.entity.Patients;
import org.patientsercordsystem.utility.DesignPattern;

public class Repository {
	private static SessionFactory factory = DesignPattern.getSessionFactory();

	public static void addPatients(Patients p) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			session.persist(p);
			transaction.commit();
		}
	}

	public static List<Patients> viewPatientsRecord() {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			List<Patients> list = session.createQuery("from Patients", Patients.class).getResultList();
			transaction.commit();
			return list;
		}
	}

	public static void updatePatientDiseaseAndAdmittedDate(String name, String disease, LocalDate admitteDate) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Patients p = session.createQuery("from Patients where name =:name", Patients.class)
					.setParameter("name", name).getSingleResult();
			p.setDisease(disease);
			p.setAdmitteddDate(admitteDate);
			session.persist(p);
			transaction.commit();
		}
	}

	public static void deletepatientdetailsById(int id) {
		try (Session session = factory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Patients p = session.find(Patients.class, id);
			session.remove(p);
			transaction.commit();
		}
	}

}
