package com.protobufFactory.common;

import com.google.protobuf.Message;
import com.protobufFactory.Scientia.PatientDataService.PatientDataService;
import com.protobufFactory.UserProfileService.UserProfileService;

public enum RequestType {

    GET_USER_PROFILE("getuserprofile", UserProfileService.GetUserProfileReq.class, UserProfileService.GetUserProfileRes.class),
    GET_PATIENT("getpatient", PatientDataService.GetPatientReq.class, PatientDataService.GetPatientRes.class),
    GET_PATIENT_CHART("getpatientchart", PatientDataService.GetPatientChartReq.class, PatientDataService.GetPatientChartRes.class),
    GET_PERSON_NAME("getpersonname", UserProfileService.GetPersonNameReq.class, UserProfileService.GetPersonNameRes.class);

    private final String value;
    private final Class<? extends Message> reqClass;
    private final Class<? extends Message> resClass;

    RequestType(String value, Class<? extends Message> reqClass, Class<? extends Message> resClass) {
        this.value = value;
        this.reqClass = reqClass;
        this.resClass = resClass;
    }

    public String getValue() {
        return value;
    }

    public Class<? extends Message> getReqClass() {
        return reqClass;
    }

    public Class<? extends Message> getResClass() {
        return resClass;
    }

    public static RequestType fromString(String value) {
        for (RequestType rt : RequestType.values()) {
            if (rt.value.equalsIgnoreCase(value)) {
                return rt;
            }
        }
        throw new IllegalStateException("Invalid request type: " + value);
    }
}
