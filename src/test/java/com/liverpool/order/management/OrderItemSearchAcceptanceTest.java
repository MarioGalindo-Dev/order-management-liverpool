package com.liverpool.order.management;

import com.liverpool.order.management.application.command.QueryItemCommand;
import com.liverpool.order.management.application.port.out.ItemProviderPort;
import com.liverpool.order.management.application.search.FuzzyTextMatcher;
import com.liverpool.order.management.application.search.TextNormalizer;
import com.liverpool.order.management.application.service.OrderItemSearchService;
import com.liverpool.order.management.domain.model.OrderItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderItemSearchAcceptanceTest {

    @Mock
    private ItemProviderPort itemProvider;

    @InjectMocks
    private OrderItemSearchService service;

    @BeforeEach
    void setUp() {
        TextNormalizer normalizer = new TextNormalizer();

        FuzzyTextMatcher matcher =
                new FuzzyTextMatcher(normalizer);

        service = new OrderItemSearchService(
                itemProvider,
                matcher
        );

        List<OrderItem> items = catalog();

        when(itemProvider.findAll())
                .thenReturn(items);
    }

    @ParameterizedTest(name = "[{index}] query={0}")
    @MethodSource("searchCases")
    void shouldSearchItemsByDisplayName(
            String query,
            List<String> expectedIds) {

             var lista = service.query(
                        new QueryItemCommand(query)
                );
              List<String> actualIds = lista.stream()
                .map(OrderItem::getId)
                .toList();

        assertThat(actualIds)
                .containsExactlyInAnyOrderElementsOf(expectedIds);
    }

    private static Stream<Arguments> searchCases() {
        return Stream.of(
                // Exact words
                testCase("laptop", "7"),
                testCase("lenovo", "7"),
                testCase("thinkpad", "7"),
                testCase("control", "3"),
                testCase("xbox", "3"),
                testCase("station", "4"),
                testCase("zelda", "5"),
                testCase("wild", "5"),
                testCase("logitech", "8", "10"),
                testCase("levis", "1", "6"),
                testCase("pantalon", "1"),
                testCase("monitor", "9"),
                testCase("iphone", "11"),

                // Numeric values
                testCase("24", "9"),
                testCase("14", "11"),
                testCase("25", "2"),
                testCase("250", "2"),
                testCase("250ml", "2"),

                // Short type-ahead
                testCase("la", "7"),
                testCase("lap", "7"),
                testCase("le", "1", "6", "7"),
                testCase("thi", "7"),
                testCase("xb", "3"),
                testCase("con", "3"),
                testCase("pl", "4", "6"),
                testCase("sta", "4"),
                testCase("lo", "8", "10"),
                testCase("mo", "8", "9"),
                testCase("ace", "9"),
                testCase("ip", "11"),

                // Must not match inside short tokens
                testCase("top"),
                testCase("ovo"),
                testCase("box"),

                // Multiple words
                testCase("laptop lenovo", "7"),
                testCase("lenovo thinkpad", "7"),
                testCase("thinkpad laptop", "7"),
                testCase("control xbox one", "3"),
                testCase("station play", "4"),
                testCase("pantalon levis", "1"),
                testCase("playera levis", "6"),
                testCase("mouse logitech", "8"),
                testCase("teclado logitech", "10"),
                testCase("monitor acer 24", "9"),
                testCase("vasos 250", "2"),
                testCase("zelda wild", "5"),

                // All query tokens must match
                testCase("laptop dell"),
                testCase("mouse teclado"),
                testCase("station xbox"),
                testCase("levis logitech"),

                // Normalization
                testCase("PANTALÓN", "1"),
                testCase("Pantalón,", "1"),
                testCase("Levi's", "1", "6"),
                testCase("  laptop   lenovo  ", "7"),
                testCase("Zelda:", "5"),
                testCase("play, station", "4"),
                testCase("breathe-of-the-wild", "5"),
                testCase("250ML", "2"),

                // One typo
                testCase("pantlon", "1"),
                testCase("pantaln", "1"),
                testCase("levsi", "1", "6"),
                testCase("cristla", "2"),
                testCase("cotnrol", "3"),
                testCase("xboz", "3"),
                testCase("zelad", "5"),
                testCase("laptpo", "7"),
                testCase("latp"),
                testCase("mousr", "8"),
                testCase("logitehc", "8", "10"),
                testCase("monitro", "9"),
                testCase("tecldao", "10"),

                // Typos already present in source data
                testCase("celular", "11"),
                testCase("caballero", "6"),
                testCase("breath", "5"),

                // Two typos for longer words
                testCase("thinkxxd", "7"),
                testCase("logitexx", "8", "10"),

                // Must exceed threshold
                testCase("levxx"),
                testCase("contxxl"),
                testCase("thinkxxx"),
                testCase("zzzzzzzz"),
                testCase("lx"),
                testCase("thk"),

                // Desired compound behavior
                testCase("250 ml", "2"),
                testCase("playstation", "4"),
                testCase("think pad", "7"),
                testCase("iphone14", "11"),
                testCase("iphone 14", "11")
        );
    }

    private static Arguments testCase(
            String query,
            String... expectedIds) {

        return Arguments.of(
                query,
                List.of(expectedIds)
        );
    }

    private static List<OrderItem> catalog() {
        return List.of(
                item("1", "Pantalón Levi´s"),
                item("2", "Vasos cristal 250ml"),
                item("3", "Control Xbox one"),
                item("4", "Play Station 5"),
                item("5", "Zelda: Breathe of the Wild"),
                item("6", "Playera cabellero Levi´s"),
                item("7", "Laptop Lenovo thinkpad"),
                item("8", "Mouse logitech"),
                item("9", "Monitor Acer 24 pulgadas"),
                item("10", "Teclado logitech"),
                item("11", "Celula iPhone 14")
        );
    }

    private static OrderItem item(
            String id,
            String displayName) {

        OrderItem item = new OrderItem(id);
        item.setDisplayName(displayName);

        return item;
    }
}