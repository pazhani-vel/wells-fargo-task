package com.wellsfargo.counselor.entity;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    @ManyToOne
    @JoinColumn(name = "advisorId")
    private Advisor advisor;

    @Column
    private String firstName;

    @Column
    private String lastName;

    @Column
    private String address;

    @Column
    private String phone;

    @Column
    private String email;

    @OneToMany(mappedBy = "client")
    private List<Portfolio> portfolios;

    public Client(Long clientId, Advisor advisor, String firstName,
                  String lastName, String address, String phone,
                  String email, List<Portfolio> portfolios) {
        this.clientId = clientId;
        this.advisor = advisor;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.phone = phone;
        this.email = email;
        this.portfolios = portfolios;
    }

    public Client() {}

    public Long getClientId() {
        return clientId;
    }

    // getters & setters
}
