create table if not exists ucs_cntprty_acct (
    id_cntryprty_acct bigserial primary key,
    name_cntprty_acct varchar(150) not null,
    id_orgtn integer not null,
    ucs_cntprty_acct_role_sts varchar(50)
);

create table if not exists ucs_liof_bus_cd (
    id_liof_bus_cd bigserial primary key,
    li_of_bus varchar(100) not null unique
);

create table if not exists ucs_cntprty_acct_role_st_cd (
    id_cntprty_acct_role_st_cd bigserial primary key,
    cntprty_acct_role_sts varchar(50) not null unique
);

create table if not exists ucs_cntprty_acct_role_assn (
    id_cntprty_acct_role_assn bigserial primary key,
    id_cntryprty_acct bigint not null,
    id_liof_bus_cd bigint not null,
    id_cntprty_acct_role_st_cd bigint not null,
    constraint fk_role_assn_acct
        foreign key (id_cntryprty_acct)
        references ucs_cntprty_acct(id_cntryprty_acct),
    constraint fk_role_assn_lob
        foreign key (id_liof_bus_cd)
        references ucs_liof_bus_cd(id_liof_bus_cd),
    constraint fk_role_assn_role_st
        foreign key (id_cntprty_acct_role_st_cd)
        references ucs_cntprty_acct_role_st_cd(id_cntprty_acct_role_st_cd)
);