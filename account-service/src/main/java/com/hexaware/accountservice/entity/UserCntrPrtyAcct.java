package com.hexaware.accountservice.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "UCS_CNTPRTY_ACCT")
public class UserCntrPrtyAcct {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CNTRYPRTY_ACCT")
    private Long idCntryprtyAcct;

    @Column(name = "NAME_CNTPRTY_ACCT", nullable = false, length = 150)
    private String nameCntprtyAcct;

    @Column(name = "ID_ORGTN", nullable = false)
    private Integer idOrgtn;

    @Column(name = "UCS_CNTPRTY_ACCT_ROLE_STS", length = 50)
    private String ucsCntPrtyAcctRoleSts;

    @OneToMany(mappedBy = "userCntrPrtyAcct", cascade = CascadeType.ALL, orphanRemoval = false, fetch = FetchType.LAZY)
    private Set<UcsCntPrtyAcctRoleAssn> ucsCntPrtyAcctRoleAssn = new HashSet<>();

    public UserCntrPrtyAcct() {
    }

    public Long getIdCntryprtyAcct() {
        return idCntryprtyAcct;
    }

    public void setIdCntryprtyAcct(Long idCntryprtyAcct) {
        this.idCntryprtyAcct = idCntryprtyAcct;
    }

    public String getNameCntprtyAcct() {
        return nameCntprtyAcct;
    }

    public void setNameCntprtyAcct(String nameCntprtyAcct) {
        this.nameCntprtyAcct = nameCntprtyAcct;
    }

    public Integer getIdOrgtn() {
        return idOrgtn;
    }

    public void setIdOrgtn(Integer idOrgtn) {
        this.idOrgtn = idOrgtn;
    }

    public String getUcsCntPrtyAcctRoleSts() {
        return ucsCntPrtyAcctRoleSts;
    }

    public void setUcsCntPrtyAcctRoleSts(String ucsCntPrtyAcctRoleSts) {
        this.ucsCntPrtyAcctRoleSts = ucsCntPrtyAcctRoleSts;
    }

    public Set<UcsCntPrtyAcctRoleAssn> getUcsCntPrtyAcctRoleAssn() {
        return ucsCntPrtyAcctRoleAssn;
    }

    public void setUcsCntPrtyAcctRoleAssn(Set<UcsCntPrtyAcctRoleAssn> ucsCntPrtyAcctRoleAssn) {
        this.ucsCntPrtyAcctRoleAssn = ucsCntPrtyAcctRoleAssn;
    }
}