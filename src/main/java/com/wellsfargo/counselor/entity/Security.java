package com.wellsfargo.counselor.entity;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Security {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long securityId;

    @ManyToOne
    @JoinColumn(name = "portfolioId")
    private Portfolio portfolio;

    @Column
    private String name;

    @Column
    private String category;

    @Column
    private double purchasePrice;

    @Column
    private String purchaseDate;

    @Column
    private int quantity;

    public Security(Long securityId, Portfolio portfolio, String name,
                    String category, double purchasePrice,
                    String purchaseDate, int quantity) {
        this.securityId = securityId;
        this.portfolio = portfolio;
        this.name = name;
        this.category = category;
        this.purchasePrice = purchasePrice;
        this.purchaseDate = purchaseDate;
        this.quantity = quantity;
    }

    public Security() {}

    public Long getSecurityId() {
        return securityId;
    }

    // getters & setters
}
