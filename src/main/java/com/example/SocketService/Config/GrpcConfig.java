package com.example.SocketService.Config;

import com.example.SocketService.Services.RideNotificationService;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.annotation.PostConstruct;

@Configuration
@RequiredArgsConstructor
public class GrpcConfig {

    @Value("${grpc.serve.port:9091}")
    private int grpcServerPort;

    private final RideNotificationService rideNotificationService;

    @PostConstruct
    public void startGrpcServer() throws Exception{
        Server server = ServerBuilder
                .forPort(grpcServerPort)
                .addService(rideNotificationService)
                .build()
                .start();

        new Thread(()->{
            try{
                if(server != null){
                    server.awaitTermination();
                }
            }catch(InterruptedException e){
                Thread.currentThread().interrupt();
                System.out.println("grpc Server Interrupted");
            }
        }).start();

        Runtime.getRuntime().addShutdownHook(new Thread(()->{
            System.out.println("Shutting down grpc server");
            if(server != null)server.shutdown();
        }));
    }

}
