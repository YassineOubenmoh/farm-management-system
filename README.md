Farm Management System

A Spring Boot application for managing farms, including managers, nodes, sensors, and users. This system allows monitoring and managing farm data efficiently.

🏗️ Project Structure

The project uses Spring Boot with JPA/Hibernate for database interactions.

Entities / Tables:

Table / Class	Description
DataModel	Base model for the farm system, can include common fields for entities.
Farm	Represents a farm, which can contain multiple nodes and sensors.
Manager	Represents the manager responsible for overseeing the farm.
Node	Represents a node (device or location) in the farm that can have sensors.
Sensor	Represents sensors installed on nodes to monitor environmental parameters.
User	Represents system users who can interact with farms, nodes, and sensors.
🔗 Relationships

A Manager manages one or more Farms (One-to-Many).

A Farm has multiple Nodes (One-to-Many).

Each Node has multiple Sensors (One-to-Many).

Users can interact with farms and sensors (roles/permissions can be added).

⚡ Features

CRUD operations for Farms, Managers, Nodes, Sensors, and Users.

Relationship handling between entities.

RESTful API endpoints for farm management.

H2 database for development/testing, easy to switch to MySQL/PostgreSQL.

Optional: Sensor data simulation for testing farm monitoring.

🛠️ Technology Stack

Backend: Spring Boot

Database: H2 / MySQL / PostgreSQL

ORM: Spring Data JPA / Hibernate

Build Tool: Maven

Java Version: 17+
