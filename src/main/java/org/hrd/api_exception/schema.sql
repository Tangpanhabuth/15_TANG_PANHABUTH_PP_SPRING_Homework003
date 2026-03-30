CREATE DATABASE pp_api_validate;


CREATE TABLE venues (
    venue_id SERIAL PRIMARY KEY,
    venue_name VARCHAR(255) NOT NULL,
    location VARCHAR(255) NOT NULL
);


CREATE TABLE events (
    event_id SERIAL PRIMARY KEY,
    event_name VARCHAR(255) NOT NULL,
    event_date DATE NOT NULL,
    venue_id INT,

    CONSTRAINT fk_event_venue
        FOREIGN KEY (venue_id)
            REFERENCES venues(venue_id)
            ON DELETE SET NULL
            ON UPDATE CASCADE
);


CREATE TABLE attendees (
   attendee_id SERIAL PRIMARY KEY,
   attendee_name VARCHAR(255) NOT NULL,
   email VARCHAR(255) UNIQUE
);


CREATE TABLE event_attendee (
    attendee_id INT,
    event_id INT,

    PRIMARY KEY (attendee_id, event_id),

    CONSTRAINT fk_attendee
        FOREIGN KEY (attendee_id)
            REFERENCES attendees(attendee_id)
            ON DELETE CASCADE
            ON UPDATE CASCADE,

    CONSTRAINT fk_event
        FOREIGN KEY (event_id)
            REFERENCES events(event_id)
            ON DELETE CASCADE
            ON UPDATE CASCADE
);

-- ================>  record  <============

INSERT INTO venues (venue_name, location) VALUES
          ('Phnom Penh Convention Center', 'Phnom Penh'),
          ('Olympic Stadium Hall', 'Phnom Penh'),
          ('Siem Reap Expo Center', 'Siem Reap'),
          ('Sihanoukville Beach Resort', 'Sihanoukville'),
          ('Battambang Cultural Hall', 'Battambang');


INSERT INTO events (event_name, event_date, venue_id) VALUES
          ('Tech Conference 2026', '2026-06-10', 1),
          ('Startup Pitch Day', '2026-07-15', 2),
          ('Tourism Expo', '2026-08-20', 3),
          ('Music Festival', '2026-09-05', 4),
          ('Art Exhibition', '2026-10-12', 5);



INSERT INTO attendees (attendee_name, email) VALUES
         ('Dy Rady', 'dy@example.com'),
         ('Sok Dara', 'dara@example.com'),
         ('Chan Vicheka', 'vicheka@example.com'),
         ('Lim Sopheak', 'sopheak@example.com'),
         ('Nok Sreyneang', 'sreyneang@example.com');



INSERT INTO event_attendee (attendee_id, event_id) VALUES
       (1, 1),
       (2, 1),
       (3, 2),
       (4, 3),
       (5, 4);