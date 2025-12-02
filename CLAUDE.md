# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

ZHJJ (智慧纪检2.0) is a Spring Boot microservices system for customs supervision and discipline inspection. Built with Java 21, Spring Boot 3.2.2, and Spring Cloud 2023.0.0.

## Build and Development Commands

### Build the project
```bash
mvn clean install
```

### Build specific module
```bash
mvn clean install -pl zhjj-admin -am
```

### Run a specific service
```bash
# Navigate to service directory
cd zhjj-admin
mvn spring-boot:run
```

### Skip tests during build
```bash
mvn clean install -DskipTests
```

## Architecture Overview

### Module Organization

The project uses a multi-module Maven structure with 15 main modules:

**Core Infrastructure (zhjj-common):**
- `zhjj-base`: Core response/exception handling, validators
- `zhjj-api`: Service interface definitions and DTOs
- `zhjj-rpc`: Dubbo RPC configuration and Facade pattern implementation
- `zhjj-web`: Web layer utilities, filters, global exception handling
- `zhjj-mysql`: Database layer with MyBatis Plus and ShardingSphere
- `zhjj-cache`: Redis caching abstraction
- `zhjj-clickhouse`: ClickHouse analytics database integration
- `zhjj-sa-token`: Authentication/authorization via SA-Token
- `zhjj-job`: XXL-Job scheduler integration
- `zhjj-mq`: RocketMQ message queue integration
- `zhjj-data-crypt`: Data encryption (AES/RSA)
- `zhjj-limiter`: Rate limiting and circuit breaker
- `zhjj-config`: Centralized configuration management
- `zhjj-neo4j`: Neo4j graph database support

**Business Services:**
- `zhjj-gateway`: Spring Cloud Gateway with SA-Token authentication
- `zhjj-auth`: SSO authentication service
- `zhjj-admin`: User/role/permission management
- `zhjj-oa`: Office automation and supervision
- `zhjj-customs-business`: Customs business logic
- `zhjj-smart-brain`: AI/analytics service
- `zhjj-minio`: Minio object storage file management
- `zhjj-neo4j`: Graph relationships service
- `zhjj-profile`: User profile service
- Other services: case-handling-tools, job-admin, schedule, machine, service

### Technology Stack

**Core Framework:**
- Java 21
- Spring Boot 3.2.2
- Spring Cloud 2023.0.0
- Spring Cloud Alibaba 2023.0.1.2

**RPC & Service Discovery:**
- Apache Dubbo 3.2.10 (primary inter-service communication)
- Nacos (service registry and config center)

**Data Storage:**
- MySQL 8.0 with Druid connection pool
- MyBatis Plus 3.5.5 (ORM)
- ShardingSphere 5.2.1 (database sharding)
- ClickHouse 0.8.2 (analytics/OLAP)
- Neo4j 5.15.0 (graph database)
- Redis (via SA-Token)
- Minio 8.2.1 (S3-compatible object storage)

**Message Queue:**
- RocketMQ 2.3.1 with Spring Cloud Stream

**Authentication:**
- SA-Token 1.37.0 (lightweight auth framework)
- Custom SSO integration (external SDKs in libs/)

**Job Scheduling:**
- XXL-Job 2.4.0 (distributed job scheduler)

**Key Libraries:**
- Hutool 5.8.22+ (utilities)
- MapStruct 1.6.0 (DTO mapping)
- Guava 32.1.3
- FastJSON2 2.0.42
- Lombok 1.18.30

### Service Architecture Pattern

All business services follow a layered architecture with DDD principles:

```
Controller → Facade → Domain Services → Infrastructure → Database
```

**Example Layer Flow (zhjj-admin):**

1. **API Layer** (`zhjj-api`): Define interface
   - `SysUserFacadeService` interface with method signatures
   - Request/Response DTOs in `api/request/` and `api/response/`

2. **Facade Layer**: Implement interface
   - `SysUserFacadeServiceImpl` implements the interface
   - Annotated with `@DubboService(version="1.0.0")` for RPC registration
   - Orchestrates business logic by calling domain services
   - Uses MapStruct convertors for entity-to-VO mapping
   - Returns `SingleResponse<T>`, `MultiResponse<T>`, or `PageResponse<T>`

