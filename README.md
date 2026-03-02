# Understanding the N+1 Problem in Databases

## Overview
The **N+1 problem** is a common performance issue that occurs when fetching related data from a database using an ORM (Object-Relational Mapper) such as Hibernate.  
It happens when:
- You run **1 query** to fetch a list of parent entities.
- Then, for each parent entity, you run **N additional queries** to fetch its related child entities.

This results in **N+1 queries total**, which can quickly become inefficient as the dataset grows.

---

## Example Scenario
Imagine you have:
- **5 Departments**
- Each department has **20 Students**
- Each student has **5 Courses**

### What We Need to Fetch
- All departments
- All students in each department
- All courses for each student

### How the N+1 Problem Appears
1. **Query 1** → Fetch all departments.
2. **Queries 2–6 (5 total)** → Fetch students for each department.
3. **Queries 7–106 (100 total)** → Fetch courses for each student.

**Total = 106 queries** just to get 5 departments, 100 students, and 500 courses.

---

## Why It’s a Problem
- **Performance hit**: Too many queries cause multiple round trips to the database.
- **Scalability issue**: As the number of entities grows, the number of queries grows linearly.
- **Hidden cost**: ORMs often default to lazy loading, so this problem may not be obvious until performance degrades in production.

---

## Goal
The goal is to **limit the number of queries** needed to fetch all the required data.  
Instead of running one query per entity, I aim to:
- Fetch related data in **fewer, more efficient queries** (ideally 1–2).
- To reduce query count, I utilized DTO projections which allow you to select only the required columns to create a DTO immediately

---
