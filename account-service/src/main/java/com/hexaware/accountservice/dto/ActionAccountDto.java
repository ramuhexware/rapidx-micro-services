package com.hexaware.accountservice.dto;

public class ActionAccountDto {

    private Long acctId;
    private String acctName;
    private Integer orgId;

    public ActionAccountDto() {
    }

    public ActionAccountDto(Long acctId, String acctName, Integer orgId) {
        this.acctId = acctId;
        this.acctName = acctName;
        this.orgId = orgId;
    }

    public Long getAcctId() {
        return acctId;
    }

    public void setAcctId(Long acctId) {
        this.acctId = acctId;
    }

    public String getAcctName() {
        return acctName;
    }

    public void setAcctName(String acctName) {
        this.acctName = acctName;
    }

    public Integer getOrgId() {
        return orgId;
    }

    public void setOrgId(Integer orgId) {
        this.orgId = orgId;
    }

    public static ActionAccountDto createAccount(Object[] row) {
    if (row == null || row.length < 3) {
        throw new IllegalArgumentException("Invalid account row data");
    }

    Long acctId = row[0] != null ? ((Number) row[0]).longValue() : null;
    String acctName = row[1] != null ? row[1].toString() : null;
    Integer orgId = row[2] != null ? ((Number) row[2]).intValue() : null;

        return new ActionAccountDto(acctId, acctName, orgId);
    }
}