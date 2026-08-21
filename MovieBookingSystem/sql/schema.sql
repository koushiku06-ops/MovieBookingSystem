-- Online Movie Ticket Booking System - Database Schema
DROP DATABASE IF EXISTS movie_booking;
CREATE DATABASE movie_booking;
USE movie_booking;

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(20) DEFAULT 'USER',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE movies (
  id INT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(150) NOT NULL,
  description TEXT,
  genre VARCHAR(100),
  language VARCHAR(50),
  duration_minutes INT,
  poster_url VARCHAR(500),
  release_date DATE,
  rating DOUBLE DEFAULT 0
);

CREATE TABLE theatres (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(150) NOT NULL,
  location VARCHAR(255),
  city VARCHAR(100)
);

CREATE TABLE screens (
  id INT AUTO_INCREMENT PRIMARY KEY,
  theatre_id INT NOT NULL,
  name VARCHAR(50),
  total_seats INT,
  FOREIGN KEY (theatre_id) REFERENCES theatres(id) ON DELETE CASCADE
);

CREATE TABLE seats (
  id INT AUTO_INCREMENT PRIMARY KEY,
  screen_id INT NOT NULL,
  seat_number VARCHAR(10),
  seat_type VARCHAR(20),
  FOREIGN KEY (screen_id) REFERENCES screens(id) ON DELETE CASCADE
);

CREATE TABLE shows (
  id INT AUTO_INCREMENT PRIMARY KEY,
  movie_id INT NOT NULL,
  screen_id INT NOT NULL,
  show_date DATE,
  show_time VARCHAR(20),
  price DOUBLE,
  FOREIGN KEY (movie_id) REFERENCES movies(id) ON DELETE CASCADE,
  FOREIGN KEY (screen_id) REFERENCES screens(id) ON DELETE CASCADE
);

CREATE TABLE show_seats (
  id INT AUTO_INCREMENT PRIMARY KEY,
  show_id INT NOT NULL,
  seat_id INT NOT NULL,
  status VARCHAR(20) DEFAULT 'AVAILABLE',
  FOREIGN KEY (show_id) REFERENCES shows(id) ON DELETE CASCADE,
  FOREIGN KEY (seat_id) REFERENCES seats(id) ON DELETE CASCADE
);

CREATE TABLE bookings (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  show_id INT NOT NULL,
  total_amount DOUBLE,
  booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  status VARCHAR(20) DEFAULT 'CONFIRMED',
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  FOREIGN KEY (show_id) REFERENCES shows(id) ON DELETE CASCADE
);

CREATE TABLE booking_seats (
  id INT AUTO_INCREMENT PRIMARY KEY,
  booking_id INT NOT NULL,
  show_seat_id INT NOT NULL,
  FOREIGN KEY (booking_id) REFERENCES bookings(id) ON DELETE CASCADE,
  FOREIGN KEY (show_seat_id) REFERENCES show_seats(id) ON DELETE CASCADE
);

-- Default admin login: admin@movieapp.com / admin123
INSERT INTO users (name, email, password, role) VALUES ('Admin','admin@movieapp.com','admin123','ADMIN');

-- Sample data so the demo isn't empty
INSERT INTO movies (title, description, genre, language, duration_minutes, poster_url, release_date, rating) VALUES
('KGF Chapter 2','A rebellious son of a coolie rises to become a feared crime lord.','Action','Kannada',168,'https://via.placeholder.com/300x450?text=KGF+2','2022-04-14',8.4),
('Inception','A thief who steals corporate secrets through dream-sharing technology.','Sci-Fi','English',148,'https://via.placeholder.com/300x450?text=Inception','2010-07-16',8.8),
('3 Idiots','Two friends search for their long lost companion.','Comedy-Drama','Hindi',170,'https://via.placeholder.com/300x450?text=3+Idiots','2009-12-25',8.4);

INSERT INTO theatres (name, location, city) VALUES
('PVR Forum Mall','Koramangala','Bangalore'),
('INOX Garuda Mall','Magrath Road','Bangalore');

INSERT INTO screens (theatre_id, name, total_seats) VALUES
(1, 'Screen 1', 30),
(2, 'Screen 1', 30);
