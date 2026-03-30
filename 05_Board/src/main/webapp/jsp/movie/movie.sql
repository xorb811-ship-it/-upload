create table movie_test
(
    m_no    number(3) primary key,
    m_tilte varchar2(30 char)  not null,
    m_actor varchar2(30 char)  not null,
    m_img   varchar2(300 char) not null,
    m_story varchar2(500 char) not null
);
create sequence movie_test_seq;

insert into movie_test values (movie_test_seq.nextval, '컨택트','장범준','a.jpg' , '외계인 이야기~');
insert into movie_test values (movie_test_seq.nextval, '기생충', '송강호', 'parasite.jpg', '전원이 백수인 가족이 박 사장네 고액 과외 면접을 보러 가면서 시작되는 이야기');
insert into movie_test values (movie_test_seq.nextval, '인셉션', '레오나르도 디카프리오', 'inception.jpg', '타인의 꿈속에 침투해 생각을 심는 작전을 그린 SF 액션');
insert into movie_test values (movie_test_seq.nextval, '범죄도시4', '마동석', 'the_roundup.jpg', '괴물형사 마석도가 온라인 불법 도박 조직을 소탕하는 통쾌한 범죄 액션');
insert into movie_test values (movie_test_seq.nextval, '인터스텔라', '매튜 맥커너히', 'interstellar.jpg', '식량 위기에 처한 지구를 구하기 위해 우주로 떠나는 탐사대 이야기');
insert into movie_test values (movie_test_seq.nextval, '어벤져스: 엔드게임', '로버트 다우니 주니어', 'avengers.jpg', '타노스에 맞서 지구의 운명을 걸고 벌이는 어벤져스의 마지막 전쟁');
insert into movie_test values (movie_test_seq.nextval, '라라랜드', '라이언 고슬링', 'lalaland.jpg', '꿈을 향한 열정과 사랑을 노래하는 뮤지컬 로맨스 영화');
insert into movie_test values (movie_test_seq.nextval, '서울의 봄', '황정민', '1212.jpg', '1979년 12월 12일 수도 서울에서 발생한 군사반란의 긴박한 9시간');
insert into movie_test values (movie_test_seq.nextval, '조커', '호아킨 피닉스', 'joker.jpg', '고독한 광대 아서 플렉이 악의 화신 조커로 변해가는 과정을 그린 영화');
insert into movie_test values (movie_test_seq.nextval, '너의 이름은.', '카미키 류노스케', 'yourname.jpg', '꿈속에서 몸이 바뀐 소년과 소녀의 기적 같은 사랑 이야기');
insert into movie_test values (movie_test_seq.nextval, '오펜하이머', '킬리언 머피', 'oppenheimer.jpg', '세상을 구하기 위해 세상을 파괴할 위험을 감수해야 했던 천재 과학자의 이야기');

select * from movie_test;