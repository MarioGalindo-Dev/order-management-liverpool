package com.liverpool.order.management.application.port.in;

import com.liverpool.order.management.application.command.CreateUserCommand;
import com.liverpool.order.management.domain.model.User;

public interface DeleteUserUseCase {

    User delete(CreateUserCommand command);
}