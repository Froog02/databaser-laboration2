# Labb 2 del 2 Normalisering

| Uthyrningsnummer | datum      | kunduppgifter                              | filmtitel   | speltid |
|------------------|------------|--------------------------------------------|-------------|---------|
| 101              | 2026-11-01 | Anna Berg , anna@example.com, 070-1111111  | Stjärnresan | 119 min |
| 102              | 2026-11-02 | Erik Lind , erik@example.com , 070-2222222 | Månjakten   | 99 min  |
| 103              | 2026-11-05 | Anna Berg , anna@example.com , 070-1111111 | Månjakten   | 99 min  |

Vi kan börja med att dela upp kunduppgifter så att det inte är flera uppgifter i samma kolumn. Då får vi nya kolumnerna
namn, email och telefon. Då ser det ut så här:

| Uthyrningsnummer | datum      | namn      | email            | telefon     | filmtitel   | speltid |
|------------------|------------|-----------|------------------|-------------|-------------|---------|
| 101              | 2026-11-01 | Anna Berg | anna@example.com | 070-1111111 | Stjärnresan | 119 min |
| 102              | 2026-11-02 | Erik Lind | erik@example.com | 070-2222222 | Månjakten   | 99 min  |
| 103              | 2026-11-05 | Anna Berg | anna@example.com | 070-1111111 | Månjakten   | 99 min  |

Vi har nu upprepad information i kunderna och filmerna så vi kan dela upp deras information i nya tabeller. Vi kan börja
med kunder som då blir så här:

| email (PK)       | namn      | telefon     |
|------------------|-----------|-------------|
| anna@example.com | Anna Berg | 070-1111111 |
| erik@example.com | Erik Lind | 070-2222222 |

Då blir uthyrnings tabellen så här:

| Uthyrningsnummer (PK) | datum      | email (FK)       | filmtitel   | speltid |
|-----------------------|------------|------------------|-------------|---------|
| 101                   | 2026-11-01 | anna@example.com | Stjärnresan | 119 min |
| 102                   | 2026-11-02 | erik@example.com | Månjakten   | 99 min  |
| 103                   | 2026-11-05 | anna@example.com | Månjakten   | 99 min  |

Nu om Anna byter namn eller telefonnummer behövs det bara ändras i kundtabellen.

Om vi nu tar filmer så kan vi göra en tabell med titel och speltid. Som då blir så här:

| Filmtitel (PK) | speltid |
|----------------|---------|
| Stjärnresan    | 119 min |
| Månjakten      | 99 min  |

Då blir nya och slutgiltiga uthyrnings tabellen så här

| uthyrningsnummer (PK) | datum      | email (FK)       | filmtitel (FK) |
|-----------------------|------------|------------------|----------------|
| 101                   | 2026-11-01 | anna@example.com | Stjärnresan    |
| 102                   | 2026-11-02 | erik@example.com | Månjakten      |
| 103                   | 2026-11-05 | anna@example.com | Månjakten      |

Nu är uthyrning tydlig med ingen onödig information och om man behöver ändra något om kunden eller filmen utanför
nyckelinformationen så gör man det bara en gång i de enskilda tabellerna.

Vi har då de nycklarna som kopplar ihop allt:

# Primära nycklar

- kunder.email (PK)
- filmer.filmtitel (PK)
- uthyrningar.uthyrningsnummer (PK)

# Främmande nycklar

- uthyrningar.email -> kunder.email (FK)
- uthyrningar.filmtitel -> filmer.filmtitel (FK)

Relationerna mellan våra tabeller går så här:

- En kund kan ha flera uthyrningar
- En film kan hyras ut flera gånger
- unika Uthyrningar gäller endast en kund och en film

