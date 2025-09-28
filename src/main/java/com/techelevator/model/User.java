package com.techelevator.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Objects;

/**
 * Model class representing an application user.
 *
 * Contains information about the user - their id, username, address information,
 * password (hashed) and authorities (user roles).
 */
public class User {

   private int id;
   private String username;
   @JsonIgnore
   private String hashedPassword;
   private String role;

   private String phoneNumber;
   private String emailAddress;
   private String shippingAddress;

   public User() { }

   public User(int id, String username, String hashedPassword, String role, String phoneNumber, String emailAddress, String shippingAddress) {
      this.id = id;
      this.username = username;
      this.hashedPassword = hashedPassword;
      this.role = role;
      this.phoneNumber = phoneNumber;
      this.emailAddress = emailAddress;
      this.shippingAddress = shippingAddress;
   }

    public User(String username, String hashedPassword, String role) {
        this(0, username, hashedPassword, role, null, null, null);
    }


    public User(String username, String hashedPassword, String role, String phoneNumber, String emailAddress, String shippingAddress) {
      this(0, username, hashedPassword, role, phoneNumber, emailAddress, shippingAddress);
   }

   public int getId() {
      return id;
   }

   public void setId(int id) {
      this.id = id;
   }

   public String getUsername() {
      return username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public String getHashedPassword() {
      return hashedPassword;
   }

   public void setHashedPassword(String hashedPassword) {
      this.hashedPassword = hashedPassword;
   }

   public String getRole() {
      return role;
   }

   public void setRole(String role) {
      this.role = role != null && !role.startsWith("ROLE_")
              ? "ROLE_" + role.toUpperCase()
              : role;
   }
    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public User(User other) {
        this.id = other.id;
        this.username = other.username;
        this.hashedPassword = other.hashedPassword;
        this.role = other.role;
        this.phoneNumber = other.phoneNumber;
        this.emailAddress = other.emailAddress;
        this.shippingAddress = other.shippingAddress;
    }


   @Override
   public boolean equals(Object o) {
      if (this == o) return true;
      if (o == null || getClass() != o.getClass()) return false;
      User user = (User) o;
      return id == user.id &&
              Objects.equals(username, user.username) &&
              Objects.equals(hashedPassword, user.hashedPassword) &&
              Objects.equals(role, user.role)&&
              Objects.equals(emailAddress, user.emailAddress) &&
              Objects.equals(phoneNumber, user.phoneNumber) &&
              Objects.equals(shippingAddress, user.shippingAddress);
   }

   @Override
   public int hashCode() {
      return Objects.hash(id, username,
              hashedPassword,
              role, emailAddress, phoneNumber, shippingAddress);
   }

   @Override
   public String toString() {
      return "User{" +
              "id=" + id +
              ", username='" + username + '\'' +
              ", hashedPassword='" + hashedPassword + '\'' +
              ", role='" + role + '\''  +
              ", emailAddress='" + emailAddress + '\'' +
              ", phoneNumber='" + phoneNumber + '\'' +
              ", shippingAddress='" + shippingAddress + '\'' +
              '}';
   }
}
