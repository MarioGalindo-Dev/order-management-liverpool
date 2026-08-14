package com.liverpool.order.management.infrastructure.adapter.in.rest.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateUserRequest(@NotBlank String idUsuario,
                                    @NotBlank String nombre,
                                    @NotBlank String apellidoPaterno,
                                    @NotBlank String apellidoMaterno,
                                    @NotBlank @Email String correoElectronico,
                                    @NotNull @Valid String direccionDeEnvio
) {

}
