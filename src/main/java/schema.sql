CREATE TABLE IF NOT EXISTS books(
    Title Varchar(30),
    Author Varchar(30),
    ISBN Varchar(17) Primary Key,
    Book_Date Date,
    is_available boolean
)


CREATE TABLE IF NOT EXISTS member(
    full_name Varchar(30),
    MemberID int Primary Key auto_increment,
    Phone_Number Varchar(10),
    Email Varchar(30) unique
    )



CREATE TABLE IF NOT EXISTS borrow(
    borrow_id int Primary Key auto_increment,
    book_id Varchar(17),
    member_id int,
    borrow_Date Date,
    due_Date Date,
    constraint book_id_fk foreign key (book_id) references books(ISBN),
    constraint member_id_fk foreign key (member_id) references member(MemberID)
    )