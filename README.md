Iată un text complet și profesional pentru fișierul README.md, structurat special pentru a îndeplini cerințele academice și tehnice ale unui proiect de Senior Software Architect.

Stock and Crypto Trading System
1. Descrierea Proiectului
Acest sistem este o platforma de tranzactionare simulata care permite gestionarea activelor de tip Stock (Actiuni) si Crypto. Sistemul respecta un set de reguli stricte de functionare (ROF), cum ar fi orarul de tranzactionare diferentiat si penalizari pentru strategiile de tip Day Trading.

2. Arhitectura si Design Patterns
Proiectul a fost conceput folosind principiile SOLID si mai multe Design Patterns pentru a asigura extensibilitatea si decuplarea componentelor.

Singleton Pattern
Locatie: core.MarketManager

Motivatie: Avem nevoie de o singura sursa de adevar pentru preturile activelor si starea pietei. Singleton asigura ca toate modulele (Trading, Notificari, Strategii) acceseaza aceleasi date in timp real, evitand inconsistentele.

Factory Method Pattern
Locatie: factory.AssetFactory

Motivatie: Centralizeaza logica de instantiere a activelor. In functie de tipul specificat ("STOCK" sau "CRYPTO"), Factory-ul creeaza obiectul corect si ii atribuie regulile specifice de tranzactionare (ex: orar L-V pentru actiuni vs 24/7 pentru crypto).

Strategy Pattern
Locatie: Interfata strategy.TradingStrategy si implementarile DayTradingStrategy, LongTermStrategy, AutoTradingStrategy.

Motivatie: Permite schimbarea algoritmului de tranzactionare la runtime.

Day Trading: Aplica o penalizare de 5% (overnight/intraday fee).

Long Term: Tranzactie standard fara taxe.

Auto-Trading: Executie conditionata de pret (Above/Below).

Observer Pattern
Locatie: Interfetele observer.Subject, observer.Observer si clasa model.User.

Motivatie: Implementeaza sistemul de notificari si Watchlist. Cand pretul unui asset se schimba in MarketManager, toti utilizatorii "abonati" la acel asset sunt notificati automat, fara ca piata sa cunoasca detaliile interne ale utilizatorilor.

3. Structura Pachetelor (src)
core: Contine motorul pietei (MarketManager).

model: Defineste entitatile de baza: Asset, Stock, Crypto, User, Transaction.

factory: Responsabil pentru crearea obiectelor de tip Asset.

observer: Contine infrastructura pentru sistemul de notificari live.

strategy: Contine diferitele moduri in care se pot executa tranzactiile.

Main.java: Interfata CLI (Command Line Interface) pentru interactiunea cu utilizatorul.

4. Regulament de Organizare si Functionare (ROF) Implementat
Orar Stocks: Tranzactionarea este permisa doar de Luni pana Vineri, intre orele 09:00 si 18:00.

Orar Crypto: Tranzactionare disponibila 24/7.

Penalizari: Orice tranzactie marcata ca "Day Trade" atrage o taxa automata de 5% din valoarea tranzactiei.

Auto-Execution: Sistemul permite setarea de praguri de pret pentru cumparare/vanzare automata, declansate imediat ce pretul pietei atinge pragul setat.