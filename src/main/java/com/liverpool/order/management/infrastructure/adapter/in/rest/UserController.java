package com.liverpool.order.management.infrastructure.adapter.in.rest;

import com.liverpool.order.management.application.command.CreateUserCommand;
import com.liverpool.order.management.application.command.UpdateUserCommand;
import com.liverpool.order.management.application.port.in.CreateUserUseCase;
import com.liverpool.order.management.application.port.in.QueryUserUseCase;
import com.liverpool.order.management.application.port.in.UpdateUserUseCase;
import com.liverpool.order.management.domain.model.User;
import com.liverpool.order.management.infrastructure.adapter.in.rest.mapper.UserRestMapper;
import com.liverpool.order.management.infrastructure.adapter.in.rest.request.CreateUserRequest;
import com.liverpool.order.management.infrastructure.adapter.in.rest.request.UpdateUserRequest;
import com.liverpool.order.management.infrastructure.adapter.in.rest.response.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "Users",
        description = "Operaciones para administrar usuarios"
    )
@RestController
@RequestMapping("/api/v1/users")
@AllArgsConstructor
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final QueryUserUseCase queryUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final UserRestMapper mapper;

    @Operation(
            summary = "Crear usuario",
            description = """
                    Crea un nuevo usuario utilizando la información
                    proporcionada en la solicitud.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Usuario creado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = UserResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "La solicitud contiene datos inválidos",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Ya existe un usuario con el mismo identificador",
                    content = @Content
            )
    })
    @PostMapping
    public ResponseEntity<UserResponse> create(
            @Valid @RequestBody CreateUserRequest request) {

        CreateUserCommand command = mapper.toCommand(request);
        User User = createUserUseCase.create(command);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mapper.toResponse(User));
    }

    @Operation(
            summary = "Consultar usuario por ID",
            description = "Obtiene la información de un usuario específico."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Usuario encontrado",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = UserResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "El usuario no existe",
                    content = @Content
            )
    })
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUser(
            @PathVariable String userId) {

        User user = queryUserUseCase.findByUserId(userId);
        return ResponseEntity.ok(mapper.toResponse(user));
    }
    @Operation(
            summary = "Consultar todos los usuarios",
            description = "Obtiene la lista de usuarios registrados."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Usuarios consultados correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                    schema = @Schema(
                                            implementation = UserResponse.class
                                    )
                            )
                    )
            )
    })
    @GetMapping
    public ResponseEntity<List<UserResponse>> getUsers() {

        List<UserResponse> response = queryUserUseCase.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();

        return ResponseEntity.ok(response);
    }
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Usuario actualizado correctamente",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = UserResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "La solicitud contiene datos invalidos",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "El usuario no existe",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Los datos actualizados generan un conflicto",
                    content = @Content
            )
    })
    @PatchMapping("/{userId}")
    public ResponseEntity<UserResponse> update(
            @Parameter(
                    description = "Identificador unico del usuario",
                    required = true,
                    example = "aa2ae8bf-6b32-45dc-bb69-14e899bd8fed"
            )
            @PathVariable String userId,
            @Valid @RequestBody UpdateUserRequest request) {

        UpdateUserCommand command = mapper.toCommand(request);
        User user = updateUserUseCase.update(userId,command);

        return ResponseEntity.status(HttpStatus.OK)
                .body(mapper.toResponse(user));
    }
}
