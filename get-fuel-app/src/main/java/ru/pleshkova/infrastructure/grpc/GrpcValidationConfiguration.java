package ru.pleshkova.infrastructure.grpc;

import build.buf.protovalidate.ValidatorFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcValidationConfiguration {

    @Bean
    ProtoValidationInterceptor validatingServerInterceptor() {
        return new ProtoValidationInterceptor(ValidatorFactory.newBuilder().build());
    }
}
