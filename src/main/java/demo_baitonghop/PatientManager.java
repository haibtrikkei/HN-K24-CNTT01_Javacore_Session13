package demo_baitonghop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PatientManager {
    private List<Patient> patients;

    public PatientManager() {
        patients = new ArrayList<>();
    }
    public boolean addPatient(Patient patient){
        return patients.add(patient);
    }

    public Patient getPatientById(int patientId){
        for (Patient patient : patients){
            if (patient.getId() == patientId){
                return patient;
            }
        }
        return null;
    }

    public boolean removePatient(int patientId){
        return patients.remove(getPatientById(patientId));
    }

    public boolean updatePatient(int patientId, Patient updatedPatient){
        //Tìm chỉ số theo id
        int index = -1;
        for(int i=0;i<patients.size();i++){
            if(patients.get(i).getId() == patientId){
                index = i;
                break;
            }
        }

        if(index == -1){
            return false;
        }
        return patients.set(index,updatedPatient)!=null;
    }

    public void searchPatientByName(String name){
        int found = 0;
        for(Patient patient : patients){
            if(patient.getFullName().toLowerCase().contains(name.toLowerCase())){
                found++;
                System.out.println(patient);
            }
        }
        System.out.println("Có "+found+" bệnh nhân được tìm thấy!");
    }

    public void displayPatients(){
        if(patients.isEmpty()){
            System.out.println("Chưa có bệnh nhân nào!");
            return;
        }
        System.out.println("Danh sách bệnh nhân: ");
        for(Patient patient : patients){
            System.out.println(patient);
        }
    }
}
