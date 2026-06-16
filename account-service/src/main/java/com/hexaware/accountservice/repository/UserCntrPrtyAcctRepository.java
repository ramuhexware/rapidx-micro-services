package com.hexaware.accountservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import com.hexaware.accountservice.dto.ActionAccountDto;
import com.hexaware.accountservice.entity.UserCntrPrtyAcct;

public interface UserCntrPrtyAcctRepository extends
        PagingAndSortingRepository<UserCntrPrtyAcct, Long>,
        JpaSpecificationExecutor<UserCntrPrtyAcct> {

    <S extends UserCntrPrtyAcct> S save(S entity);

    Optional<UserCntrPrtyAcct> findById(Long id);

    Iterable<UserCntrPrtyAcct> findAll();

    Page<UserCntrPrtyAcct> findDistinctByIdOrgtn(Integer idOrgtn, Pageable pageable);

    Page<UserCntrPrtyAcct> findDistinctByIdOrgtnAndUcsCntPrtyAcctRoleSts(
            Integer idOrgtn,
            String roleStatus,
            Pageable pageable
    );

    @Query("""
        select distinct a
        from UserCntrPrtyAcct a
        join a.ucsCntPrtyAcctRoleAssn r
        join r.uCSliofBusCd l
        where a.idOrgtn = :idOrgtn
          and lower(l.liOfBus) = lower(:liOfBus)
        """)
    Page<UserCntrPrtyAcct> findByOrgAndLiOfBus(
            @Param("idOrgtn") Integer idOrgtn,
            @Param("liOfBus") String liOfBus,
            Pageable pageable
    );

    @Query("""
        select distinct a
        from UserCntrPrtyAcct a
        join a.ucsCntPrtyAcctRoleAssn r
        join r.uCSliofBusCd l
        where a.idOrgtn = :idOrgtn
          and lower(a.ucsCntPrtyAcctRoleSts) = lower(:roleStatus)
          and lower(l.liOfBus) = lower(:liOfBus)
        """)
    Page<UserCntrPrtyAcct> findByOrgAndRoleStatusAndLiOfBus(
            @Param("idOrgtn") Integer idOrgtn,
            @Param("roleStatus") String roleStatus,
            @Param("liOfBus") String liOfBus,
            Pageable pageable
    );

    @Query(
        nativeQuery = true,
        value = """
            select distinct
                acct.id_cntryprty_acct,
                acct.name_cntprty_acct,
                acct.id_orgtn
            from ucs_cntprty_acct_role_assn assn
            join ucs_cntprty_acct acct
                on acct.id_cntryprty_acct = assn.id_cntryprty_acct
            """
    )
    List<Object[]> findAllActionAccountsRaw();

    @Query(
        nativeQuery = true,
        value = """
            select distinct
                acct.id_cntryprty_acct,
                acct.name_cntprty_acct,
                acct.id_orgtn
            from ucs_cntprty_acct_role_assn assn
            join ucs_cntprty_acct acct
                on acct.id_cntryprty_acct = assn.id_cntryprty_acct
            where acct.id_orgtn = :orgId
            """
    )
    List<Object[]> findAllActionAccountsOfOrgRaw(@Param("orgId") Integer orgId);

    default List<ActionAccountDto> findAllActionAccounts() {
        return findAllActionAccountsRaw()
                .stream()
                .map(ActionAccountDto::createAccount)
                .filter(java.util.Objects::nonNull)
                .toList();
    }

    default List<ActionAccountDto> findAllActionAccountsOfOrg(Integer orgId) {
        return findAllActionAccountsOfOrgRaw(orgId)
                .stream()
                .map(ActionAccountDto::createAccount)
                .filter(java.util.Objects::nonNull)
                .toList();
    }
}