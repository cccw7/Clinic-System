drop database if exists clinic_db;
create database clinic_db default charset  utf8mb4 collate utf8mb4_general_ci;
use clinic_db;
create table dept(
    dept_id int primary key auto_increment,
    dept_name varchar(50) not null unique ,
    location varchar(100)
)engine =InnoDB;
create table doctor(
    doctor_id int primary key  auto_increment,
    doctor_name varchar(50) not null,
    title varchar(30),
    dept_id int not null,
    constraint fk_doctor_dept foreign key (dept_id)
        references dept(dept_id) on delete restrict on update cascade
)engine =InnoDB;
create table patient(
    patient_id int primary key auto_increment,
    patient_name varchar(50) not null,
    gender enum('男','女','其他') not null,
    phone varchar(20) not null unique ,
    birth_date DATE
)engine=InnoDB;
create table drug(
    drug_id int primary key auto_increment,
    drug_name varchar(100) not null,
    spec varchar(50) not null,
    unit varchar(20) not null,
    price decimal(10,2) not null check(price>=0)
)engine=InnoDB;
create table registration(
    reg_id int primary key auto_increment,
    patient_id int not null ,
    doctor_id int not null ,
    reg_time datetime not null default current_timestamp,
    status enum('待就诊','已就诊','已取消') not null default '待就诊',
    fee decimal(8,2) not null default 0.00 check ( fee>=0 ),
    constraint fk_reg_patient foreign key (patient_id)
        references patient(patient_id) on delete restrict on update cascade ,
    constraint fk_reg_doctor foreign key (doctor_id)
        references doctor(doctor_id) on delete restrict on update cascade
)engine=InnoDB;
create table prescription(
    presc_id int primary key auto_increment,
    reg_id int not null unique ,
    diagnosis varchar(200) not null ,
    presc_time datetime not null default current_timestamp,
    constraint fk_presc_reg foreign key (reg_id)
        references registration(reg_id) on delete restrict on update cascade
)engine=InnoDB;
create table prescription_item(
    item_id int primary key auto_increment,
    presc_id int not null,
    drug_id int not null,
    quantity int not null check(quantity>0),
    dosage varchar(50) not null ,
    frequency varchar(50) not null ,
    constraint fk_item_presc foreign key (presc_id)
        references prescription(presc_id) on delete restrict on update cascade,
    constraint fk_item_drug foreign key (drug_id)
        references drug(drug_id) on delete restrict on update cascade,
    constraint uk_presc_drug unique (presc_id,drug_id)
)engine=InnoDB;
insert into dept(dept_name, location) values
('内科','门诊楼1层'),('外科','门诊楼2层'),('儿科','门诊楼1层'),
('妇产科','门诊楼3层'),('眼科','门诊楼2层'),('耳鼻喉科','门诊楼2层'),
('口腔科','门诊楼3层'),('皮肤科','门诊楼2层'),('中医科','门诊楼4层'),('急诊科','急诊楼1层');
insert into doctor(doctor_name, title, dept_id) values
('张医生','主任医师',1),('李医生','副主任医师',2),('王医生','主治医师',3),
('赵医生','主任医师',4),('陈医生','主治医师',5),('刘医生','副主任医师',6),
('周医生','主治医师',7),('吴医生','主任医师',8),('郑医生','主治医师',9),('孙医生','副主任医师',10);
insert into patient(patient_name, gender, phone, birth_date) values
('患者甲','男','13900000001','1990-01-01'),
('患者乙','女','13900000002','1992-02-02'),
('患者丙','男','13900000003','1988-03-03'),
('患者丁','女','13900000004','1995-04-04'),
('患者戊','男','13900000005','2000-05-05'),
('患者己','女','13900000006','1985-06-06'),
('患者庚','男','13900000007','1978-07-07'),
('患者辛','女','13900000008','1998-08-08'),
('患者壬','男','13900000009','2002-09-09'),
('患者癸','女','13900000010','1993-10-10');
insert into drug(drug_name, spec, unit, price) values
('阿莫西林胶囊','0.25g*24粒','盒',18.50),
('布洛芬片','0.2g*20片','盒',12.00),
('感冒灵颗粒','10g*9袋','盒',15.80),
('头孢克肟片','0.1g*12片','盒',32.00),
('维生素C片','100mg*100片','瓶',8.90),
('奥美拉唑肠溶胶囊','20mg*14粒','盒',26.00),
('氯雷他定片','10mg*6片','盒',14.50),
('蒙脱石散','3g*10袋','盒',21.00),
('阿奇霉素片','0.25g*6片','盒',28.80),
('复方甘草片','100片','瓶',9.50);
insert into registration(patient_id, doctor_id, reg_time, status, fee) values
(1,1,DATE_SUB(NOW(), INTERVAL 1 DAY),'已就诊',10.00),
(2,2,DATE_SUB(NOW(), INTERVAL 1 DAY),'已就诊',10.00),
(3,3,DATE_SUB(NOW(), INTERVAL 2 DAY),'已就诊',10.00),
(4,4,DATE_SUB(NOW(), INTERVAL 2 DAY),'已就诊',10.00),
(5,5,DATE_SUB(NOW(), INTERVAL 3 DAY),'已就诊',10.00),
(6,6,DATE_SUB(NOW(), INTERVAL 3 DAY),'已就诊',10.00),
(7,7,DATE_SUB(NOW(), INTERVAL 4 DAY),'已就诊',10.00),
(8,8,DATE_SUB(NOW(), INTERVAL 4 DAY),'已就诊',10.00),
(9,9,DATE_SUB(NOW(), INTERVAL 5 DAY),'已就诊',10.00),
(10,10,DATE_SUB(NOW(), INTERVAL 5 DAY),'已就诊',10.00),
(1,2,DATE_SUB(NOW(), INTERVAL 6 DAY),'已就诊',10.00),
(2,3,DATE_SUB(NOW(), INTERVAL 7 DAY),'已就诊',10.00),
(3,4,DATE_SUB(NOW(), INTERVAL 8 DAY),'已就诊',10.00),
(4,5,DATE_SUB(NOW(), INTERVAL 9 DAY),'已就诊',10.00),
(5,6,DATE_SUB(NOW(), INTERVAL 10 DAY),'已就诊',10.00),
(6,7,DATE_SUB(NOW(), INTERVAL 11 DAY),'已就诊',10.00),
(7,8,DATE_SUB(NOW(), INTERVAL 12 DAY),'已就诊',10.00),
(8,9,DATE_SUB(NOW(), INTERVAL 13 DAY),'已就诊',10.00),
(9,10,DATE_SUB(NOW(), INTERVAL 14 DAY),'已就诊',10.00),
(10,1,DATE_SUB(NOW(), INTERVAL 15 DAY),'已就诊',10.00),
(1,3,DATE_SUB(NOW(), INTERVAL 16 DAY),'待就诊',10.00),
(2,4,DATE_SUB(NOW(), INTERVAL 17 DAY),'已取消',10.00);
insert into prescription(reg_id, diagnosis,presc_time) values
(1,'上呼吸道感染',DATE_SUB(NOW(), INTERVAL 1 DAY)),
(2,'胃炎',DATE_SUB(NOW(), INTERVAL 1 DAY)),
(3,'小儿感冒',DATE_SUB(NOW(), INTERVAL 2 DAY)),
(4,'妇科炎症',DATE_SUB(NOW(), INTERVAL 2 DAY)),
(5,'结膜炎',DATE_SUB(NOW(), INTERVAL 3 DAY)),
(6,'咽炎',DATE_SUB(NOW(), INTERVAL 3 DAY)),
(7,'牙周炎',DATE_SUB(NOW(), INTERVAL 4 DAY)),
(8,'皮炎',DATE_SUB(NOW(), INTERVAL 4 DAY)),
(9,'脾胃虚弱',DATE_SUB(NOW(), INTERVAL 5 DAY)),
(10,'发热',DATE_SUB(NOW(), INTERVAL 5 DAY)),
(11,'咳嗽',DATE_SUB(NOW(), INTERVAL 6 DAY)),
(12,'腹泻',DATE_SUB(NOW(), INTERVAL 7 DAY)),
(13,'过敏',DATE_SUB(NOW(), INTERVAL 8 DAY)),
(14,'胃溃疡',DATE_SUB(NOW(), INTERVAL 9 DAY)),
(15,'扁桃体炎',DATE_SUB(NOW(), INTERVAL 10 DAY)),
(16,'皮肤感染',DATE_SUB(NOW(), INTERVAL 11 DAY)),
(17,'中耳炎',DATE_SUB(NOW(), INTERVAL 12 DAY)),
(18,'消化不良',DATE_SUB(NOW(), INTERVAL 13 DAY)),
(19,'复诊',DATE_SUB(NOW(), INTERVAL 14 DAY)),
(20,'急诊观察',DATE_SUB(NOW(), INTERVAL 15 DAY));
insert into prescription_item (presc_id, drug_id, quantity, dosage, frequency) values
(1,1,1,'每次0.5g','每日3次'),(1,3,1,'每次1袋','每日3次'),
(2,6,1,'每次20mg','每日1次'),(2,8,1,'每次3g','每日3次'),
(3,3,1,'每次半袋','每日3次'),(3,5,1,'每次1片','每日1次'),
(4,4,1,'每次0.1g','每日2次'),(4,5,1,'每次1片','每日1次'),
(5,7,1,'每次10mg','每日1次'),(5,5,1,'每次1片','每日1次'),
(6,1,1,'每次0.5g','每日3次'),(6,10,1,'每次3片','每日3次'),
(7,4,1,'每次0.1g','每日2次'),(7,10,1,'每次3片','每日3次'),
(8,7,1,'每次10mg','每日1次'),(8,5,1,'每次1片','每日1次'),
(9,6,1,'每次20mg','每日1次'),(9,5,1,'每次1片','每日1次'),
(10,2,1,'每次0.2g','必要时'),(10,3,1,'每次1袋','每日3次'),
(11,1,1,'每次0.5g','每日3次'),(11,10,1,'每次3片','每日3次'),
(12,8,1,'每次3g','每日3次'),(12,5,1,'每次1片','每日1次'),
(13,7,1,'每次10mg','每日1次'),(13,5,1,'每次1片','每日1次'),
(14,6,1,'每次20mg','每日1次'),(14,1,1,'每次0.5g','每日3次'),
(15,9,1,'每次0.25g','每日1次'),(15,3,1,'每次1袋','每日3次'),
(16,4,1,'每次0.1g','每日2次'),(16,7,1,'每次10mg','每日1次'),
(17,9,1,'每次0.25g','每日1次'),(17,2,1,'每次0.2g','必要时'),
(18,8,1,'每次3g','每日3次'),(18,6,1,'每次20mg','每日1次'),
(19,1,1,'每次0.5g','每日3次'),(19,5,1,'每次1片','每日1次'),
(20,2,1,'每次0.2g','必要时'),(20,10,1,'每次3片','每日3次');
SELECT 'dept' AS t, COUNT(*) AS c FROM dept
UNION ALL SELECT 'doctor', COUNT(*) FROM doctor
UNION ALL SELECT 'patient', COUNT(*) FROM patient
UNION ALL SELECT 'drug', COUNT(*) FROM drug
UNION ALL SELECT 'registration', COUNT(*) FROM registration
UNION ALL SELECT 'prescription', COUNT(*) FROM prescription
UNION ALL SELECT 'prescription_item', COUNT(*) FROM prescription_item;

