-- Insert Authors
INSERT INTO author (id, name, nationality, bio, date_of_birth)
VALUES (1, 'J.K. Rowling', 'British', 'Author of Harry Potter series', '1965-07-31');

INSERT INTO author (id, name, nationality, bio, date_of_birth)
VALUES (2, 'George R.R. Martin', 'American', 'Author of A Song of Ice and Fire', '1948-09-20');

INSERT INTO author (id, name, nationality, bio, date_of_birth)
VALUES (3, 'J.R.R. Tolkien', 'British', 'Author of The Lord of the Rings', '1892-01-03');

-- Insert Books (reference authors by id)
INSERT INTO book (id, title, price, published_date, stock_quantity, description, category, author_id)
VALUES (101, 'Harry Potter and the Philosopher''s Stone', 29.99, '1997-06-26', 50, 'First book of the Harry Potter series', 'Fantasy', 1);

INSERT INTO book (id, title, price, published_date, stock_quantity, description, category, author_id)
VALUES (102, 'A Game of Thrones', 39.99, '1996-08-06', 30, 'First book of A Song of Ice and Fire series', 'Fantasy', 2);

INSERT INTO book (id, title, price, published_date, stock_quantity, description, category, author_id)
VALUES (103, 'The Fellowship of the Ring', 24.99, '1954-07-29', 20, 'First book of The Lord of the Rings trilogy', 'Fantasy', 3);

ALTER TABLE book ALTER COLUMN id RESTART WITH 104;
ALTER TABLE author ALTER COLUMN id RESTART WITH 4;
