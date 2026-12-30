DROP TABLE IF EXISTS TICKET;
CREATE TABLE TICKET (
    TICKET_ID INT GENERATED ALWAYS AS IDENTITY PRIMARY KEY ,
    TICKET_SUMMARY VARCHAR(100),
    TICKET_DESCRIPTION VARCHAR(1000),
    TICKET_STATUS VARCHAR(50)
);

INSERT INTO TICKET (TICKET_SUMMARY, TICKET_DESCRIPTION, TICKET_STATUS) 
  VALUES('Standard Transaction report not generated', 'Step 1: Login with userid and password Step 2: From Main Menu Click Reports -> Standard Transaction Report Step 3: Enter the filter criteria Step 4: Click on Submit Expected Result : The Report should be generated Actual Result: Nothing happens.', 'NEW');

INSERT INTO TICKET (TICKET_SUMMARY, TICKET_DESCRIPTION, TICKET_STATUS) 
  VALUES('Cancel button on main screen not performing any action', 'SDS Home Page : Step 1. Enter the userid and password\n Step2: Click on Reports and fill the input criteria \n Step 3: Click Cancel \n Step4: Expected: to go back to home screen but remain on Reports screen', 'ASSIGNED')

