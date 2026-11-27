# Företag behöver register

# Anställda

Måste tillhöra en avdelning

1. e-post
2. anställningsdatum
3. förnamn
4. efternamn

# Avdelning

Kan ha noll anställda

1. mängd anställda
2. namn
3. ort

# Passerkort

Högst ett passerkort per anställd behöver inte ha ett dock

1. kortnummer
2. utfärdandedatum
3. utgångsdatum
4. anställd tillhörande

# Employees TABLE

Has to be assigned to a department Does not have to have an access card

1. employee_id INT UNIQUE NOT NULL PRIMARY KEY AUTO INCREMENT
2. e-mail VARCHAR UNIQUE NOT NULL
3. firstname VARCHAR NOT NULL
4. lastname VARCHAR NOT NULL
5. dateofhiring (doh) DATE NOT NULL
6. department_id INT NOT NULL FOREIGN KEY REFERENCES Departments (department_id)

# Departments TABLE

Does not have to have an employee Needs to be created first

1. department_id INT AUTO INCREMENT PRIMARY KEY
2. department_name VARCHAR UNIQUE NOT NULL
3. location VARCHAR NOT NULL

# ACCESS_CARD TABLE

Has to be assigned to an employee

1. cardnumber INT UNIQUE NOT NULL
2. issue_date DATE NOT NULL
3. expiration_date DATE NOT NULL
4. employee_id INT NOT NULL FOREIGN KEY REFERENCES Employees (employee_id)

# Alla i sina tabeller

[DEPARTMENTS](bilder/departments.png)

[EMPLOYEES](bilder/anställda.png)

[ACCESS_CARD](bilder/passerkort.png)

# G1 Anställda med avdelning

[Medavdelning](bilder/medavdelning.png)

# G2 Avdelningar med anställda

[Alla avdelningar och deras anställda](bilder/avdelningarochanställda.png)

# G3 Java verision av databasen

[Java](bilder/Java.png)

