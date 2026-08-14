package com.liverpool.order.management.application.port.in;

import com.liverpool.order.management.application.command.UpdateUserCommand;
import com.liverpool.order.management.domain.model.User;

public interface UpdateUserUseCase {


    User update(
            String userId,
            UpdateUserCommand command
    );
}