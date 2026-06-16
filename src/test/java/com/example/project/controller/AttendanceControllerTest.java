package com.example.project.controller;

import com.example.project.model.AttendanceRecord;
import com.example.project.model.AttendanceSoapData;
import com.example.project.model.AttendanceReportLog;
import com.example.project.service.AttendanceService;
import com.example.project.service.EmailService;
import com.example.project.service.WeeklyAttendanceReportService;
import com.example.project.service.AttendanceReportLogService;
import com.example.project.soap.SoapClient;
import com.example.project.soap.SoapParser;
import jakarta.xml.soap.SOAPMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceControllerTest {

    @Mock
    private AttendanceService attendanceService;

    @Mock
    private SoapClient soapClient;

    @Mock
    private EmailService emailService;

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceReportLogService reportLogService;

    @InjectMocks
    private AttendanceController attendanceController;

    @BeforeEach
    public void setup() {
        when(soapClient.callSoap(any(), any())).thenReturn(SOAPMessageFactory.createMessage());
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.now());
    }

    @Test
    public void testFetchAttendance() throws Exception {
        // Arrange
        String date = LocalDate.now().toString();
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        List<AttendanceRecord> result = attendanceController.fetchAttendance(date);

        // Assert
        assertThat(result).isNotNull();
        verify(attendanceService, times(1)).processSoapData(any());
    }

    @Test
    public void testFetchAttendanceNullDate() throws Exception {
        // Arrange
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        List<AttendanceRecord> result = attendanceController.fetchAttendance(null);

        // Assert
        assertThat(result).isNotNull();
        verify(attendanceService, times(1)).processSoapData(any());
    }

    @Test
    public void testFetchAttendanceSoapCallFails() throws Exception {
        // Arrange
        when(soapClient.callSoap(any(), any())).thenThrow(new Exception("Soap call failed"));

        // Act and Assert
        assertThrows(Exception.class, () -> attendanceController.fetchAttendance(LocalDate.now().toString()));
    }

    @Test
    public void testGetAttendanceDaily() {
        // Arrange
        String date = LocalDate.now().toString();
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.getAttendance(date, "daily");

        // Assert
        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
        verify(attendanceService, times(1)).processSoapData(any());
    }

    @Test
    public void testGetAttendanceWeekly() {
        // Arrange
        String date = LocalDate.now().toString();
        when(attendanceService.processSoapData(any())).thenReturn(new ArrayList<>());

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.getAttendance(date, "weekly");

        // Assert
        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
        verify(attendanceService, times(1)).processSoapData(any());
    }

    @Test
    public void testGetAttendanceSoapCallFails() {
        // Arrange
        when(soapClient.callSoap(any(), any())).thenThrow(new Exception("Soap call failed"));

        // Act and Assert
        assertThrows(Exception.class, () -> attendanceController.getAttendance(LocalDate.now().toString(), "daily"));
    }

    @Test
    public void testSendEmail() {
        // Arrange
        EmailRequest req = new EmailRequest();
        req.to = new ArrayList<>();
        req.to.add("test@example.com");

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.sendEmail(req);

        // Assert
        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    public void testSendEmailToNull() {
        // Arrange
        EmailRequest req = new EmailRequest();
        req.to = null;

        // Act and Assert
        assertThrows(Exception.class, () -> attendanceController.sendEmail(req));
    }

    @Test
    public void testGetHistory() {
        // Arrange
        List<AttendanceReportLog> logs = new ArrayList<>();
        when(reportLogService.findAll()).thenReturn(logs);

        // Act
        ResponseEntity<List<HistoryEntry>> result = attendanceController.getHistory();

        // Assert
        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
        verify(reportLogService, times(1)).findAll();
    }
}