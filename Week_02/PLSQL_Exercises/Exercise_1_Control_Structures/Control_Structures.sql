BEGIN
    EXECUTE IMMEDIATE 'DROP TABLE Loans CASCADE CONSTRAINTS';
    EXECUTE IMMEDIATE 'DROP TABLE Customers CASCADE CONSTRAINTS';
EXCEPTION
    WHEN OTHERS THEN
        DBMS_OUTPUT.PUT_LINE('Cleanup: Tables did not exist, skipping drop.');
END;
/

CREATE TABLE Customers (
    CustomerID NUMBER PRIMARY KEY,
    Name VARCHAR2(100) NOT NULL,
    DOB DATE NOT NULL,
    Balance NUMBER NOT NULL,
    LastModified DATE DEFAULT SYSDATE,
    IsVIP VARCHAR2(5) DEFAULT 'FALSE'
);

CREATE TABLE Loans (
    LoanID NUMBER PRIMARY KEY,
    CustomerID NUMBER,
    LoanAmount NUMBER NOT NULL,
    InterestRate NUMBER NOT NULL,
    StartDate DATE NOT NULL,
    EndDate DATE NOT NULL,
    FOREIGN KEY (CustomerID) REFERENCES Customers(CustomerID)
);

INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified, IsVIP)
VALUES (1, 'John Doe', TO_DATE('1955-03-15', 'YYYY-MM-DD'), 5000, SYSDATE, 'FALSE');

INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified, IsVIP)
VALUES (2, 'Jane Smith', TO_DATE('1990-07-20', 'YYYY-MM-DD'), 12000, SYSDATE, 'FALSE');

INSERT INTO Customers (CustomerID, Name, DOB, Balance, LastModified, IsVIP)
VALUES (3, 'Robert Miller', TO_DATE('1965-05-10', 'YYYY-MM-DD'), 8000, SYSDATE, 'FALSE');

INSERT INTO Loans (LoanID, CustomerID, LoanAmount, InterestRate, StartDate, EndDate)
VALUES (1, 1, 15000, 6.5, SYSDATE - 345, SYSDATE + 20);

INSERT INTO Loans (LoanID, CustomerID, LoanAmount, InterestRate, StartDate, EndDate)
VALUES (2, 2, 50000, 7.2, SYSDATE - 180, SYSDATE + 180);

INSERT INTO Loans (LoanID, CustomerID, LoanAmount, InterestRate, StartDate, EndDate)
VALUES (3, 3, 20000, 5.8, SYSDATE - 350, SYSDATE + 15);

COMMIT;

DECLARE
    v_age NUMBER;
BEGIN
    DBMS_OUTPUT.PUT_LINE('--- Executing Scenario 1: Loan Discount for Customers > 60 ---');
    FOR rec IN (
        SELECT l.LoanID, l.InterestRate, c.Name, c.DOB
        FROM Loans l
        JOIN Customers c ON l.CustomerID = c.CustomerID
    ) LOOP
        v_age := MONTHS_BETWEEN(SYSDATE, rec.DOB) / 12;
        IF v_age > 60 THEN
            UPDATE Loans
            SET InterestRate = InterestRate - 1
            WHERE LoanID = rec.LoanID;
            DBMS_OUTPUT.PUT_LINE('Applied 1% discount to ' || rec.Name || '. New Rate: ' || (rec.InterestRate - 1) || '%');
        END IF;
    END LOOP;
    COMMIT;
END;
/

DECLARE
BEGIN
    DBMS_OUTPUT.PUT_LINE('--- Executing Scenario 2: VIP Status Update ---');
    FOR rec IN (SELECT CustomerID, Name, Balance FROM Customers) LOOP
        IF rec.Balance > 10000 THEN
            UPDATE Customers
            SET IsVIP = 'TRUE'
            WHERE CustomerID = rec.CustomerID;
            DBMS_OUTPUT.PUT_LINE('Promoted ' || rec.Name || ' (Balance: $' || rec.Balance || ') to VIP.');
        END IF;
    END LOOP;
    COMMIT;
END;
/

DECLARE
BEGIN
    DBMS_OUTPUT.PUT_LINE('--- Executing Scenario 3: Due Loan Reminders (Next 30 Days) ---');
    FOR rec IN (
        SELECT c.Name, l.LoanID, l.EndDate
        FROM Loans l
        JOIN Customers c ON l.CustomerID = c.CustomerID
        WHERE l.EndDate BETWEEN SYSDATE AND SYSDATE + 30
    ) LOOP
        DBMS_OUTPUT.PUT_LINE('REMINDER: Customer ' || rec.Name || ', your Loan (ID: ' || rec.LoanID || ') is due on ' || TO_CHAR(rec.EndDate, 'YYYY-MM-DD'));
    END LOOP;
END;
/
