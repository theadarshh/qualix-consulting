# QUALIX Consulting Platform v3.0
### Professional ISO Consulting, Calibration Services & Manpower Services
### *Full-Stack Enterprise Platform — Spring Boot 3 + JWT Auth + Admin Dashboard*

---

## 🏗️ Architecture Overview

```
qualix-v3/
├── backend/                          # Spring Boot 3.2 Application
│   ├── pom.xml                       # Maven — JWT, Security, JPA, Validation
│   └── src/main/
│       ├── java/com/qualix/
│       │   ├── QualixApplication.java
│       │   ├── config/
│       │   │   ├── DataInitializer.java   # Seeds all business data on startup
│       │   │   └── WebConfig.java
│       │   ├── controller/
│       │   │   ├── admin/
│       │   │   │   ├── AdminController.java   # All admin CRUD APIs
│       │   │   │   └── AuthController.java    # JWT login endpoint
│       │   │   └── pub/
│       │   │       ├── PublicController.java  # Public read-only APIs
│       │   │       └── InquiryController.java # Contact form submission
│       │   ├── dto/request/          # Validated request bodies
│       │   ├── dto/response/         # Typed response objects
│       │   ├── entity/               # JPA entities (8 tables)
│       │   ├── exception/            # Global exception handler
│       │   ├── repository/           # Spring Data JPA repositories
│       │   ├── security/             # JWT utils + filter + Spring Security config
│       │   └── service/
│       │       ├── admin/            # Admin business logic
│       │       └── pub/              # Public data service
│       └── resources/
│           ├── application.properties       # Base config
│           ├── application-dev.properties   # H2 local dev
│           ├── application-prod.properties  # PostgreSQL production
│           └── static/
│               ├── index.html + 5 pages     # Public website
│               ├── css/style.css            # Premium design system
│               ├── js/app.js + pages/       # Frontend logic + page JS
│               ├── admin/                   # Admin dashboard (9 pages)
│               │   ├── login.html
│               │   ├── dashboard.html
│               │   ├── services.html
│               │   ├── training.html
│               │   ├── testimonials.html
│               │   ├── faqs.html
│               │   ├── inquiries.html
│               │   ├── blog.html
│               │   ├── settings.html
│               │   ├── css/admin.css
│               │   └── js/admin.js
│               ├── robots.txt
│               └── sitemap.xml
├── Dockerfile                        # Multi-stage production image
├── docker-compose.yml                # Full stack with PostgreSQL
├── render.yaml                       # Render.com blueprint
├── .env.example                      # Environment variable template
└── README.md
```

---

## ⚙️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.2.4 |
| Security | Spring Security + JWT (jjwt 0.12.5) |
| ORM | Spring Data JPA + Hibernate |
| DB (dev) | H2 In-Memory (auto-created, zero config) |
| DB (prod) | PostgreSQL 16 |
| Build | Maven 3.8+ |
| Frontend | HTML5 · CSS3 · Vanilla JS |
| Fonts | Cormorant Garamond + Sora |
| Icons | Font Awesome 6.5 |
| Deployment | Docker · Docker Compose · Render.com |

---

## 🌐 Website Pages

| Page | URL |
|---|---|
| Home | `/index.html` |
| About Us | `/about.html` |
| Services | `/services.html` |
| Training Programs | `/training.html` |
| Certifications | `/certifications.html` |
| Contact Us | `/contact.html` |

---

## 🔐 Admin Dashboard

| Page | URL |
|---|---|
| Login | `/admin/login.html` |
| Dashboard | `/admin/dashboard.html` |
| Services CRUD | `/admin/services.html` |
| Training CRUD | `/admin/training.html` |
| Testimonials CRUD | `/admin/testimonials.html` |
| FAQs CRUD | `/admin/faqs.html` |
| Inquiries (Lead Mgmt) | `/admin/inquiries.html` |
| Blog / Articles | `/admin/blog.html` |
| Site Settings | `/admin/settings.html` |

**Default Admin Credentials** (change immediately in production):
```
Email:    admin@qualixconsulting.com
Password: Qualix@Admin2025
```

---

## 🗄️ REST API Reference

### Public Endpoints (no auth required)
| Method | URL | Description |
|---|---|---|
| `GET` | `/api/v1/public/services` | All active services |
| `GET` | `/api/v1/public/services/{slug}` | Service by slug |
| `GET` | `/api/v1/public/training` | All training programs |
| `GET` | `/api/v1/public/certifications` | All certifications |
| `GET` | `/api/v1/public/testimonials` | Active testimonials |
| `GET` | `/api/v1/public/faqs` | Active FAQs |
| `GET` | `/api/v1/public/settings` | Site settings map |
| `POST` | `/api/v1/public/inquiries` | Submit contact form |
| `POST` | `/api/v1/auth/login` | Admin login → JWT |

