create table products (
                          id number primary key,
                          name nvarchar2(30),
                          brand nvarchar2(30),
                          price number
);

create sequence product_seq start with 1 increment by 1;