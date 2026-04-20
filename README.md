# online-edu-platform

Project scaffold created from the provided project directory document.

## Structure

- `edu-platform-backend`: Spring Boot backend
- `edu-platform-frontend`: Vue 3 frontend
- `edu-platform-judge`: judge service placeholder
- `docs`: requirement/design/api/manual docs
- `deployment`: deployment configs

## Implemented (Week 7-8 Priority)

- User authentication basics:
  - Backend login API (`/api/auth/login`)
  - Backend logout API (`/api/auth/logout`)
  - JWT generation
  - Frontend login page
  - Frontend route auth guard
  - Frontend logout action

## Quick Start

### Backend

1. `cd edu-platform-backend`
2. `mvn spring-boot:run`

### Frontend

1. `cd edu-platform-frontend`
2. `npm install`
3. `npm run dev`

### Test Accounts

- `admin / admin123`
- `student1 / 123456`
- `teacher1 / 123456`
