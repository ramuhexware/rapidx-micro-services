package com.hexaware.accountservice.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hexaware.accountservice.dto.ActionAccountDto;
import com.hexaware.accountservice.entity.UserCntrPrtyAcct;
import com.hexaware.accountservice.service.UserCntrPrtyAcctService;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "http://localhost:4200")
public class UserCntrPrtyAcctController {

    private final UserCntrPrtyAcctService service;

    public UserCntrPrtyAcctController(UserCntrPrtyAcctService service) {
        this.service = service;
    }

    @PostMapping
    public UserCntrPrtyAcct create(@RequestBody UserCntrPrtyAcct account) {
        return service.create(account);
    }

    @GetMapping("/by-org/{orgId}")
    public Page<UserCntrPrtyAcct> findByOrg(
            @PathVariable Integer orgId,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return service.findByOrgtn(orgId, pageable);
    }

    @GetMapping("/by-org/{orgId}/by-role")
    public Page<UserCntrPrtyAcct> findByOrgAndRole(
            @PathVariable Integer orgId,
            @RequestParam String roleStatus,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return service.findByOrgtnAndRoleStatus(orgId, roleStatus, pageable);
    }

    @GetMapping("/by-org/{orgId}/by-lob")
    public Page<UserCntrPrtyAcct> findByOrgAndLob(
            @PathVariable Integer orgId,
            @RequestParam String liOfBus,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return service.findByOrgtnAndLiOfBus(orgId, liOfBus, pageable);
    }

    @GetMapping("/by-org/{orgId}/by-role-and-lob")
    public Page<UserCntrPrtyAcct> findByOrgAndRoleAndLob(
            @PathVariable Integer orgId,
            @RequestParam String roleStatus,
            @RequestParam String liOfBus,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return service.findByOrgtnRoleAndLiOfBus(orgId, roleStatus, liOfBus, pageable);
    }

    @GetMapping("/search")
    public Page<UserCntrPrtyAcct> searchAccounts(
            @RequestParam(required = false) Integer idOrgtn,
            @RequestParam(required = false) String roleStatus,
            @RequestParam(required = false) String liOfBus,
            @RequestParam(required = false) String accountName,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return service.searchAccounts(
                idOrgtn,
                roleStatus,
                liOfBus,
                accountName,
                pageable
        );
    }

    @GetMapping("/action-accounts")
    public List<ActionAccountDto> findAllActionAccounts() {
        return service.findAllActionAccounts();
    }

    @GetMapping("/action-accounts/of-org/{orgId}")
    public List<ActionAccountDto> findAllActionAccountsOfOrg(@PathVariable Integer orgId) {
        return service.findAllActionAccountsOfOrg(orgId);
    }

    @GetMapping("/health")
    public String health() {
        return "account-service is running";
    }
}