# Hotel Reservation System

A Java-based application for managing hotel reservations. This application allows customers to find and book rooms, and provides administrative features to manage the hotel's rooms and view all reservations.

## Features

### Customer Menu
* **Find and reserve a room:** Search for available rooms based on check-in and check-out dates and make a reservation.
* **See my reservations:** View past and upcoming reservations using an email address.
* **Create an account:** Register a new customer account with an email and name.

### Admin Menu
* **See all customers:** View a list of all registered customers.
* **See all rooms:** View a list of all rooms in the hotel.
* **See all reservations:** View a list of all current reservations.
* **Add a room:** Add a new room to the hotel (specify room number, price, and room type: single/double).
* **Add test data:** Populate the system with some dummy data for testing purposes.

## Architecture

The project is structured into several packages to maintain a clean separation of concerns:

*   **`model`**: Contains the data classes such as `Customer`, `Room`, `Reservation`, and `IRoom` interface.
*   **`service`**: Contains the business logic layer with classes like `CustomerService` and `ReservationService`.
*   **`api`**: Acts as a bridge between the UI and the service layer, containing `AdminResource` and `HotelResource`.
*   **`ui`**: Contains the user interface classes handling console input and output (`MainMenu`, `AdminMenu`).

## Prerequisites

*   Java Development Kit (JDK) 8 or higher.

## How to Run

1.  Compile the Java source files.
2.  Run the main application class (usually located in the `ui` package or a dedicated `Main` class).


