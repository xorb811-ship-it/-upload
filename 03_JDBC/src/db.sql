-- 학생테이블 
-- 이름, 나이, 주소 

create table student_db (
	s_no number(2) primary key,
	s_name varchar2(10 char) not null,
	s_age number(3) not null,
	s_addr varchar2(30 char) not null

);

create sequence student_db_seq;

-- 테스트 데이터 1~2개
insert into student_db values (student_db_seq.nextval, 'st1',10,'jongro')
insert into student_db values (student_db_seq.nextval, 'st2',20,'jongro 3ga')