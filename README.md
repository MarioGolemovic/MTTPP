[README.md](https://github.com/user-attachments/files/24946666/README.md)
# Automation Testing Framework

## Opis projekta
Ovo je projekt automatiziranog testiranja programske podrške.
Cilj projekta bio je implementirati okvir za automatsko testiranje web aplikacije koristeći Java, Selenium WebDriver i TestNG.

### Što sam radio
- Kreirao Maven projekt za upravljanje ovisnostima i build procesom.
- Implementirao Page Object Model (POM)radi modularnosti i čitljivosti koda.
- Napravio 5 testnih slučajeva za login funkcionalnost:
  1. `testValidLogin()` – provjerava ispravan login  
  2. `testInvalidPassword()` – provjerava grešku kod pogrešne lozinke  
  3. `testEmptyUsername()` – provjerava grešku kod praznog username-a  
  4. `testEmptyPassword()` – provjerava grešku kod praznog password-a  
  5. `testEmptyUsernameAndPassword()` – provjerava grešku kod praznih polja  

### Napredne tehnike
- Wait naredbe:`WebDriverWait` + `ExpectedConditions`  
- POM design pattern: LoginPage klasa s metodama za interakciju i dohvat poruka  
- WebDriverManager: automatsko preuzimanje i postavljanje ChromeDrivera  
- OOP: klase, metode, enkapsulacija logike testa  
- .gitignore: ignorira target folder, IDE fajlove, logove, driver-e  
- Reporting: TestNG generira izvještaje u `target/surefire-reports`  
- Cross-browser ready: struktura koda omogućava jednostavnu nadogradnju za Firefox/Edge  
- CI-ready: Maven + TestNG setup se lako može integrirati u CI (GitHub Actions, Jenkins)

### Kako se projekt pokreće
1. Klonirati projekt ili preuzeti ZIP.  
2. Provjeriti da imate instaliranu **Javu 25** i **Maven**.  
3. Pokrenuti terminal u root folderu projekta.  
4. Upisati:
   ```bash
   mvn test
