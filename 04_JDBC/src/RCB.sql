-- RDB (Relational)
--테이블간의 관계를 중심으로 뭔가...


-- 강남 맥도날드 1호점 빅맥 8000원
-- 강남 맥도날드 2호점 빅맥 8000원
-- 종로3가 맥도날드 2호점 1955 9500
-- 종각 맥도날드 2호점 1955 9500원
-- 대학로 스타벅스 6000원짜리 돌체라떼
-- 역삼동 스타벅스 카페라떼 4000원
-- 역삼동 스타벅스 카페라떼1 4100
-- 역삼동 스타벅스 카페라떼2 4200
-- 역삼동 스타벅스 카페라떼3 4300
-- 역삼동 스타벅스 카페라떼4 4400
-- 역삼동 스타벅스 카페라떼5 4500
-- 역삼동 스타벅스 카페라떼6 4600
-- 역삼동 스타벅스 카페라떼 7 4700

create table menu
(
    m_no    number(3) primary key,
    m_name  varchar(20 char) not null,
    m_price number(6)        not null,
    m_place number(3)        not null

);

create table restaurant
(
    r_no    number(3) primary key,
    r_name  varchar(30 char) not null,
    r_place varchar(20 char) not null

);

create sequence menu_seq;
create sequence restaurant_seq;
create sequence human_seq;
create sequence owner_seq;



insert into menu
values (menu_seq.nextval, '돼지곱창', 10000, 1);
insert into menu
values (menu_seq.nextval, '소곱창', 15000, 1);
insert into menu
values (menu_seq.nextval, '야채곱창', 9000, 2);
insert into menu
values (menu_seq.nextval, '카페라떼', 6000, 3);
insert into menu
values (menu_seq.nextval, '아메리카노', 4000, 3);
insert into menu
values (menu_seq.nextval, '돌체라떼', 7000, 4);
insert into RESTAURANT
values (RESTAURANT_seq.nextval, '황소곱창', '종로');
insert into RESTAURANT
values (RESTAURANT_seq.nextval, '동대문곱창', '동대문');
insert into RESTAURANT
values (RESTAURANT_seq.nextval, '황소곱창', '동대문');
insert into RESTAURANT
values (RESTAURANT_seq.nextval, '스타벅스', '종로');
insert into RESTAURANT
values (RESTAURANT_seq.nextval, '스타벅스', '강남');
insert into RESTAURANT
values (500, '스타벅스', '광화문');



select *
from RESTAURANT;

select *
from menu;
insert into menu
values (menu_seq.nextval, '체리블로썸', 2000, 500);
insert into menu
values (menu_seq.nextval, '딸기스무디', 1000, 2);

--딸기스무디 동대문 곱창에 잘못넣었는데 그걸 스벅 종로점으로 수정
update menu
set m_place =4
where m_no = 8;

--체리블로썸 메뉴 삭제
delete menu
where m_no = 7;

create table human
(
    h_no    number(2) primary key,
    h_name  varchar2(20 char) not null,
    h_birth date              not null
);

create table owner
(
    o_no         number(2) primary key,
    o_ceo        number(2) not null,
    o_restaurant number(2) not null
);

insert into HUMAN
values (human_seq.nextval, '김', to_date('1980-05-05', 'YYYY-MM-DD'));
insert into HUMAN
values (human_seq.nextval, '나', to_date('1985-06-05', 'YYYY-MM-DD'));
insert into HUMAN
values (human_seq.nextval, '박', to_date('1980-07-05', 'YYYY-MM-DD'));
insert into HUMAN
values (human_seq.nextval, '이', to_date('1985-08-05', 'YYYY-MM-DD'));
insert into HUMAN
values (20, '최', to_date('1985-08-05', 'YYYY-MM-DD'));

select *
from human;

insert into owner
values (OWNER_seq.nextval, 1, 1);
insert into owner
values (OWNER_seq.nextval, 2, 2);
insert into owner
values (OWNER_seq.nextval, 3, 3);
insert into owner
values (OWNER_seq.nextval, 4, 4);
insert into owner
values (OWNER_seq.nextval, 20, 4);

--무슨의미? 이씨가 스타벅스 광화문점 주인.
insert into owner
values (OWNER_seq.nextval, 4, 500);

select *
from owner;

--내가 알고 있는 맛집의 이름, 위치(매장조회) - 이름 가나다순으로.
select r_name, r_place
from RESTAURANT
order by r_name;

--제일비싼 메뉴 정보
select *
from menu
where m_price = (select max(m_price) from menu);

--최연장자 정보
select *
from human
where h_birth = (select min(h_birth) from human);

--곱창시리즈 평균가격
select avg(m_price)
from menu
where m_name like '%곱창%';

--종로가게들 정보
select *
from RESTAURANT
where r_place like '%종로%';

--제일싼 메뉴를 파는 식당의 이름과 위치
select r_name, r_place
from RESTAURANT
where r_no = (select m_place from menu where m_price = (select min(m_price) from menu));


