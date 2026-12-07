USE ecommerce;

INSERT INTO Customers(FIRST_NAME, LAST_NAME, PHONE, PASSWORD, EMAIL)
VALUES
('FirstNameTest', 'LastNameTest', '111-222-3333', 'pass', 'email@email.com'),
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

INSERT INTO Shipping(CUSTOMER_ID, ADDRESS_1, ADDRESS_2, CITY, PROVINCE, COUNTRY, ZIP_CODE)
VALUES
(1, '101 Maple Street', 'Apt 2A', 'San Jose', 'CA', 'USA', '95112'),
(2, '202 Oak Avenue', NULL, 'San Francisco', 'CA', 'USA', '94103'),
(3, '303 Pine Road', 'Unit 5', 'Los Angeles', 'CA', 'USA', '90012'),
(4, '404 Cedar Lane', NULL, 'San Diego', 'CA', 'USA', '92101'),
(5, '505 Birch Drive', 'Apt 301', 'Sacramento', 'CA', 'USA', '95814'),
(6, '606 Elm Street', NULL, 'Seattle', 'WA', 'USA', '98101'),
(7, '707 Willow Avenue', 'Unit 12', 'Portland', 'OR', 'USA', '97205'),
(8, '808 Ash Court', NULL, 'Las Vegas', 'NV', 'USA', '89101'),
(9, '909 Spruce Boulevard', 'Apt 4B', 'Phoenix', 'AZ', 'USA', '85004'),
(10, '110 Redwood Drive', NULL, 'Denver', 'CO', 'USA', '80203'),
(11, '211 Magnolia Lane', 'Unit 8', 'Austin', 'TX', 'USA', '78701'),
(12, '312 Cypress Road', NULL, 'Chicago', 'IL', 'USA', '60601'),
(13, '413 Poplar Street', 'Apt 7C', 'Boston', 'MA', 'USA', '02108'),
(14, '514 Walnut Avenue', NULL, 'New York', 'NY', 'USA', '10001'),
(15, '615 Sycamore Court', 'Unit 3', 'Atlanta', 'GA', 'USA', '30303'),
(16, '716 Chestnut Drive', NULL, 'Miami', 'FL', 'USA', '33130');

INSERT INTO Employee(FIRST_NAME, LAST_NAME, PASSWORD, EMAIL, SALARY)
VALUES
('FirstNameTest', 'LastNameTest', 'pass', 'email', 1000000.00),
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
('Wireless Mouse', 'NovaTech', 'Electronics',
'Wireless optical mouse with adjustable sensitivity.', 24.99),
('Mechanical Keyboard', 'KeyForge', 'Electronics',
 'Mechanical keyboard with backlit keys and a USB connection.', 79.99),
('USB-C Hub', 'ConnectPro', 'Electronics',
 'Six-port USB-C hub with HDMI and USB expansion ports.', 39.99),
('Bluetooth Speaker', 'SoundPeak', 'Electronics',
 'Portable Bluetooth speaker with a rechargeable battery.', 49.99),
('Laptop Stand', 'DeskWorks', 'Office',
 'Adjustable aluminum laptop stand for desks.', 34.99),
('Desk Organizer', 'DeskWorks', 'Office',
 'Desktop organizer with compartments for pens and supplies.', 18.50),
('LED Desk Lamp', 'BrightSpace', 'Office',
 'LED desk lamp with adjustable brightness and a flexible arm.', 29.99),
('Notebook Set', 'PaperTrail', 'Office',
 'Set of three ruled notebooks with durable covers.', 12.99),
('Stainless Steel Water Bottle', 'TrailMate', 'Outdoor',
 'Insulated 24-ounce water bottle with a leak-resistant lid.', 22.99),
('Hiking Backpack', 'TrailMate', 'Outdoor',
 'Lightweight 25-liter backpack with padded shoulder straps.', 59.99),
('Camping Lantern', 'CampGlow', 'Outdoor',
 'Battery-powered camping lantern with three brightness settings.', 27.50),
('Yoga Mat', 'FlexFit', 'Fitness',
 'Non-slip exercise mat with a carrying strap.', 25.99),
('Resistance Band Set', 'FlexFit', 'Fitness',
 'Set of five resistance bands for strength and mobility exercises.', 19.99),
('Digital Kitchen Scale', 'HomeCraft', 'Kitchen',
 'Digital food scale with gram and ounce measurements.', 16.99),
('Ceramic Mug Set', 'HomeCraft', 'Kitchen',
 'Set of four ceramic mugs suitable for hot and cold drinks.', 28.00),
('Food Storage Container Set', 'FreshKeep', 'Kitchen',
 'Set of six reusable food containers with matching lids.', 32.99);

INSERT INTO Reviews(CUSTOMER_ID, PRODUCT_ID, STAR_RATING, REVIEW)
VALUES
(1, 1, 5, 'Comfortable mouse with accurate tracking. Great for everyday use.'),
(2, 1, 3, 'Works well, but the buttons are louder than I expected.'),

(3, 2, 5, 'The keys feel excellent and the backlighting is easy to adjust.'),
(4, 2, 2, 'Too noisy for a shared office, and the keyboard feels bulky.'),

