-- tạo database
create database JOB;
go

use JOB;
go



delete from company
-- bảng người dùng
create table users (
    user_id int identity(1,1) primary key,
    img varbinary(max),
    fullname nvarchar(100) not null,
    email nvarchar(100) not null unique,
    password nvarchar(255) not null,
    phone nvarchar(20),
    role varchar(20),
    created_at datetime default getdate(),
    is_active bit default 1
);
go
-- bảng công ty (employer)
create table company (
    company_id int identity(1,1) primary key,
    user_id int not null foreign key references users(user_id),
    company_name nvarchar(150) not null,
    img varbinary(max),
    address nvarchar(255),
    website nvarchar(150),
    description nvarchar(max)
);
go

-- bảng ứng viên (candidate)
create table candidates (
    candidate_id int identity(1,1) primary key,
    user_id int not null foreign key references users(user_id),
    date_of_birth date,
    address nvarchar(255),
    resume_url nvarchar(255),  -- file CV
    experience nvarchar(max)
);
go

-- bảng danh mục công việc
create table job_categories (
    category_id int identity(1,1) primary key,
    category_name nvarchar(100) not null unique
);
go

-- bảng công việc (job)
create table jobs (
    job_id int identity(1,1) primary key,
    employer_id int not null foreign key references company(company_id),
    category_id int not null foreign key references job_categories(category_id),
    title nvarchar(150) not null,
    description nvarchar(max),
    requirements nvarchar(max),
    location nvarchar(255),
    salary_range nvarchar(50),
    job_type nvarchar(50) check (job_type in ('Full-time', 'Part-time', 'Internship', 'Remote')),
    status nvarchar(20) default 'Open' check (status in ('Open', 'Closed')),
    created_at datetime default getdate(),
    deadline date,
    is_active bit default 1
);
go

-- bảng ứng tuyển (application)
create table applications (
    application_id int identity(1,1) primary key,
    job_id int not null foreign key references jobs(job_id),
    candidate_id int not null foreign key references candidates(candidate_id),
    applied_at datetime default getdate(),
    status nvarchar(50) default 'Pending' check (status in ('Pending', 'Reviewed', 'Accepted', 'Rejected')),
    cover_letter nvarchar(max)
);
go

