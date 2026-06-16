package com.hexaware.accountservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "UCS_LIOF_BUS_CD")
public class UCSliofBusCd {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_LIOF_BUS_CD")
    private Long idLiofBusCd;

    @Column(name = "LI_OF_BUS", nullable = false, length = 100)
    private String liOfBus;

    public UCSliofBusCd() {
    }

    public Long getIdLiofBusCd() {
        return idLiofBusCd;
    }

    public void setIdLiofBusCd(Long idLiofBusCd) {
        this.idLiofBusCd = idLiofBusCd;
    }

    public String getLiOfBus() {
        return liOfBus;
    }

    public void setLiOfBus(String liOfBus) {
        this.liOfBus = liOfBus;
    }
}