--동대문에서 먹을 수 있는 음식의 이름과 가격
select m_name, m_price
from menu
where m_place IN (select r_no
                  from RESTAURANT
                  where r_place = '동대문');

select *
from menu;
select *
from RESTAURANT;


--test

--곱창시리즈는 어디 지역에 가면 먹을 수 있나 ? (어느가게? 가게 이름과 장소가 궁금)
select r_name, r_place
from RESTAURANT
where r_no in (select m_place from menu where m_name like '%곱창%');

--제일싼 커피를 파는 매장의 이름, 지역
select r_name, r_place
from RESTAURANT
where r_no = (select m_place from menu where m_price = (select min(m_price) from menu where m_name like '%커피%'))

--설계 오류로 명확한 해결이 안됨.
-- 카테고리 컬럼
-- m_type : 1: 음식 2: 음료 3: 커피

------------------------------------------------
--join
--서로 다른 테이블을 연결 (관계를 명시할 것 )
select *
from menu;
select *
from RESTAURANT;

select count(*)
from menu;
select count(*)
from RESTAURANT;
select count(*)
from menu,
     RESTAURANT;

--메뉴 이름, 가격, 레스토랑 이름, 장소
select m.*, r.*
from menu m,
     RESTAURANT r;
-- where r_no = m_place

select count(*)
from menu,
     RESTAURANT
where r_no = m_place;
-- where m_place = r_no;

--스타벅스 종로지점의 메뉴 이름과 가격, 레스토랑 정보
--관계 명시 안됐을때,,
select m_name, m_price, r_no, r_name, r_place
from menu,
     RESTAURANT
where r_name = '스타벅스'
  and r_place = '종로';
--관계 명시된 버전
select m_name, m_price, r_no, r_name, r_place
from menu,
     RESTAURANT
where m_place = r_no
  and r_name = '스타벅스'
  and r_place = '종로';


select m.m_name, m.m_price, r.*
from menu m,
     RESTAURANT r
where m_place = r_no
  and r_name = '스타벅스'
  and r_place = '종로';

select m_name, m_price, r_no, r_name, r_place
from menu,
     RESTAURANT
where m_place = r_no
  and m_place = (select r_no from RESTAURANT where r_name = '스타벅스' and r_place = '종로')

--제일 젊은 사장님네 가게의 매장명, 위치, 사장님 이름, 생일, 메뉴명 , 가격
select r_name, r_place, h_name, h_birth, m_name, m_price
from RESTAURANT,
     human,
     menu,
     owner
where r_no = m_place
  and h_no = o_ceo
  and o_restaurant = r_no
  and h_birth =
      (select max(h_birth) from human);

select *
from owner;
select *
from human;
select *
from RESTAURANT;
select *
from menu;
-- 최고 연장자 아저씨네 메뉴명, 메뉴가격,,,,,ㅠ

select m_name, m_price
from menu
where m_place = (select o_restaurant
                 from owner
                 where o_ceo = (select h_no from human where h_birth = (select min(h_birth) from human)));

select m_name, m_price
from menu,human,owner
where m_place = o_restaurant and o_ceo = h_no and h_birth =(select  min(h_birth) from human);

select * from RESTAURANT;
--황소곱창 가게의 전체 메뉴명, 가격 매장 위치
    select r_name , m_name, m_price,r_place
    from menu, RESTAURANT
    where r_name = '황소곱창' and r_no = m_place;



--제일싼거 파는 매장명 위치 메뉴명 ㅡ 가격
select r_place, r_name , m_name , m_price
from RESTAURANT, menu
where r_no = m_place and m_price = (select min(m_price) from  menu);

select r.* , m.*
from RESTAURANT r, menu m ;


----------------------------------------
-- C / R UD
-- 돼지곱창 가격 인상(13000원으로 인상)
update menu set m_price = 13000 where m_name = '돼지곱창';

--제일싼 메뉴 무료이벤트 진행
update menu set m_price = 0 where m_price = (select min(m_price) from menu);

--메뉴 전체의 평균가 보다 비싼 메뉴를 10% 할인
update menu set m_price = m_price*0.9 where m_price > (select avg(m_price) from menu);

--동대문 지역 메뉴를 1000원 인상
select * from menu;

update menu set m_price = m_price + 1000 where m_place in (select r_no from RESTAURANT where r_place ='동대문');

--커피중 '라떼' 종류 가격을 500원 인상

update menu set m_price = m_price +500 where m_name like '%라떼%';

----------------------------
--CRU 중 D
select * from menu;
select  * from RESTAURANT;
--'라떼' 종류 메뉴 다 삭제
    delete menu where m_name like '%라떼%';

--강남 스벅의 메뉴 다 삭제
    delete menu where m_place = '5';
--강남 스벅 폐점
delete RESTAURANT where r_no =5;
-- 가게 이름에 곱창 들어간 매장의 메뉴를 다 삭제
delete menu where m_place in (select r_no from RESTAURANT where r_name like '%곱창%');









