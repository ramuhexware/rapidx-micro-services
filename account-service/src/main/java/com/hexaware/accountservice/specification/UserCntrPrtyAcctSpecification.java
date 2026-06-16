package com.hexaware.accountservice.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.hexaware.accountservice.entity.UserCntrPrtyAcct;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;

public class UserCntrPrtyAcctSpecification {

    private UserCntrPrtyAcctSpecification() {
    }

    public static Specification<UserCntrPrtyAcct> filterBy(
            Integer idOrgtn,
            String roleStatus,
            String liOfBus,
            String accountName
    ) {
        return (root, query, cb) -> {
            query.distinct(true);

            List<Predicate> predicates = new ArrayList<>();

            if (idOrgtn != null) {
                predicates.add(cb.equal(root.get("idOrgtn"), idOrgtn));
            }

            if (roleStatus != null && !roleStatus.isBlank()) {
                predicates.add(
                        cb.equal(
                                cb.lower(root.get("ucsCntPrtyAcctRoleSts")),
                                roleStatus.toLowerCase()
                        )
                );
            }

            if (accountName != null && !accountName.isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("nameCntprtyAcct")),
                                "%" + accountName.toLowerCase() + "%"
                        )
                );
            }

            if (liOfBus != null && !liOfBus.isBlank()) {
                Join<Object, Object> roleAssnJoin = root.join("ucsCntPrtyAcctRoleAssn", JoinType.LEFT);
                Join<Object, Object> lobJoin = roleAssnJoin.join("uCSliofBusCd", JoinType.LEFT);

                predicates.add(
                        cb.equal(
                                cb.lower(lobJoin.get("liOfBus")),
                                liOfBus.toLowerCase()
                        )
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}