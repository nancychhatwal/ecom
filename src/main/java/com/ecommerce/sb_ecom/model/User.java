package com.ecommerce.sb_ecom.model;

import jakarta.persistence.*;
import java.util.*;
@Entity
@Table(name="users",uniqueConstraints =
        {
                @UniqueConstraint(columnNames = "userName"),
                @UniqueConstraint(columnNames = "email")
        }
     )
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    @Column(name="userName")
    private String userName;
    @Column(name="email")
    private String email;
    private String password;
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            fetch = FetchType.EAGER)
    @JoinTable(
            name="User_Role",
            joinColumns = @JoinColumn(name="user_Id"),
            inverseJoinColumns = @JoinColumn(name="role_Id")
    )
    private Set<Role> roles = new HashSet<>();
    @OneToMany(mappedBy = "user",cascade = {CascadeType.PERSIST,CascadeType.MERGE},orphanRemoval = true)
    private Set<Product> sellerProducts;

    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST,CascadeType.MERGE},orphanRemoval = true)
//    @JoinTable(
//            name="user_addresses",
//            joinColumns = @JoinColumn(name="userId"),
//            inverseJoinColumns = @JoinColumn(name="addressId")
//    )
    private List<Address> addresses = new ArrayList<>();
    @OneToOne(mappedBy = "user",cascade = {CascadeType.PERSIST,CascadeType.MERGE},orphanRemoval = true)
    private Cart userCart;
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", roles=" + roles +
                ", sellerProducts=" + sellerProducts +
                ", addresses=" + addresses +
                '}';
    }

    public List<Address> getAddresses() {
        return addresses;
    }

    public void setAddresses(List<Address> addresses) {
        this.addresses = addresses;
    }

    public Set<Product> getSellerProducts() {
        return sellerProducts;
    }

    public void setSellerProducts(Set<Product> sellerProducts) {
        this.sellerProducts = sellerProducts;
    }

    public User() {
    }

    public Long getUserId() {
        return userId;
    }

    public User(String userName, String email, String password) {
        this.userName = userName;
        this.email = email;
        this.password = password;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

}
