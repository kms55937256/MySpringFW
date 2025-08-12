package mylab.order.di.xml;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = "classpath:mylab-order-di.xml")
public class OrderSpringTest {

    @Autowired
    private ShoppingCart cartBean;

    @Autowired
    private OrderService serviceBean;

    @Test
    void verifyShoppingCartBean() {
        // 빈 주입 확인
        assertNotNull(cartBean, "ShoppingCart 빈이 정상적으로 주입되지 않았습니다.");

        // 상품 개수 확인
        assertEquals(2, cartBean.getProducts().size(), "상품 개수는 2여야 합니다.");

        // 첫 번째/두 번째 상품 이름 확인
        assertEquals("노트북",   cartBean.getProducts().get(0).getName(), "첫 번째 상품 이름이 다릅니다.");
        assertEquals("스마트폰", cartBean.getProducts().get(1).getName(), "두 번째 상품 이름이 다릅니다.");
    }

    @Test
    void verifyOrderServiceBean() {
        // OrderService 주입 확인
        assertNotNull(serviceBean, "OrderService 빈이 정상적으로 주입되지 않았습니다.");

        // 같은 ShoppingCart가 주입됐는지(참조 동일성) 확인
        assertSame(cartBean, serviceBean.getShoppingCart(), "OrderService에 주입된 카트가 다릅니다.");

        // 총 주문 금액 검증 (1,500,000 + 800,000 = 2,300,000)
        assertEquals(2_300_000d, serviceBean.calculateOrderTotal(), 0.0, "총 주문 금액이 올바르지 않습니다.");
    }
}