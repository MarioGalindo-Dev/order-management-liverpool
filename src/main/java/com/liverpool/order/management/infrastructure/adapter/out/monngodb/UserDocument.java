package com.liverpool.order.management.infrastructure.adapter.out.monngodb;


import com.liverpool.order.management.domain.model.Order;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import java.util.List;

@Document(collection = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDocument {
    @MongoId
    private String userId;

    private String name;
    private String paternalSurname;
    private String maternalSurname;
    private String email;
    private DeliveryAddressDocument deliveryAddress;
    private List<String> orders;
}