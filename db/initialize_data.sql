USE ecommerce;

INSERT INTO Customers(FIRST_NAME, LAST_NAME, PHONE, PASSWORD, EMAIL)
VALUES
('Alex', 'Morgan', '202-555-0100', 'DemoPass01!', 'alex.morgan@example.com'),
('Jordan', 'Lee', '202-555-0101', 'DemoPass02!', 'jordan.lee@example.com'),
('Taylor', 'Nguyen', '202-555-0102', 'DemoPass03!', 'taylor.nguyen@example.com'),
('Casey', 'Patel', '202-555-0103', 'DemoPass04!', 'casey.patel@example.com'),
('Riley', 'Garcia', '202-555-0104', 'DemoPass05!', 'riley.garcia@example.com'),
('Morgan', 'Chen', '202-555-0105', 'DemoPass06!', 'morgan.chen@example.com'),
('Jamie', 'Wilson', '202-555-0106', 'DemoPass07!', 'jamie.wilson@example.com'),
('Avery', 'Kim', '202-555-0107', 'DemoPass08!', 'avery.kim@example.com'),
('Cameron', 'Davis', '202-555-0108', 'DemoPass09!', 'cameron.davis@example.com'),
('Quinn', 'Lopez', '202-555-0109', 'DemoPass10!', 'quinn.lopez@example.com'),
('Parker', 'Singh', '202-555-0110', 'DemoPass11!', 'parker.singh@example.com'),
('Skyler', 'Brown', '202-555-0111', 'DemoPass12!', 'skyler.brown@example.com'),
('Reese', 'Martinez', '202-555-0112', 'DemoPass13!', 'reese.martinez@example.com'),
('Rowan', 'Thompson', '202-555-0113', 'DemoPass14!', 'rowan.thompson@example.com'),
('Emerson', 'Clark', '202-555-0114', 'DemoPass15!', 'emerson.clark@example.com'),
('Finley', 'Robinson', '202-555-0115', 'DemoPass16!', 'finley.robinson@example.com');

INSERT INTO Shipping(ADDRESS_1, ADDRESS_2, CITY, PROVINCE, COUNTRY, ZIP_CODE)
VALUES
('101 Maple Street', 'Apt 2A', 'San Jose', 'CA', 'USA', '95112'),
('202 Oak Avenue', NULL, 'San Francisco', 'CA', 'USA', '94103'),
('303 Pine Road', 'Unit 5', 'Los Angeles', 'CA', 'USA', '90012'),
('404 Cedar Lane', NULL, 'San Diego', 'CA', 'USA', '92101'),
('505 Birch Drive', 'Apt 301', 'Sacramento', 'CA', 'USA', '95814'),
('606 Elm Street', NULL, 'Seattle', 'WA', 'USA', '98101'),
('707 Willow Avenue', 'Unit 12', 'Portland', 'OR', 'USA', '97205'),
('808 Ash Court', NULL, 'Las Vegas', 'NV', 'USA', '89101'),
('909 Spruce Boulevard', 'Apt 4B', 'Phoenix', 'AZ', 'USA', '85004'),
('110 Redwood Drive', NULL, 'Denver', 'CO', 'USA', '80203'),
('211 Magnolia Lane', 'Unit 8', 'Austin', 'TX', 'USA', '78701'),
('312 Cypress Road', NULL, 'Chicago', 'IL', 'USA', '60601'),
('413 Poplar Street', 'Apt 7C', 'Boston', 'MA', 'USA', '02108'),
('514 Walnut Avenue', NULL, 'New York', 'NY', 'USA', '10001'),
('615 Sycamore Court', 'Unit 3', 'Atlanta', 'GA', 'USA', '30303'),
('716 Chestnut Drive', NULL, 'Miami', 'FL', 'USA', '33130');

INSERT INTO Employee(FIRST_NAME, LAST_NAME, PASSWORD, EMAIL, SALARY)
VALUES
('Alex', 'Morgan', 'DemoEmp01!', 'alex.morgan@example.com', 52000.00),
('Jordan', 'Lee', 'DemoEmp02!', 'jordan.lee@example.com', 58000.00),
('Taylor', 'Nguyen', 'DemoEmp03!', 'taylor.nguyen@example.com', 61500.00),
('Casey', 'Patel', 'DemoEmp04!', 'casey.patel@example.com', 55000.00),
('Riley', 'Garcia', 'DemoEmp05!', 'riley.garcia@example.com', 48000.00),
('Morgan', 'Chen', 'DemoEmp06!', 'morgan.chen@example.com', 72000.00),
('Jamie', 'Wilson', 'DemoEmp07!', 'jamie.wilson@example.com', 50500.00),
('Avery', 'Kim', 'DemoEmp08!', 'avery.kim@example.com', 68000.00),
('Cameron', 'Davis', 'DemoEmp09!', 'cameron.davis@example.com', 59000.00),
('Quinn', 'Lopez', 'DemoEmp10!', 'quinn.lopez@example.com', 46500.00),
('Parker', 'Singh', 'DemoEmp11!', 'parker.singh@example.com', 75000.00),
('Skyler', 'Brown', 'DemoEmp12!', 'skyler.brown@example.com', 53000.00),
('Reese', 'Martinez', 'DemoEmp13!', 'reese.martinez@example.com', 64000.00),
('Rowan', 'Thompson', 'DemoEmp14!', 'rowan.thompson@example.com', 57000.00),
('Emerson', 'Clark', 'DemoEmp15!', 'emerson.clark@example.com', 82000.00),
('Finley', 'Robinson', 'DemoEmp16!', 'finley.robinson@example.com', 49500.00);

INSERT INTO Products(NAME, MANF, CATEGORY, DESCRIPTION, PRICE)
VALUES
('', '', '', '', '', ''),

INSERT INTO Reviews(CUSTOMER_ID, PRODUCT_ID, STAR_RATING, REVIEW)
VALUES
('', '', '', ''),

INSERT INTO Orders(CUSTOMER_ID, SHIPPING_ID, ORDER_DATE, TOTAL_AMOUNT, ORDER_STATUS)
VALUES
('', '', '', '', '', ),

INSERT INTO OrderDetails(ORDER_ID, PRODUCT_ID, QUANTITY, PURCHASE_PRICE)
VALUES
('', '', , ),

INSERT INTO Inventory(PRODUCT_ID, IN_STOCK_QUANTITY)
VALUES
('', '', , ),