### Admin Endpoints (Bearer JWT required)
| Method | URL | Description |
|---|---|---|
| `GET` | `/api/v1/admin/dashboard` | Dashboard stats |
| `GET/POST` | `/api/v1/admin/services` | List / Create |
| `PUT/DELETE` | `/api/v1/admin/services/{id}` | Update / Delete |
| `GET/POST` | `/api/v1/admin/training` | List / Create |
| `PUT/DELETE` | `/api/v1/admin/training/{id}` | Update / Delete |
| `GET/POST` | `/api/v1/admin/testimonials` | List / Create |
| `PUT/DELETE` | `/api/v1/admin/testimonials/{id}` | Update / Delete |
| `GET/POST` | `/api/v1/admin/faqs` | List / Create |
| `PUT/DELETE` | `/api/v1/admin/faqs/{id}` | Update / Delete |
| `GET` | `/api/v1/admin/inquiries` | Paginated + search + filter |
| `PATCH` | `/api/v1/admin/inquiries/{id}/status` | Update inquiry status |
| `DELETE` | `/api/v1/admin/inquiries/{id}` | Delete inquiry |
| `GET/POST` | `/api/v1/admin/blog` | List / Create post |
| `PUT/DELETE` | `/api/v1/admin/blog/{id}` | Update / Delete post |
| `GET` | `/api/v1/admin/settings` | All settings |
| `PUT` | `/api/v1/admin/settings/{key}` | Upsert setting |

---

## 🚀 Local Development (H2 — Zero Config)

### Prerequisites
- Java 21 JDK
- Maven 3.8+
- No database needed

```bash
# 1. Clone and navigate
git clone https://github.com/yourname/qualix-v3.git
cd qualix-v3

# 2. Run (H2 auto-created, data seeded automatically)
cd backend && mvn clean spring-boot:run

# 3. Access
# Website:    http://localhost:8080
# Admin:      http://localhost:8080/admin/login.html
# H2 Console: http://localhost:8080/h2-console
#             JDBC URL: jdbc:h2:mem:qualixdb
# API:        http://localhost:8080/api/v1/public/services
```

---

## 🐳 Docker Deployment (Production + PostgreSQL)

```bash
# 1. Copy and edit environment variables
cp .env.example .env
nano .env   # Set strong passwords and JWT secret

# 2. Build Maven JAR first
cd backend && mvn clean package -DskipTests && cd ..

# 3. Start everything
docker-compose up -d

# 4. View logs
docker-compose logs -f app

# 5. Access
# Website: http://localhost:8080
# Admin:   http://localhost:8080/admin/login.html
```

---

## ☁️ Render.com Deployment (Free Tier)

### Option A: Blueprint (One-Click)
1. Push to GitHub
2. `dashboard.render.com` → **New** → **Blueprint** → connect repo
3. Render reads `render.yaml` and deploys automatically
4. Live in ~3 minutes

### Option B: Manual Web Service
1. Push to GitHub
2. **New Web Service** → connect repo → **Runtime: Java**
3. Build command: `cd backend && mvn clean package -DskipTests -q`
4. Start command: `java -Xmx400m -jar backend/target/qualix-consulting-3.0.0.jar`
5. Add environment variables from `.env.example`

> **Note:** Free tier uses H2 by default (`SPRING_PROFILE=dev`). For PostgreSQL on Render, provision a Render PostgreSQL database, set `SPRING_PROFILE=prod` and `DATABASE_URL` from the Render DB dashboard.

---

## 🛡️ Security Notes

1. **Change default admin password immediately** on first login via Settings
2. **Set a strong JWT_SECRET** (32+ random characters) in production
3. **Use HTTPS** — Render provides free SSL automatically
4. Admin routes (`/admin/**`) and admin APIs (`/api/v1/admin/**`) require valid JWT
5. All inputs validated server-side via Bean Validation
6. Passwords BCrypt-hashed (strength 10)
7. CORS configured, SQL injection prevented by JPA, XSS mitigated by output escaping

---

## 🎨 Customisation

### Brand Colors (`css/style.css`)
```css
:root {
  --navy:       #152040;   /* Primary dark */
  --gold:       #c9922a;   /* Accent gold */
  --gold-light: #e8b84b;   /* Light gold */
}
```

### WhatsApp Number
- `js/app.js` → `WA: '919538731673'`
- `js/pages/contact.js` → WhatsApp href links
- Admin Settings page → `wa_number` key

### Admin Credentials
Set via environment variables:
```
ADMIN_EMAIL=yourname@company.com
ADMIN_PASSWORD=YourStrongPassword
```

---

## 📋 Seeded Data Summary

| Entity | Records | Notes |
|---|---|---|
| Admin User | 1 | Configurable via env vars |
| Services | 12 | ISO + Calibration + Manpower |
| Training Programs | 7 | Full catalog |
| Certifications | 6 | Major ISO standards |
| FAQs | 6 | General questions |
| Testimonials | 0 | **Empty by design** — admin adds real ones |
| Site Settings | 8 | Contact info, SEO, feature flags |

---

## 🗓️ Testimonials Policy

The testimonials section on the public website is **hidden by default** and will only appear once the admin adds real client testimonials via the admin dashboard. This prevents the site from showing placeholder or fake content.

---

*© 2025 QUALIX Consulting. All rights reserved.*
