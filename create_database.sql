-- Create database if it doesn't exist
-- Run this script as the postgres superuser

-- Connect to PostgreSQL and run:
-- psql -U postgres -f create_database.sql

-- Create the database (will fail if it already exists, which is fine)
SELECT 'CREATE DATABASE ptms'
WHERE NOT EXISTS (SELECT FROM pg_database WHERE datname = 'ptms')\gexec

-- Verify the database was created
\l ptms

