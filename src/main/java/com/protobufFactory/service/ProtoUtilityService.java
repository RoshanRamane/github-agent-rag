package com.protobufFactory.service;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.util.JsonFormat;
import com.protobufFactory.common.ResponseUtility;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.lang.reflect.Method;
import java.util.Arrays;

@Service
public class ProtoUtilityService {

    Logger logger = LogManager.getLogger(ProtoUtilityService.class);

    public <ReqT, ResT> String call(String json, Class<ReqT> reqClass, Class<ResT> resClass) {
        try {
            Message requestMessage = (Message) jsonToProtobuf(json, reqClass);
            Message responseMessage = (Message) process(requestMessage, resClass);
            return protobufToJson(responseMessage);
        } catch (Exception e) {
            throw new RuntimeException("Failed to process request: " + e.getMessage(), e);
        }
    }

    private <T> T jsonToProtobuf(String json, Class<T> reqClass) {
        try {
            Method newBuilderMethod = reqClass.getMethod("newBuilder");
            Message.Builder builder = (Message.Builder) newBuilderMethod.invoke(null);
            JsonFormat.parser().merge(json, builder);
            return (T) builder.build();
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert JSON to protobuf message", e);
        }
    }

    private <T> T process(Message message, Class<T> resClass) {
        byte[] requestBytes = message.toByteArray();
        logger.info("Request Bytes : {} : {}", message.getClass().getName(), Arrays.toString(requestBytes));

        //Get bytes from server
        byte[] responseBytes = ResponseUtility.getResponse(message);
        logger.info("Response Bytes : {} : {}", resClass.getName(), Arrays.toString(responseBytes));

        try {
            Method parseFromMethod = resClass.getMethod("parseFrom", byte[].class);
            return (T) parseFromMethod.invoke(null, responseBytes);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse response byte to protobuf object : " + e.getMessage(), e);
        }
    }

    private String protobufToJson(Message message) {
        try {
            return JsonFormat.printer().print(message);
        } catch (InvalidProtocolBufferException e) {
            throw new RuntimeException("Failed to convert protobuf message to JSON: " + e.getMessage(), e);
        }
    }
}
