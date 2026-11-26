package com.pm.patientservice.exception;


import com.pm.patientservice.model.Patient;

public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(String message){}
}
