package com.example.project.service;

import com.example.project.model.Log;
import jakarta.mail.MessagingException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private MimeMessage message;

    @Mock
    private MimeMessageHelper helper;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    public void setup() {
        when(mailSender.createMimeMessage()).thenReturn(message);
        when(message.createMimeMessageHelper(any(), any())).thenReturn(helper);
    }

    @Test
    public void testSendHtmlEmail_NoBcc() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, null, subject, htmlContent);

        // Assert
        assertThat(helper.getTo()).isEqualTo(to);
        assertThat(helper.getCc()).isEqualTo(cc);
        assertThat(helper.getSubject()).isEqualTo(subject);
        assertThat(helper.getText()).isEqualTo(htmlContent);
    }

    @Test
    public void testSendHtmlEmail_WithBcc() throws MessagingException {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act
        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        // Assert
        assertThat(helper.getTo()).isEqualTo(to);
        assertThat(helper.getCc()).isEqualTo(cc);
        assertThat(helper.getBcc()).isEqualTo(bcc);
        assertThat(helper.getSubject()).isEqualTo(subject);
        assertThat(helper.getText()).isEqualTo(htmlContent);
    }

    @Test
    public void testSendHtmlEmail_NullTo() {
        // Arrange
        String[] to = null;
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_NullCc() {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = null;
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_NullBcc() {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = null;
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_EmptyTo() {
        // Arrange
        String[] to = {};
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_EmptyCc() {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {};
        String[] bcc = {"bcc@example.com"};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }

    @Test
    public void testSendHtmlEmail_EmptyBcc() {
        // Arrange
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = {};
        String subject = "Test Subject";
        String htmlContent = "Test HTML Content";

        // Act and Assert
        assertThatThrownBy(() -> emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent))
                .isInstanceOf(MessagingException.class);
    }
}