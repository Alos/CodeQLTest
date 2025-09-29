package com.example.com.fakeprojectwithissue;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@RestController
public class TestController {

    @GetMapping("/test-db")
    public String testDatabaseConnection() {
        // This is the vulnerability CodeQL will find
        String password = "super-secret-password-123";

        try {
            // The connection details don't need to be real for the test
            Connection conn = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/testdb",
                    "testuser",
                    password
            );
            return "Connection successful (this won't actually run).";
        } catch (SQLException e) {
            return "Failed to connect: " + e.getMessage();
        }
    }
}
