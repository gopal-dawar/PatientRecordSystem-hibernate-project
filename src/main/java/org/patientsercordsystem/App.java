package org.patientsercordsystem;

import java.time.LocalDate;
import java.util.Scanner;

import org.patientsercordsystem.entity.Patients;
import org.patientsercordsystem.repository.Repository;

/**
 * Hello world!
 */
public class App {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean b = false;
		while (!b) {
			menu();
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				System.out.println("Provide the patient details!");
				System.out.println("Enter id of patient : ");
				int id = sc.nextInt();

				System.out.println("Enter the patient name : ");
				sc.nextLine();
				String name = sc.nextLine();

				System.out.println("Enter patient age : ");
				int age = sc.nextInt();

				System.out.println("Enter the disease : ");
				sc.nextLine();
				String disease = sc.nextLine();

				System.out.println("Enter admittedDate (yyyy-mm-dd) : ");
				LocalDate admitteDate = LocalDate.parse(sc.nextLine());

				Patients p = new Patients();
				p.setId(id);
				p.setName(name);
				p.setAge(age);
				p.setDisease(disease);
				p.setAdmitteddDate(admitteDate);
				Repository.addPatients(p);
				System.out.println("New Patient details successfully Added");
				break;
			}
			case 2: {
				System.out.println("Patients Records");
				Repository.viewPatientsRecord().forEach(System.out::println);
				break;
			}
			case 3: {
				sc.nextLine();
				System.out.println("Enter the patient name : ");
				String name = sc.nextLine();

				System.out.println("Enter the disease : ");
				String disease = sc.nextLine();

				System.out.println("Enter the adimittedDate : ");
				LocalDate admitteDate = LocalDate.parse(sc.nextLine());

				Repository.updatePatientDiseaseAndAdmittedDate(name, disease, admitteDate);

				System.out.println("Patient Details Successfully updated");
				break;
			}
			case 4: {
				sc.nextLine();
				System.out.println("Enter the id of patient : ");
				int id = sc.nextInt();

				Repository.deletepatientdetailsById(id);
				System.out.println("Data successfully Deleted");
				break;
			}
			case 5: {
				sc.nextLine();
				System.err.println("Are you sure to exit (yes/no)....");
				String yes = sc.nextLine();
				if (yes.equalsIgnoreCase("yes")) {
					b = true;
					System.out.println("Application Close");
				}
				break;
			}
			default:
				System.err.println("Wrong Input..!");
			}
		}
		sc.close();
	}

	public static void menu() {
		System.out.println("=============================================");
		System.out.println("Welcome Patients Dashboard");
		System.out.println("=============================================");
		System.out.println("Select options");
		System.out.println("1. Add new Patients");
		System.out.println("2. View All Patients Records");
		System.out.println("3. Update Disease or addmittedDate");
		System.out.println("4. Delete patient record by Id");
		System.out.println("5. Close Application");
	}
}
