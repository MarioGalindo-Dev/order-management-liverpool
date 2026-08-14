package com.liverpool.order.management.infrastructure.adapter.in.rest;

import com.liverpool.order.management.application.command.QueryItemCommand;
import com.liverpool.order.management.application.port.in.QueryItemUseCase;
import com.liverpool.order.management.domain.model.OrderItem;
import com.liverpool.order.management.infrastructure.adapter.in.rest.mapper.ItemRestMapper;
import com.liverpool.order.management.infrastructure.adapter.in.rest.response.ItemResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/items")
@AllArgsConstructor
@Tag(
        name = "Items",
        description = "Operations for searching product Items"
)
public class ItemController {

    private final QueryItemUseCase itemQueryUseCase;
    private final ItemRestMapper mapper;

    @Operation(
            summary = "Search items by display name",
            description = """
                    Performs a flexible type-ahead search by product
                    display name. The comparison ignores accents,
                    capitalization and minor spelling errors.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Items matching the search"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "The displayName parameter is invalid",
                    content = @Content(
                            schema = @Schema(
                                    implementation = ErrorResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "502",
                    description = "The external item service is unavailable",
                    content = @Content(
                            schema = @Schema(
                                    implementation = ErrorResponse.class
                            )
                    )
            )
    })
    @GetMapping
    public ResponseEntity<List<ItemResponse>> search(
            @RequestParam(
                    name = "displayName",
                    required = true,
                    defaultValue = ""
            )
            String displayName) {

        QueryItemCommand command =
                new QueryItemCommand(displayName);

        List<OrderItem> orderItems = itemQueryUseCase.query(command);

        return ResponseEntity.status(HttpStatus.OK)
                .body(mapper.toResponse(orderItems));
    }
}