(5, 3, 4, 'Useful selection of ports. HDMI worked immediately with my monitor.'),
(6, 3, 1, 'The connection kept dropping when I plugged in multiple devices.'),

(7, 5, 4, 'Sturdy laptop stand that brings the screen to a comfortable height.'),
(8, 6, 3, 'Keeps my desk tidy, but the compartments are smaller than expected.'),
(9, 7, 5, 'Bright enough for studying, and the adjustable arm is very useful.'),

(10, 9, 4, 'Keeps water cold for hours and fits nicely in my backpack.'),
(11, 9, 2, 'The bottle is heavy, and the lid is difficult to clean.'),

(12, 10, 5, 'Comfortable straps and plenty of room for a day hike.'),
(13, 12, 3, 'Good cushioning, but it slides a little on my tile floor.'),
(14, 13, 1, 'One band tore during the first week of light use.'),
(15, 14, 4, 'Easy to read and useful for measuring ingredients.'),
(16, 15, 5, 'The mugs feel sturdy and are a good size for morning coffee.');

-- Inventory automatically created on product, must modify instead of adding entry
UPDATE Inventory
SET IN_STOCK_QUANTITY = CASE PRODUCT_ID
    WHEN 1 THEN 5
    WHEN 2 THEN 3
    WHEN 3 THEN 12
    WHEN 4 THEN 9
    WHEN 5 THEN 40
    WHEN 6 THEN 23
    WHEN 7 THEN 35
    WHEN 8 THEN 89
    WHEN 9 THEN 55
    WHEN 10 THEN 20
    WHEN 11 THEN 30
    WHEN 12 THEN 45
    WHEN 13 THEN 65
    WHEN 14 THEN 10
    WHEN 15 THEN 50
    WHEN 16 THEN 35
    ELSE IN_STOCK_QUANTITY
END
WHERE PRODUCT_ID > 0;

INSERT INTO Orders(CUSTOMER_ID, SHIPPING_ID, ORDER_DATE, TOTAL_AMOUNT, ORDER_STATUS)
VALUES
(2, 1, '2026-12-05 00:48:53', '279.95', 0),
(3, 2, '2026-12-05 00:50:58', '189.89', 0),
(4, 3, '2026-12-05 00:51:28', '19.99', 1),
(5, 4, '2026-12-05 01:07:04', '25.99', 1),
(6, 5, '2026-12-05 01:07:35', '169.90', 2),
(7, 6, '2026-12-05 02:01:02', '117.47', 2),
(8, 7, '2026-12-05 02:01:58', '29.99', 2),
(9, 8, '2026-12-05 02:02:48', '82.98', 1),
(10, 9, '2026-12-05 02:03:42', '34.99', 1),
(11, 10,'2026-12-05 02:04:18', '32.99', 0),
(12, 11, '2026-12-05 02:04:36', '79.99', 0),
(2,	1, '2026-12-05 02:05:01', '34.99', 2),
(2,	1, '2026-12-05 02:05:08', '22.99', 0),
(2,	1, '2026-12-05 02:05:13', '19.99', 0),
(2,	1, '2026-12-05 02:05:17', '39.99', 0),
(2,	1, '2026-12-05 02:20:29', '29.99', 1),
(2,	1, '2026-12-05 02:20:39', '28.00', 0);

INSERT INTO OrderDetails(ORDER_ID, PRODUCT_ID, QUANTITY, PURCHASE_PRICE)
VALUES
(1, 2, 2, '79.99'),
(1, 3, 3, '39.99'),
(2, 8, 10, '12.99'),
(2, 10, 1,'59.99'),
(3, 13, 1,'19.99'),
(4, 12, 1,'25.99'),
(5, 14, 10,'16.99'),
(6, 4, 1, '49.99'),
(6,	6, 1, '18.50'),
(6,	9, 1, '22.99'),
(6,	12, 1, '25.99'),
(7,	7, 1, '29.99'),
(8,	1, 1, '24.99'),
(8,	7, 1, '29.99'),
(8,	15, 1, '28.00'),
(9, 5, 1, '34.99'),
(10, 16, 1, '32.99'),
(11, 2, 1, '79.99'),
(12, 5, 1, '34.99'),
(13, 9, 1, '22.99'),
(14, 13, 1, '19.99'),
(15, 3, 1, '39.99'),
(16, 7, 1, '29.99'),
(17, 15, 1, '28.00');

INSERT INTO CartItems (CUSTOMER_ID, PRODUCT_ID, QUANTITY)
VALUES
(1, 1, 2),
(1, 5, 1),
(2, 2, 1),
(2, 6, 2),
(3, 3, 1),
(3, 7, 1),
(4, 4, 2),
(4, 8, 3),
(5, 5, 1),
(5, 9, 2),
(6, 6, 2),
(6, 10, 1),
(7, 7, 1),
(7, 11, 2),
(8, 8, 3),
(8, 12, 1),
(9, 9, 2),
(9, 13, 1),
(10, 10, 1),
(10, 14, 2),
(11, 11, 2),
(11, 15, 1),
(12, 12, 1),
(12, 16, 2),
(13, 13, 2),
(13, 1, 1),
(14, 14, 1),
(14, 2, 1),
(15, 15, 2),
(15, 3, 1),
(16, 16, 1),
(16, 4, 2);