create table login_test
(
    l_id   varchar2(30 char) primary key,
    l_pw   varchar2(30 char) not null,
    l_name varchar2(30 char) not null

);


insert into login_test values('tk1004' , 'tk1004', 'LEETAEKYU');
insert into login_test values('yesman' , 'yesman', 'YES');
select * from login_test;


select * from login_test where l_id = 'tk1004';
