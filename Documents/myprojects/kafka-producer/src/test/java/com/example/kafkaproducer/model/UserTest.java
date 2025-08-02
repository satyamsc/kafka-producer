package com.example.kafkaproducer.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    public void testUserConstructorAndGetters() {
        // Arrange
        Long id = 1L;
        String name = "John Doe";
        String email = "john.doe@example.com";
        String address = "123 Main St";
        
        // Act
        User user = new User(id, name, email, address);
        
        // Assert
        assertEquals(id, user.getId());
        assertEquals(name, user.getName());
        assertEquals(email, user.getEmail());
        assertEquals(address, user.getAddress());
    }
    
    @Test
    public void testUserSetters() {
        // Arrange
        User user = new User();
        Long id = 2L;
        String name = "Jane Smith";
        String email = "jane.smith@example.com";
        String address = "456 Oak Ave";
        
        // Act
        user.setId(id);
        user.setName(name);
        user.setEmail(email);
        user.setAddress(address);
        
        // Assert
        assertEquals(id, user.getId());
        assertEquals(name, user.getName());
        assertEquals(email, user.getEmail());
        assertEquals(address, user.getAddress());
    }
    
    @Test
    public void testEqualsAndHashCode() {
        // Arrange
        User user1 = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        User user2 = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        User user3 = new User(2L, "Jane Smith", "jane.smith@example.com", "456 Oak Ave");
        
        // Assert
        assertEquals(user1, user2);
        assertNotEquals(user1, user3);
        assertEquals(user1.hashCode(), user2.hashCode());
        assertNotEquals(user1.hashCode(), user3.hashCode());
    }
    
    @Test
    public void testToString() {
        // Arrange
        User user = new User(1L, "John Doe", "john.doe@example.com", "123 Main St");
        
        // Act
        String toString = user.toString();
        
        // Assert
        assertTrue(toString.contains("id=1"));
        assertTrue(toString.contains("name=John Doe"));
        assertTrue(toString.contains("email=john.doe@example.com"));
        assertTrue(toString.contains("address=123 Main St"));
    }
}