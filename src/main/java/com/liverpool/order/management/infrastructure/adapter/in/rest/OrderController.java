package com.liverpool.order.management.infrastructure.adapter.in.rest;


import com.liverpool.order.management.application.command.CreateUserCommand;
import com.liverpool.order.management.application.port.in.CreateUserUseCase;
import com.liverpool.order.management.application.port.in.QueryOrderUseCase;
import com.liverpool.order.management.application.search.OrderSearchCriteria;
import com.liverpool.order.management.domain.model.OrderItem;
import com.liverpool.order.management.domain.model.SearchField;
import com.liverpool.order.management.domain.model.User;
import com.liverpool.order.management.infrastructure.adapter.in.rest.mapper.ItemRestMapper;
import com.liverpool.order.management.infrastructure.adapter.in.rest.mapper.OrderRestMapper;
import com.liverpool.order.management.infrastructure.adapter.in.rest.mapper.UserRestMapper;
import com.liverpool.order.management.infrastructure.adapter.in.rest.request.CreateUserRequest;
import com.liverpool.order.management.infrastructure.adapter.in.rest.response.OrderResponse;
import com.liverpool.order.management.infrastructure.adapter.in.rest.response.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@Tag(
        name = "Orders",
        description = "Operations for searching orders"
)
public class OrderController {

    private final QueryOrderUseCase orderQueryUseCase;
    private final OrderRestMapper orderRestMapper;

    public OrderController(QueryOrderUseCase orderQueryUseCase, OrderRestMapper orderRestMapper) {
        this.orderQueryUseCase = orderQueryUseCase;
        this.orderRestMapper = orderRestMapper;
    }

    @Operation(
            summary = "Search orders",
            description = """
                    Searches orders by order reference, estimated
                    delivery date or store name.
                    Dates must use the yyyy-MM-dd format.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Orders matching the search"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid search field, text or date format",
                    content = @Content(
                            schema = @Schema(
                                    implementation = ErrorResponse.class
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "502",
                    description = "An external order service is unavailable",
                    content = @Content(
                            schema = @Schema(
                                    implementation = ErrorResponse.class
                            )
                    )
            )
    })
    @GetMapping("/search")
    public ResponseEntity<List<OrderResponse>> search(
            @Parameter( description = """
                            Text to search. Use yyyy-mm-dd when
                            searching by ORDER_STATUS.
                            """,
                            required = true,
            examples = {
                         @ExampleObject(
                                name = "Order reference",
                                value = "202512087116"
                         ),
                         @ExampleObject(
                                 name = "Delivery date",
                                 value = "2025-12-06"
                         ),
                         @ExampleObject(
                                 name = "Store",
                                 value = "Angelopolis"
                        )
            })
            @RequestParam
            String text,

            @Parameter(
                    description = "Order field used for the search",
                    example = "STORE_NAME"
            )
            @RequestParam SearchField searchField) {

        OrderSearchCriteria criteria =
                new OrderSearchCriteria(text, searchField);

        return ResponseEntity.status(200)
                .body(
                        orderQueryUseCase.search(criteria)
                            .stream()
                            .map(orderRestMapper::from)
                            .toList()
                );
    }
}
