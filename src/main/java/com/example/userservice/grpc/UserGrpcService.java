package com.example.userservice.grpc;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class UserGrpcService extends com.example.userservice.grpc.UserServiceGrpcGrpc.UserServiceGrpcImplBase {

    @Override
    public void getUser(com.example.userservice.grpc.UserRequest request, StreamObserver<com.example.userservice.grpc.UserResponse> responseObserver) {
        com.example.userservice.grpc.UserResponse response = com.example.userservice.grpc.UserResponse.newBuilder()
                .setId(request.getUserId())
                .setName("Nguyen Van A")
                .setEmail("a@example.com")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}