select r.reg_id as'挂号单号',p.patient_name as '患者姓名',d.doctor_name as '医生姓名',
       dept.dept_name as '科室',r.reg_time as '挂号时间',r.status as '状态'
from registration r
join doctor d on r.doctor_id = d.doctor_id
join patient p on r.patient_id = p.patient_id
join dept on d.dept_id = dept.dept_id
order by r.reg_time desc;

select pr.presc_id as '处方号',pa.patient_name as '患者姓名',dr.drug_name as '药品名称',
       pi.quantity as '数量',pi.dosage as '用法'
from prescription_item as pi
join prescription pr on pi.presc_id = pr.presc_id
join drug dr on dr.drug_id=pi.drug_id
join registration r on pr.reg_id = r.reg_id
join patient pa on r.patient_id = pa.patient_id
order by  pr.presc_id,pi.item_id;

select de.dept_name as '科室',count(*) as '挂号人次'
from registration reg
join doctor d on reg.doctor_id = d.doctor_id
join dept  de on de.dept_id=d.dept_id
group by de.dept_name
order by 挂号人次 desc;

select d.drug_name as '药品名称',sum(pi.quantity) as '数量'
from drug d
join prescription_item pi on pi.drug_id=d.drug_id
group by d.drug_name
order by  数量 desc;

insert into patient(patient_name, gender, phone, birth_date) values
('测试人员','男','13800007777','2001-01-01');

update patient set phone='12344445555' where patient_name='测试人员';
select * from patient where patient_name='测试人员';

delete from patient where patient_name='测试人员'

##delete from patient where patient_id=1;


