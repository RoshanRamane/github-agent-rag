package com.protobufFactory.controller;

import com.google.protobuf.InvalidProtocolBufferException;
import com.protobufFactory.common.RequestType;
import com.protobufFactory.service.ProtoUtilityService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Factory Service", description = "Wrapper APIs for UnityInterop service")
@RestController
@RequestMapping("/unity-interop")
public class UnityInteropController {

    Logger logger = LogManager.getLogger(UnityInteropController.class);

    @Autowired
    ProtoUtilityService service;

    @PostMapping(value = "/service-request/{requestName}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> serviceRequest(@RequestBody String requestJson, @PathVariable String requestName)
            throws InvalidProtocolBufferException {

        logger.info("JsonRequest : {}", requestJson);
        RequestType requestType = RequestType.fromString(requestName);
        String jsonResponse = service.call(requestJson, requestType.getReqClass(), requestType.getResClass());
        logger.info("JsonResponse : {}", jsonResponse);
        return ResponseEntity.status(HttpStatus.OK).body(jsonResponse);
    }
}
