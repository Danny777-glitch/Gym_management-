# 🏋️ Gym Management System

A desktop-based Gym Management System built using **Java Swing** and **MySQL** to manage gym members, track payments, and monitor membership status.

---

## 🚀 Features

- 👤 Add, Update, Delete Members (CRUD Operations)
- 💳 Payment Management System
- 📊 Track Pending and Paid Fees
- 🧾 Automatic Receipt Generation
- 📋 View Members by Membership Type (Cardio / Strength / Premium)
- 📈 Dashboard Statistics (Total Members, Category-wise count)

---

## 🛠️ Tech Stack

- **Frontend:** Java Swing  
- **Backend:** Java  
- **Database:** MySQL  
- **Tools:** IntelliJ IDEA, Git, GitHub  

---

## 💡 Membership Plans

| Plan      | Price |
|----------|------|
| Cardio   | ₹1000 |
| Strength | ₹2500 |
| Premium  | ₹5000 |

---

## 📂 Database Tables

### Members
- member_id (Primary Key)
- name
- age
- phone
- join_date
- membership_type

### Payments
- payment_id (Primary Key)
- member_id (Foreign Key)
- amount
- payment_date
- due_date
- status (PAID / PENDING)

---


