Spring SSO Multiapp Demo
=======================

This archive contains two Spring Boot Maven projects:

  1. appA-login-portal (port 8080) - Login portal that issues SSO tokens
  2. appB-client-app  (port 8081) - Client app that auto-login via SSO token

Databases (PostgreSQL)
----------------------
Create the two databases and run the SQL scripts if you want to pre-seed:

  psql -U postgres -c "CREATE DATABASE login_db;"
  psql -U postgres -c "CREATE DATABASE audit_info;"
  psql -U postgres -d login_db -U postgres -f appA-login-portal/src/main/resources/db/schema-postgres.sql
  psql -U postgres -d audit_info -U postgres -f appB-client-app/src/main/resources/db/schema-postgres.sql

Default DB credentials are in application.properties (username=postgres, password=1234_ssoPortal).

Embedded Redis
--------------
Both apps include EmbeddedRedisConfig which will start an in-memory Redis on port 6379 at application startup.
If you prefer to use real Redis, run:

  docker-compose up -d

in the root folder (docker-compose.yml is included).

Import into Eclipse
-------------------
Import as Existing Maven Projects:
  File -> Import -> Existing Maven Projects -> select the folder 'spring-sso-multiapp'

Run
---
From Eclipse: Run As -> Spring Boot App (for each project)
Or via CLI:
  mvn -pl appA-login-portal spring-boot:run
  mvn -pl appB-client-app spring-boot:run

Test flow
---------
1. Start both apps.
2. POST login to App A:
   curl -v -X POST http://localhost:8080/auth/login -d "username=alice" -d "password=password123"
   (This returns a Set-Cookie header SSO-TOKEN)
3. Visit App B:
   curl -v http://localhost:8081/home --cookie "SSO-TOKEN=<token-from-set-cookie>"

