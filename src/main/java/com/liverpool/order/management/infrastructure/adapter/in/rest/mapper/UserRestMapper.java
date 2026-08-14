package com.liverpool.order.management.infrastructure.adapter.in.rest.mapper;

import com.liverpool.order.management.application.command.CreateUserCommand;
import com.liverpool.order.management.application.command.UpdateUserCommand;
import com.liverpool.order.management.domain.model.User;
import com.liverpool.order.management.infrastructure.adapter.in.rest.request.CreateUserRequest;
import com.liverpool.order.management.infrastructure.adapter.in.rest.request.UpdateUserRequest;
import com.liverpool.order.management.infrastructure.adapter.in.rest.response.UserResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class UserRestMapper {

    OrderRestMapper orderRestMapper;

    public CreateUserCommand toCommand(CreateUserRequest request) {
        return new CreateUserCommand(
                request.idUsuario(),
                request.nombre(),
                request.apellidoPaterno(),
                request.apellidoMaterno(),
                request.correoElectronico(),
                request.direccionDeEnvio()
        );
    }
    public UpdateUserCommand toCommand(UpdateUserRequest request) {
        return new UpdateUserCommand(
                request.nombre(),
                request.apellidoPaterno(),
                request.apellidoMaterno(),
                request.correoElectronico(),
                request.direccionDeEnvio(),
                request.ordenes()
        );
    }

    public UserResponse toResponse(User user) {
        return new UserResponse(
                user.getUserId(),
                user.getName(),
                user.getPaternalSurname(),
                user.getMaternalSurname(),
                user.getEmail(),
                user.getDeliveryAddress().getAddress(),
                user.getOrders()
        );
    }
}
