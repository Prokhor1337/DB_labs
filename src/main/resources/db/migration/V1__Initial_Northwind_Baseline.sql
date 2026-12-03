CREATE TABLE IF NOT EXISTS categories (
    categoryid INTEGER NOT NULL PRIMARY KEY,
    categoryname VARCHAR(50) NOT NULL,
    description TEXT,
    picture BYTEA
);

CREATE TABLE IF NOT EXISTS customers (
    customerid VARCHAR(5) NOT NULL PRIMARY KEY,
    companyname VARCHAR(60) NOT NULL,
    contactname VARCHAR(50),
    contacttitle VARCHAR(50),
    address VARCHAR(100),
    city VARCHAR(30),
    region VARCHAR(30),
    postalcode VARCHAR(20),
    country VARCHAR(30),
    phone VARCHAR(30),
    fax VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS employees (
    employeeid INTEGER NOT NULL PRIMARY KEY,
    lastname VARCHAR(30) NOT NULL,
    firstname VARCHAR(30) NOT NULL,
    title VARCHAR(50),
    titleofcourtesy VARCHAR(25),
    birthdate TIMESTAMP,
    hiredate TIMESTAMP,
    address VARCHAR(100),
    city VARCHAR(30),
    region VARCHAR(30),
    postalcode VARCHAR(20),
    country VARCHAR(30),
    homephone VARCHAR(30),
    extension VARCHAR(10),
    photo BYTEA,
    notes TEXT,
    reportsto INTEGER,
    photopath VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS shippers (
    shipperid INTEGER NOT NULL PRIMARY KEY,
    companyname VARCHAR(50) NOT NULL,
    phone VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS suppliers (
    supplierid INTEGER NOT NULL PRIMARY KEY,
    companyname VARCHAR(60) NOT NULL,
    contactname VARCHAR(50),
    contacttitle VARCHAR(50),
    address VARCHAR(100),
    city VARCHAR(30),
    region VARCHAR(30),
    postalcode VARCHAR(20),
    country VARCHAR(30),
    phone VARCHAR(30),
    fax VARCHAR(30),
    homepage TEXT
);

CREATE TABLE IF NOT EXISTS products (
    productid INTEGER NOT NULL PRIMARY KEY,
    productname VARCHAR(60) NOT NULL,
    supplierid INTEGER REFERENCES suppliers(supplierid),
    categoryid INTEGER REFERENCES categories(categoryid),
    quantityperunit VARCHAR(50),
    unitprice NUMERIC(10, 2),
    unitsinstock INTEGER,
    unitsonorder INTEGER,
    reorderlevel INTEGER,
    discontinued INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS orders (
    orderid INTEGER NOT NULL PRIMARY KEY,
    customerid VARCHAR(5) REFERENCES customers(customerid),
    employeeid INTEGER REFERENCES employees(employeeid),
    orderdate TIMESTAMP,
    requireddate TIMESTAMP,
    shippeddate TIMESTAMP,
    shipvia INTEGER REFERENCES shippers(shipperid),
    freight NUMERIC(10, 2),
    shipname VARCHAR(60),
    shipaddress VARCHAR(100),
    shipcity VARCHAR(30),
    shipregion VARCHAR(30),
    shippostalcode VARCHAR(20),
    shipcountry VARCHAR(30)
);

CREATE TABLE IF NOT EXISTS order_details (
    orderid INTEGER NOT NULL REFERENCES orders(orderid),
    productid INTEGER NOT NULL REFERENCES products(productid),
    unitprice NUMERIC(10, 2) NOT NULL,
    quantity INTEGER NOT NULL,
    discount NUMERIC(4, 2) NOT NULL,
    PRIMARY KEY (orderid, productid)
);
