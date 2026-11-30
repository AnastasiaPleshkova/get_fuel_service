package ru.pleshkova.infrastructure.grpc;

import build.buf.protovalidate.Validator;
import build.buf.protovalidate.exceptions.ValidationException;
import com.google.protobuf.Message;
import io.grpc.*;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ProtoValidationInterceptor implements ServerInterceptor {
    private final Validator validator;

    public ProtoValidationInterceptor(Validator validator) {
        this.validator = validator;
    }

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
            ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        return new ForwardingServerCallListener.SimpleForwardingServerCallListener<>(next.startCall(call, headers)) {
            private boolean rejected;

            @Override
            public void onMessage(ReqT request) {
                if (rejected) return;
                if (request instanceof Message message) {
                    try {
                        var result = validator.validate(message);
                        if (!result.isSuccess()) {
                            rejected = true;
                            call.close(Status.INVALID_ARGUMENT.withDescription(result.toString()), new Metadata());
                            return;
                        }
                    } catch (ValidationException e) {
                        rejected = true;
                        log.error("Failed to evaluate protobuf validation rules", e);
                        call.close(Status.INTERNAL.withDescription("Validation failed"), new Metadata());
                        return;
                    }
                }
                super.onMessage(request);
            }

            @Override
            public void onHalfClose() {
                if (!rejected) super.onHalfClose();
            }
        };
    }
}