3. **Domain Service Layer**: Business logic
   - `SysUserService`, `SysUserRoleService`, etc.
   - Database operations via MyBatis Plus
   - Domain-specific validations

4. **Infrastructure Layer**: Data access
   - MyBatis mapper interfaces in `infrastructure/mysql/mapper/`
   - Entity classes extend `BaseEntity`

### Facade Pattern and RPC

**The Facade Pattern is central to this architecture:**

- All service interfaces are defined in `zhjj-api` module
- Implementations are marked with `@DubboService(version="1.0.0")`
- `FacadeAspect` (in zhjj-rpc) intercepts all `@Facade` methods and provides:
  - Automatic parameter validation via `BeanValidator`
  - Performance metrics logging (execution time)
  - Exception handling and standardization
  - Response code/message enrichment
  - RPC context logging with remote address

**Adding a New Facade Method:**

1. Define interface in `zhjj-api` (e.g., `SomeFacadeService`)
2. Create request/response DTOs in `zhjj-api/request|response/`
3. Implement in service module (`SomeFacadeServiceImpl`)
4. Annotate with `@DubboService`
5. Inject required domain services
6. Return appropriate `BaseResponse` subclass
7. `FacadeAspect` handles validation, metrics, and error handling automatically

**RPC Call Flow:**

1. Client calls gateway endpoint (e.g., `/admin/user/list`)
2. Gateway routes to target microservice REST controller
3. Controller calls local Facade via `@Autowired`
4. Other services call Facade via Dubbo:
   - Client: `@DubboReference(version="1.0.0")` on interface
   - Nacos resolves provider addresses
   - Dubbo serializes request and invokes provider
   - Provider's `FacadeAspect` intercepts, validates, executes
   - Result wrapped in `BaseResponse` and returned

### Response Standardization

All API responses follow a standardized format:

- **BaseResponse**: Base class with `success`, `responseCode`, `responseMessage`
- **SingleResponse<T>**: Wraps single entity responses
  - Factory methods: `SingleResponse.of(data)`, `SingleResponse.fail(code, message)`
- **MultiResponse<T>**: Wraps list responses
- **PageResponse<T>**: Pagination with `currentPage`, `pageSize`, `total`, `totalPage`

All responses use `ResponseCode` enum for standardized error codes.

### Authentication & Authorization

**Multi-Layer Security:**

1. **Gateway Layer** (`zhjj-gateway`):
   - SA-Token with Spring Cloud Gateway reactive filter
   - `SaReactorFilter` performs authentication checks
   - Routes like `/auth/**` and `/warning-api/**` bypass login
   - Other routes require `StpUtil.checkLogin()`
   - Module-level authorization via dynamic role mapping

2. **Auth Service** (`zhjj-auth`):
   - Independent microservice for credential management
   - Integrates external SSO SDK (in `libs/`)
   - Manages login/logout/token validation
   - Sessions stored in Redis via SA-Token

3. **Token Propagation**:
   - `TokenFilter` in `zhjj-web` extracts tokens from HTTP headers
   - Tokens passed to Dubbo `RpcContext` for inter-service calls
   - Attached to Facade calls for audit logging

### Database Patterns

**MyBatis Plus Usage:**

- All entities extend `BaseEntity` (provides id, create_time, update_time, etc.)
- `DataObjectHandler` auto-fills metadata fields
- Use `IService` and `ServiceImpl` for standard CRUD
- Custom queries in MyBatis XML mappers under `resources/mapper/`

**Database Sharding:**

- ShardingSphere 5.2.1 handles transparent sharding
- YAML-configured sharding rules
- Configured in `zhjj-mysql` module

**Multiple Databases:**

- **MySQL**: Transactional business data
- **ClickHouse**: Analytics and time-series data
- **Neo4j**: Graph relationships (person networks, organization structures)
- **Redis**: Caching and session storage

### Special Components

**Job Scheduling (XXL-Job):**
- Distributed job scheduler
- Jobs defined in `zhjj-schedule` module
- Multiple job instances supported for horizontal scaling

