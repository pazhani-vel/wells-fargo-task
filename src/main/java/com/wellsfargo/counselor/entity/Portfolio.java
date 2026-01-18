package com.wellsfargo.counselor.entity;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long portfolioId;

    @ManyToOne
    @JoinColumn(name = "clientId")
    private Client client;

    @Column
    private String creationDate;

    @OneToMany(mappedBy = "portfolio")
    private List<Security> securities;

    public Portfolio(Long portfolioId, Client client,
                     String creationDate, List<Security> securities) {
        this.portfolioId = portfolioId;
        this.client = client;
        this.creationDate = creationDate;
        this.securities = securities;
    }

    public Portfolio() {}

    public Long getPortfolioId() {
        return portfolioId;
    }

    // getters & setters
}
