package com.protobufFactory.common;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.util.JsonFormat;
import com.protobufFactory.Scientia.ExaminationReportOuterClass;
import com.protobufFactory.Scientia.PatientChartOuterClass;
import com.protobufFactory.Scientia.PatientDataService.PatientDataService;
import com.protobufFactory.Scientia.Reports;
import com.protobufFactory.Types.*;
import com.protobufFactory.UserProfileService.UserProfileService;

import java.util.ArrayList;
import java.util.List;

public class ResponseUtility {

    public static byte[] getResponse(Message message) {
        if (message instanceof UserProfileService.GetUserProfileReq) {
            return getUserProfileByteRes();
        } else if (message instanceof UserProfileService.GetPersonNameReq) {
            return getGetPersonNameRes();
        } else if (message instanceof PatientDataService.GetPatientReq) {
            return getPatientRes();
        } else if (message instanceof PatientDataService.GetPatientChartReq) {
            return getGetPatientChartRes();
        } else {
            throw new IllegalArgumentException("Response is not defined for : " + message.getClass().getName());
        }
    }


    public static byte[] getUserProfileByteRes() {

        //Build User for GetUserProfileRes
        UserOuterClass.User user = UserOuterClass.User.newBuilder().setActive(true).build();

        //Build personName for person
        Demographics.PersonName personName = Demographics.PersonName.newBuilder()
                .setFamily("Shaikh")
                .setFull("Sameer Shaikh").build();

        Demographics.Person person = Demographics.Person.newBuilder().setName(personName).build();

        //Build GetUserProfileRes
        UserProfileService.GetUserProfileRes getUserProfileRes = UserProfileService.GetUserProfileRes.newBuilder()
                .setUser(user).setDemographic(person).build();

        return getUserProfileRes.toByteArray();
    }

    public static byte[] getGetPersonNameRes() {
        Demographics.PersonName personName = Demographics.PersonName.newBuilder()
                .setFamily("Shaikh")
                .setFull("Sameer Shaikh")
                .build();

        UserProfileService.GetPersonNameRes getPersonName = UserProfileService.GetPersonNameRes.newBuilder()
                .setPersonName(personName).build();

        return getPersonName.toByteArray();
    }

    public static byte[] getPatientRes() {
        //Build personName for person
        Demographics.PersonName personName = Demographics.PersonName.newBuilder()
                .setFamily("Ramane")
                .setFull("Roshan Ramane")
                .build();

        Demographics.Person person = Demographics.Person.newBuilder()
                .setName(personName)
                .build();

        PatientOuterClass.Patient patient = PatientOuterClass.Patient.newBuilder()
                .setDemographic(person)
                .build();

        PatientDataService.GetPatientRes getPatientRes = PatientDataService.GetPatientRes.newBuilder()
                .setPatient(patient)
                .build();
        return getPatientRes.toByteArray();
    }

    public static byte[] getGetPatientChartRes() {
        Reports.ExecutiveReport.EyeSummary eyeSummary = Reports.ExecutiveReport.EyeSummary.newBuilder()
                .setStatus(Reports.ExecutiveReport.Status.PendingPlan)
                .build();

        Reports.ExecutiveReport executiveReport = Reports.ExecutiveReport.newBuilder()
                .setOd(eyeSummary)
                .build();

        PatientChartOuterClass.PatientChart patientChart = PatientChartOuterClass.PatientChart.newBuilder()
                .setExecutiveReport(executiveReport)
                .build();

        PatientDataService.GetPatientChartRes getPatientChartRes = PatientDataService.GetPatientChartRes.newBuilder()
                .setChart(patientChart)
                .build();

        return getPatientChartRes.toByteArray();
    }


}
