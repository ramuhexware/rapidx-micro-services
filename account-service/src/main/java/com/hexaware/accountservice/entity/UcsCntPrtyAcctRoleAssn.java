package com.hexaware.accountservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "UCS_CNTPRTY_ACCT_ROLE_ASSN")
public class UcsCntPrtyAcctRoleAssn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CNTPRTY_ACCT_ROLE_ASSN")
    private Long idCntPrtyAcctRoleAssn;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CNTRYPRTY_ACCT", nullable = false)
    private UserCntrPrtyAcct userCntrPrtyAcct;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_LIOF_BUS_CD", nullable = false)
    private UCSliofBusCd uCSliofBusCd;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CNTPRTY_ACCT_ROLE_ST_CD", nullable = false)
    private UcsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd ucsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd;

    public UcsCntPrtyAcctRoleAssn() {
    }

    public Long getIdCntPrtyAcctRoleAssn() {
        return idCntPrtyAcctRoleAssn;
    }

    public void setIdCntPrtyAcctRoleAssn(Long idCntPrtyAcctRoleAssn) {
        this.idCntPrtyAcctRoleAssn = idCntPrtyAcctRoleAssn;
    }

    public UserCntrPrtyAcct getUserCntrPrtyAcct() {
        return userCntrPrtyAcct;
    }

    public void setUserCntrPrtyAcct(UserCntrPrtyAcct userCntrPrtyAcct) {
        this.userCntrPrtyAcct = userCntrPrtyAcct;
    }

    public UCSliofBusCd getUCSliofBusCd() {
        return uCSliofBusCd;
    }

    public void setUCSliofBusCd(UCSliofBusCd uCSliofBusCd) {
        this.uCSliofBusCd = uCSliofBusCd;
    }

    public UcsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd getUcsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd() {
        return ucsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd;
    }

    public void setUcsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd(
            UcsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd ucsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd) {
        this.ucsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd = ucsCntPrtyAcctRoleStCdCntPrtyAccrRoleStCd;
    }
}
