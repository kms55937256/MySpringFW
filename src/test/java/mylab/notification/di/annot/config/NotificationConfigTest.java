package mylab.notification.di.annot.config;

import static org.junit.jupiter.api.Assertions.*;

import mylab.notification.di.annot.EmailNotificationService;
import mylab.notification.di.annot.NotificationManager;
import mylab.notification.di.annot.SmsNotificationService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = NotificationConfig.class)
class NotificationConfigTest {

    @Autowired
    private NotificationManager notificationManager;

    @Test
    void testNotificationManager() {
        // 1) 매니저 주입 검증
        assertNotNull(notificationManager);

        // 2) 이메일 서비스 검증
        assertNotNull(notificationManager.getEmailService());
        EmailNotificationService email =
            (EmailNotificationService) notificationManager.getEmailService();
        assertEquals("smtp.gmail.com", email.getSmtpServer());
        assertEquals(587, email.getPort());

        // 3) SMS 서비스 검증
        assertNotNull(notificationManager.getSmsService());
        SmsNotificationService sms =
            (SmsNotificationService) notificationManager.getSmsService();
        assertEquals("SKT", sms.getProvider());

        // 4) 메서드 실행 (콘솔 출력 확인)
        notificationManager.sendNotificationByEmail("테스트 이메일");
        notificationManager.sendNotificationBySms("테스트 SMS");
    }
}