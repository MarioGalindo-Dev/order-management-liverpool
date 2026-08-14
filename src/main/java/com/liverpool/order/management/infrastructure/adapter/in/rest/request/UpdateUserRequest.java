package com.liverpool.order.management.infrastructure.adapter.in.rest.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import java.util.List;

public record UpdateUserRequest(
                                 String nombre,
                                 String apellidoPaterno,
                                 String apellidoMaterno,
                                 @Email String correoElectronico,
                                 @Valid String direccionDeEnvio,
                                 List<String> ordenes) {


}
