package com.hexaware.accountservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "UCS_CNTPRTY_ACCT_ROLE_ST_CD")
public class UcsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CNTPRTY_ACCT_ROLE_ST_CD")
    private Long idCntPrtyAcctRoleStCd;

    @Column(name = "CNTPRTY_ACCT_ROLE_STS", nullable = false, length = 50)
    private String cntprtyAcctRoleSts;

    public UcsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd() {
    }

    public Long getIdCntPrtyAcctRoleStCd() {
        return idCntPrtyAcctRoleStCd;
    }

    public void setIdCntPrtyAcctRoleStCd(Long idCntPrtyAcctRoleStCd) {
        this.idCntPrtyAcctRoleStCd = idCntPrtyAcctRoleStCd;
    }

    public String getCntprtyAcctRoleSts() {
        return cntprtyAcctRoleSts;
    }

    public void setCntprtyAcctRoleSts(String cntprtyAcctRoleSts) {
        this.cntprtyAcctRoleSts = cntprtyAcctRoleSts;
    }
}
