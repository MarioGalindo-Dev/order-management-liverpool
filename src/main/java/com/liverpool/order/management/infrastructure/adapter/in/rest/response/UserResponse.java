package com.liverpool.order.management.infrastructure.adapter.in.rest.response;

import java.util.List;

public record UserResponse(String idUsuario,
                           String nombre,
                           String apellidoPaterno,
                           String apellidoMaterno,
                           String correoElectronico,
                           String direccionDeEnvio,
                           List<String> ordenes) {

}
