package com.hexaware.accountservice.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.hexaware.accountservice.dto.ActionAccountDto;
import com.hexaware.accountservice.entity.UserCntrPrtyAcct;
import com.hexaware.accountservice.repository.UserCntrPrtyAcctRepository;
import com.hexaware.accountservice.specification.UserCntrPrtyAcctSpecification;

@Service
public class UserCntrPrtyAcctService {

    private final UserCntrPrtyAcctRepository repository;

    public UserCntrPrtyAcctService(UserCntrPrtyAcctRepository repository) {
        this.repository = repository;
    }

    public UserCntrPrtyAcct create(UserCntrPrtyAcct account) {
        return repository.save(account);
    }

    public Page<UserCntrPrtyAcct> findByOrgtn(Integer idOrgtn, Pageable pageable) {
        return repository.findDistinctByIdOrgtn(idOrgtn, pageable);
    }

    public Page<UserCntrPrtyAcct> findByOrgtnAndRoleStatus(
            Integer idOrgtn,
            String roleStatus,
            Pageable pageable
    ) {
        return repository.findDistinctByIdOrgtnAndUcsCntPrtyAcctRoleSts(
                idOrgtn,
                roleStatus,
                pageable
        );
    }

    public Page<UserCntrPrtyAcct> findByOrgtnAndLiOfBus(
            Integer idOrgtn,
            String liOfBus,
            Pageable pageable
    ) {
        return repository.findByOrgAndLiOfBus(
                idOrgtn,
                liOfBus,
                pageable
        );
    }

    public Page<UserCntrPrtyAcct> findByOrgtnRoleAndLiOfBus(
            Integer idOrgtn,
            String roleStatus,
            String liOfBus,
            Pageable pageable
    ) {
        return repository.findByOrgAndRoleStatusAndLiOfBus(
                idOrgtn,
                roleStatus,
                liOfBus,
                pageable
        );
    }

    public Page<UserCntrPrtyAcct> searchAccounts(
            Integer idOrgtn,
            String roleStatus,
            String liOfBus,
            String accountName,
            Pageable pageable
    ) {
        return repository.findAll(
                UserCntrPrtyAcctSpecification.filterBy(
                        idOrgtn,
                        roleStatus,
                        liOfBus,
                        accountName
                ),
                pageable
        );
    }

    public List<ActionAccountDto> findAllActionAccounts() {
        return repository.findAllActionAccounts();
    }

    public List<ActionAccountDto> findAllActionAccountsOfOrg(Integer orgId) {
        return repository.findAllActionAccountsOfOrg(orgId);
    }
}