**Message Queue (RocketMQ):**
- Async processing pattern
- `zhjj-machine` module uses producer/consumer pattern
- Spring Cloud Stream integration

**File Storage (Minio):**
- S3-compatible object storage
- `MinioFacadeService` for file operations
- Image compression via Thumbnailator
- File metadata in MySQL, objects in Minio

**Graph Database (Neo4j):**
- `PersonGraphFacadeService` for relationship queries
- Used for customs network analysis
- Separate from MySQL for relationship-heavy operations

**Data Encryption:**
- `CryptoUtils` in `zhjj-data-crypt` module
- AES and RSA encryption support
- Key management via `KeyProperty` configuration

### Configuration Management

- Nacos serves as both service registry and config center
- Spring Cloud Bootstrap loads Nacos configs at startup
- Local `application.yml/properties` for service-specific overrides
- Centralized config for databases, Redis, RocketMQ endpoints

### Adding a New Service

1. Create Maven module inheriting from root pom
2. Add typical dependencies: `zhjj-api`, `zhjj-web`, `zhjj-rpc`, `zhjj-mysql`
3. Define entities extending `BaseEntity`
4. Create domain service classes
5. Implement Facade with `@DubboService`
6. Create REST controllers for gateway entry points
7. Configure Nacos settings in `application.yml`

### Code Conventions

**Naming Conventions:**
- Facade interfaces: `*FacadeService`
- Facade implementations: `*FacadeServiceImpl`
- Domain services: `*Service`
- Domain service implementations: `*ServiceImpl`
- Mappers: `*Mapper`
- Entities: Plain nouns (e.g., `SysUser`, `SysRole`)
- DTOs/VOs: Use `Request`, `Response`, or `VO` suffix
- Convertors: `*Convertor` (MapStruct interfaces)

**Package Structure (per service):**
```
cn.szhg.<service-name>/
├── domain/
│   ├── entity/           # Database entities
│   ├── service/          # Domain service interfaces
│   │   └── impl/         # Domain service implementations
│   └── entity/convertor/ # MapStruct convertors
├── facade/               # Facade implementations (@DubboService)
├── infrastructure/
│   ├── mysql/mapper/     # MyBatis mappers
│   └── exception/        # Service-specific exceptions
└── controller/           # REST controllers (optional)
```

**Exception Handling:**
- Use `BizException` for business logic errors
- Use `SystemException` for system-level errors
- `FacadeAspect` automatically catches and standardizes exceptions
- All exceptions converted to appropriate `ResponseCode`

### MapStruct Convertors

Entity-to-VO mapping is handled by MapStruct:

```java
@Mapper
public interface SysUserConvertor {
    SysUserConvertor INSTANCE = Mappers.getMapper(SysUserConvertor.class);

    SysUserVO mapToVo(SysUser entity);
    List<SysUserVO> mapToVoList(List<SysUser> entities);
}
```

Usage in Facades:
```java
SysUserVO vo = SysUserConvertor.INSTANCE.mapToVo(entity);
return SingleResponse.of(vo);
```

### External Dependencies

Custom JARs in `libs/` directory:
- `config-sdk-1.0.5.2.jar`: Configuration SDK
- `h4a-sdk-1.0.5.jar`: H4A integration
- `sso-sdk-1.0.5.1.jar`: SSO integration

These are installed to local Maven repo during build.

### Key Architectural Principles

1. **Facade Pattern**: All inter-service communication goes through Dubbo-registered Facades
2. **Aspect-Driven Cross-Cutting Concerns**: `FacadeAspect` provides validation, metrics, error handling
3. **Response Standardization**: All APIs return `BaseResponse` subclasses
4. **Separation of Concerns**: Clear layering (controller → facade → domain → infrastructure)
5. **Domain-Driven Design**: Business logic in domain services, not in facades or controllers
6. **Service Independence**: Each service can be deployed and scaled independently
7. **Configuration Centralization**: Nacos for service discovery and configuration
8. **Security by Default**: Gateway-level and service-level authentication checks
