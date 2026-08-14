package com.liverpool.order.management.infrastructure.config;

import com.liverpool.order.management.application.port.in.*;
import com.liverpool.order.management.application.port.out.ItemProviderPort;
import com.liverpool.order.management.application.port.out.OrderProviderPort;
import com.liverpool.order.management.application.port.out.UserRepositoryPort;
import com.liverpool.order.management.application.search.FuzzyTextMatcher;
import com.liverpool.order.management.application.search.OrderDateParser;
import com.liverpool.order.management.application.search.TextNormalizer;
import com.liverpool.order.management.application.service.OrderItemSearchService;
import com.liverpool.order.management.application.service.OrderSearchService;
import com.liverpool.order.management.application.service.UserApplicationService;
import com.liverpool.order.management.application.strategy.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;

import java.util.List;

@Configuration
public class ApplicationConfiguration {

    @Bean
    QueryOrderUseCase queryOrderUseCase(
            OrderProviderPort orderProvider,
            ItemProviderPort itemProvider,
            OrderSearchStrategyResolver registry) {

        return new OrderSearchService(
                orderProvider,
                itemProvider,
                registry
        );
    }

    @Bean
    UserApplicationService userApplicationService(
            UserRepositoryPort userRepository,
            OrderProviderPort orderProvider) {

        return new UserApplicationService(
                userRepository,
                orderProvider
        );
    }
    @Bean
    public QueryItemUseCase queryItemUseCase(ItemProviderPort itemProviderPort, FuzzyTextMatcher matcher){
        return new OrderItemSearchService(itemProviderPort, matcher);
    }

    @Bean
    TextNormalizer textNormalizer() {
        return new TextNormalizer();
    }

    @Bean
    FuzzyTextMatcher fuzzyTextMatcher(
            TextNormalizer textNormalizer) {
        return new FuzzyTextMatcher(textNormalizer);
    }

    @Bean
    OrderSearchStrategy orderReferenceSearchStrategy(
            TextNormalizer textNormalizer) {
        return new OrderReferenceSearchStrategy(textNormalizer);
    }

    @Bean
    OrderSearchStrategy StoreNameOrderSearchStrategy(
            FuzzyTextMatcher matcher) {
        return new StoreNameOrderSearchStrategy(matcher);
    }

    @Bean
    OrderSearchStrategyResolver orderSearchStrategyResolver(
            List<OrderSearchStrategy> strategies) {
        return new OrderSearchStrategyResolver(strategies);
    }

    @Bean
    public RestClient restClient() {
       return RestClient.builder()
                .baseUrl("https://6994a4eab081bc23e9c0f61e.mockapi.io/api/v1/")
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();



    }
    @Bean
    OrderDateParser orderDateParser() {
        return new OrderDateParser();
    }

    @Bean
    OrderStatusSearchStrategy orderStatusSearchStrategy(
            OrderDateParser dateParser) {
        return new OrderStatusSearchStrategy(dateParser);
    }

}
