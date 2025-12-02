# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a **bamboo slips academic resource database management system** built on the RuoYi framework (v3.8.5). The system is designed for managing ancient Chinese bamboo slips research data, including images, character patterns, expert information, and literature resources.

## Architecture

The project follows a **multi-module Maven structure** with Spring Boot backend and Vue.js frontend:

- **Backend**: Java 8 + Spring Boot + Spring Security + MyBatis + MySQL + Redis
- **Frontend Admin**: Vue 2.6 + Element UI (port 80/82)
- **Frontend Website**: Static HTML/CSS/JS (port 83)
- **Database**: MySQL 8.0+ (remote: 124.152.131.117:13306)
- **Cache**: Redis for session and data caching

### Key Modules

- `ruoyi-admin/` - Main application entry point and REST controllers
- `ruoyi-system/` - Business logic and domain models
- `ruoyi-framework/` - Core framework utilities and security
- `ruoyi-common/` - Shared utilities and constants
- `ruoyi-quartz/` - Scheduled task management
- `ruoyi-generator/` - Code generation tools
- `backend-ui/` - Vue.js admin interface
- `website-ui/` - Public website interface

## Development Commands

### Backend (Maven)
```bash
# Build entire project
mvn clean install

# Run application (from project root)
mvn spring-boot:run -pl ruoyi-admin

# Build for production
mvn clean package -pl ruoyi-admin
```

### Frontend Admin (Node.js)
```bash
cd backend-ui

# Install dependencies
npm install --registry=https://registry.npmmirror.com

# Development server
npm run dev

# Build for production
npm run build:prod

# Build for staging
npm run build:stage

# Lint code
npm run lint
```

### Application URLs
- Backend API: http://localhost:8080
- Admin Interface: http://localhost:80 (dev) / http://localhost:82 (prod)
- Public Website: http://localhost:83

## Core Domain Models

The system centers around these main entities:

- **BambooSlips** - Core bamboo slips data with metadata
- **BambooSlipsImage** - Image associations and metadata
- **CharacterPattern** - Character pattern recognition and classification
- **ElectronicRecordInfo** - Digital records and archives
- **ExpertInfo** - Researcher and expert information
- **LiteratureResource** - Academic literature and references

## Database Configuration

Database connection configured in `ruoyi-admin/src/main/resources/application-druid.yml`:
- Host: 124.152.131.117:13306
- Database: bamboo_slips_system
- Username: root
- Password: heyue@126.com
- Pool: Druid with optimized settings

## Key Controllers and Endpoints

### Main Business Controllers
- `BambooSlipsController` - CRUD operations for bamboo slips data
- `BambooSlipsImageController` - Image upload and management
- `CharacterPatternController` - Character pattern classification
- `ElectronicRecordInfoController` - Electronic record management
- `ExpertInfoController` - Expert information CRUD
- `LiteratureResourceController` - Literature resource management
- `IndexController` - Dashboard statistics and analytics

### Standard Controller Pattern
All controllers extend `BaseController` and follow consistent patterns:
- `list()` - Paginated data retrieval with search filters
- `add()` - Create new entities
- `edit()` - Update existing entities
- `remove()` - Delete entities (supports batch)
- `export()` - Data export functionality
- `getInfo()` - Get single entity details

## Security and Authentication

- Spring Security with JWT token authentication
- Role-based access control (RBAC)
- Token-based stateless authentication
- Permission annotations on controller methods
- Login endpoint: `/login`
- Token refresh mechanism

## File Upload Configuration

System configured for large file uploads:
- Single file limit: 50MB
- Total request limit: 500MB
- Upload path: `/uploadPath` (configurable)
- Supported formats: Images, documents, and media files

## Code Generation

The system includes a built-in code generator (`ruoyi-generator`) that can generate:
- Entity classes
- Mapper interfaces and XML files
- Service interfaces and implementations
- Controller classes
- Vue.js frontend components
- CRUD operations with validation

## Development Patterns

### Service Layer Architecture
- Interface-based design (Service + Impl)
- Transaction management with `@Transactional`
- AOP logging and exception handling
- MyBatis for database operations

### Response Format
Standardized API responses using `AjaxResult`:
```java
// Success
AjaxResult.success("操作成功", data);

// Error
AjaxResult.error("操作失败");

// Pagination with TableDataInfo
TableDataInfo dataTable = getDataTable(list);
```

### Exception Handling
Global exception handling in `GlobalExceptionHandler`:
- Business exceptions
- Validation exceptions
- System exceptions
- Custom error codes and messages

## Deployment

### Docker Deployment
```bash
# Build image
docker build -f deploy/Dockerfile -t bamboo-slips:latest .

# Run with nginx
docker run -p 80:80 -p 8080:8080 bamboo-slips:latest
```

### Production Configuration
- Multi-stage Docker build for optimization
- Nginx reverse proxy configuration
- Environment-specific configuration profiles
- Logback logging configuration

## Testing

The project currently relies on manual testing through:
- Web interface testing
- API endpoint testing
- Database direct access for validation
- No automated test framework currently configured

## Important Notes

1. **Chinese Localization**: System primarily uses Chinese language and comments
2. **Remote Database**: Uses remote MySQL server (124.152.131.117:13306)
3. **Academic Focus**: Specifically designed for bamboo slips research
4. **Multi-tenant Ready**: Built-in support for data isolation
5. **Performance Optimized**: Redis caching and database connection pooling
6. **Audit Trail**: Comprehensive logging of operations and changes