
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Spring Interview Preparation | 2026-27</title>

<style>
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: 'Segoe UI', Arial, sans-serif;
}

body {
    background: #f1f5f9;
    color: #1e293b;
    line-height: 1.6;
}

header {
    background: linear-gradient(135deg, #0f172a, #1d4ed8);
    color: white;
    padding: 55px 20px;
    text-align: center;
}

header h1 {
    font-size: 35px;
    margin-bottom: 12px;
}

header p {
    color: #dbeafe;
    font-size: 16px;
}

.header-tag {
    display: inline-block;
    background: #f97316;
    padding: 6px 15px;
    border-radius: 20px;
    font-size: 12px;
    font-weight: bold;
    margin-bottom: 15px;
}

nav {
    background: #172554;
    padding: 14px;
    text-align: center;
    position: sticky;
    top: 0;
    z-index: 10;
}

nav a {
    color: white;
    text-decoration: none;
    margin: 0 12px;
    font-size: 13px;
    font-weight: 600;
}

nav a:hover {
    color: #93c5fd;
}

.container {
    max-width: 1200px;
    margin: 30px auto;
    padding: 0 20px;
}

.section {
    margin-bottom: 35px;
}

.section-heading {
    margin-bottom: 20px;
}

.section-heading h2 {
    color: #1e3a8a;
    font-size: 25px;
}

.section-heading p {
    color: #64748b;
    margin-top: 5px;
}

.intro {
    background: white;
    padding: 25px;
    border-radius: 12px;
    margin-bottom: 30px;
    border-left: 5px solid #2563eb;
    box-shadow: 0 3px 12px rgba(0,0,0,0.05);
}

.intro h2 {
    color: #1d4ed8;
    margin-bottom: 10px;
}

/* SUMMARY CARDS */

.summary {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
    gap: 15px;
    margin-bottom: 35px;
}

.summary-card {
    background: white;
    padding: 20px;
    border-radius: 10px;
    text-align: center;
    box-shadow: 0 3px 10px rgba(0,0,0,0.05);
}

.summary-card h2 {
    color: #2563eb;
    font-size: 27px;
}

.summary-card p {
    color: #64748b;
    font-size: 13px;
}

/* MODULE CARDS */

.module-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
    gap: 20px;
}

.module-card {
    background: white;
    border-radius: 12px;
    padding: 22px;
    box-shadow: 0 3px 12px rgba(0,0,0,0.06);
    border-top: 4px solid #2563eb;
    transition: transform 0.2s;
}

.module-card:hover {
    transform: translateY(-4px);
}

.module-card h3 {
    color: #1e40af;
    font-size: 19px;
    margin-bottom: 8px;
}

.module-card p {
    color: #64748b;
    font-size: 13px;
    margin-bottom: 12px;
}

.module-card ul {
    padding-left: 20px;
    color: #334155;
    font-size: 13px;
}

.module-card li {
    margin-bottom: 6px;
}

.priority {
    display: inline-block;
    padding: 4px 10px;
    border-radius: 15px;
    font-size: 11px;
    font-weight: bold;
    margin-bottom: 12px;
}

.high {
    background: #dcfce7;
    color: #166534;
}

.medium {
    background: #fef3c7;
    color: #92400e;
}

.advanced {
    background: #f3e8ff;
    color: #7e22ce;
}

.module-card .prepare {
    background: #eff6ff;
    padding: 10px;
    margin-top: 15px;
    border-radius: 7px;
    font-size: 12px;
    color: #1e40af;
}

/* INTERVIEW FORMAT */

.format-grid {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
    gap: 15px;
}

.format-card {
    background: white;
    padding: 20px;
    border-radius: 10px;
    border-bottom: 4px solid #2563eb;
}

.format-card h3 {
    color: #1d4ed8;
    margin-bottom: 8px;
}

.format-card p {
    font-size: 13px;
    color: #475569;
}

/* ROADMAP */

.roadmap {
    background: white;
    padding: 25px;
    border-radius: 12px;
}

.roadmap-item {
    padding: 15px 20px;
    margin-bottom: 12px;
    border-left: 4px solid #2563eb;
    background: #f8fafc;
    border-radius: 5px;
}

.roadmap-item h3 {
    color: #1e40af;
    font-size: 16px;
}

.roadmap-item p {
    font-size: 13px;
    color: #64748b;
}

/* SKILLS */

.skill-box {
    background: #172554;
    color: white;
    padding: 25px;
    border-radius: 12px;
}

.skill-box h2 {
    margin-bottom: 15px;
}

.skills {
    display: flex;
    flex-wrap: wrap;
    gap: 10px;
}

.skills span {
    background: #1e40af;
    padding: 8px 14px;
    border-radius: 20px;
    font-size: 13px;
}

footer {
    background: #0f172a;
    color: white;
    text-align: center;
    padding: 30px 15px;
    margin-top: 40px;
}

footer p {
    color: #94a3b8;
    font-size: 13px;
}

@media(max-width: 650px) {
    header h1 {
        font-size: 25px;
    }

    nav {
        position: static;
        line-height: 2.5;
    }

    nav a {
        margin: 0 6px;
    }
}
</style>
</head>

<body>

<header>
    <span class="header-tag">2026 - 2027 INTERVIEW ROADMAP</span>

    <h1>Spring Ecosystem Interview Preparation</h1>

    <p>
        From Core Spring to Spring Boot, Microservices and
        Modern Enterprise Application Development
    </p>

    <p style="margin-top:15px;">
        Learn Concepts | Write Code | Debug Applications | Crack Interviews
    </p>
</header>

<nav>
    <a href="#overview">Overview</a>
    <a href="#core">Core Spring</a>
    <a href="#web">Web</a>
    <a href="#boot">Spring Boot</a>
    <a href="#microservices">Microservices</a>
    <a href="#advanced">Advanced</a>
    <a href="#roadmap">Roadmap</a>
</nav>

<div class="container">

    <!-- OVERVIEW -->

    <div class="intro" id="overview">
        <h2>Welcome to Your Spring Interview Preparation Guide!</h2>

        <p>
            Spring is one of the most widely used Java application
            development ecosystems. Companies expect Java developers
            to understand how Spring works internally, how applications
            are developed, how REST APIs are secured, and how
            microservices communicate with each other.
        </p>

        <br>

        <p>
            This roadmap covers important Spring Framework modules,
            Spring projects, real-time development concepts,
            coding exercises, debugging scenarios and interview topics
            relevant to 2026-27.
        </p>

        <br>

        <strong>Goal:</strong>
        Become capable of explaining, implementing and debugging
        Spring-based applications.
    </div>

    <!-- SUMMARY -->

    <div class="summary">

        <div class="summary-card">
            <h2>01</h2>
            <p>Core Spring</p>
        </div>

        <div class="summary-card">
            <h2>02</h2>
            <p>Spring Web & MVC</p>
        </div>

        <div class="summary-card">
            <h2>03</h2>
            <p>Spring Boot</p>
        </div>

        <div class="summary-card">
            <h2>04</h2>
            <p>Data & Persistence</p>
        </div>

        <div class="summary-card">
            <h2>05</h2>
            <p>Security</p>
        </div>

        <div class="summary-card">
            <h2>06</h2>
            <p>Microservices</p>
        </div>

    </div>


    <!-- CORE SPRING -->

    <section class="section" id="core">

        <div class="section-heading">
            <h2>01. Core Spring Framework</h2>
            <p>
                The foundation of the Spring ecosystem.
                Every Java developer should prepare these concepts.
            </p>
        </div>

        <div class="module-grid">

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring Core & IoC Container</h3>
                <p>Understand how Spring manages Java objects.</p>

                <ul>
                    <li>What is Spring Framework?</li>
                    <li>Invasive vs Non-Invasive Framework</li>
                    <li>IoC (Inversion of Control)</li>
                    <li>Dependency Injection (DI)</li>
                    <li>Constructor and Setter Injection</li>
                    <li>BeanFactory vs ApplicationContext</li>
                    <li>Spring Bean Lifecycle</li>
                    <li>Bean Scopes</li>
                    <li>BeanFactoryPostProcessor</li>
                    <li>BeanPostProcessor</li>
                    <li>Lazy and Eager Initialization</li>
                    <li>Circular Dependency</li>
                </ul>

                <div class="prepare">
                    Prepare: Explain internally how Spring creates,
                    manages and injects objects.
                </div>
            </div>

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring Configuration</h3>
                <p>Learn different ways to configure Spring applications.</p>

                <ul>
                    <li>XML-based Configuration</li>
                    <li>Annotation-based Configuration</li>
                    <li>Java-based Configuration</li>
                    <li>@Configuration</li>
                    <li>@Bean</li>
                    <li>@Component</li>
                    <li>@ComponentScan</li>
                    <li>@Autowired</li>
                    <li>@Qualifier</li>
                    <li>@Primary</li>
                    <li>@Value</li>
                    <li>@PropertySource</li>
                </ul>

                <div class="prepare">
                    Prepare: Implement the same application using
                    XML, annotations and Java configuration.
                </div>
            </div>

            <div class="module-card">
                <span class="priority medium">MEDIUM PRIORITY</span>
                <h3>Spring AOP</h3>
                <p>Learn how Spring handles cross-cutting concerns.</p>

                <ul>
                    <li>Aspect-Oriented Programming</li>
                    <li>Cross-Cutting Concerns</li>
                    <li>Aspect, Advice and Pointcut</li>
                    <li>JoinPoint and ProceedingJoinPoint</li>
                    <li>Before Advice</li>
                    <li>After Advice</li>
                    <li>Around Advice</li>
                    <li>Spring AOP Proxy</li>
                    <li>JDK Dynamic Proxy vs CGLIB</li>
                </ul>

                <div class="prepare">
                    Prepare: Create a logging aspect and measure
                    method execution time.
                </div>
            </div>

        </div>
    </section>


    <!-- WEB -->

    <section class="section" id="web">

        <div class="section-heading">
            <h2>02. Spring Web & Spring MVC</h2>
            <p>Understand how web applications process HTTP requests.</p>
        </div>

        <div class="module-grid">

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring MVC</h3>
                <ul>
                    <li>MVC Architecture</li>
                    <li>DispatcherServlet</li>
                    <li>Front Controller Pattern</li>
                    <li>HandlerMapping</li>
                    <li>HandlerAdapter</li>
                    <li>Controller and Model</li>
                    <li>ViewResolver</li>
                    <li>RequestMapping</li>
                    <li>GET, POST, PUT and DELETE</li>
                    <li>RequestParam and PathVariable</li>
                    <li>Model, ModelMap and ModelAndView</li>
                    <li>Servlet vs Spring MVC</li>
                </ul>
                <div class="prepare">
                    Prepare: Explain complete Spring MVC execution flow
                    and create a CRUD web application.
                </div>
            </div>

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>REST API Development</h3>
                <ul>
                    <li>REST Architecture</li>
                    <li>@RestController</li>
                    <li>@RequestBody</li>
                    <li>@ResponseBody</li>
                    <li>ResponseEntity</li>
                    <li>HTTP Status Codes</li>
                    <li>Content Negotiation</li>
                    <li>DTO and Entity Difference</li>
                    <li>Global Exception Handling</li>
                    <li>@ControllerAdvice</li>
                    <li>Validation using @Valid</li>
                    <li>Pagination and Sorting</li>
                    <li>API Versioning</li>
                </ul>
                <div class="prepare">
                    Prepare: Build REST APIs and test all endpoints
                    using Postman.
                </div>
            </div>

            <div class="module-card">
                <span class="priority medium">MEDIUM PRIORITY</span>
                <h3>Spring WebFlux</h3>
                <ul>
                    <li>Reactive Programming</li>
                    <li>Spring MVC vs WebFlux</li>
                    <li>Blocking vs Non-Blocking</li>
                    <li>Mono</li>
                    <li>Flux</li>
                    <li>Project Reactor</li>
                    <li>Reactive Streams</li>
                    <li>WebClient</li>
                    <li>Backpressure</li>
                </ul>
                <div class="prepare">
                    Prepare: Create a simple reactive REST API
                    and understand Mono and Flux.
                </div>
            </div>

        </div>
    </section>


    <!-- SPRING BOOT -->

    <section class="section" id="boot">

        <div class="section-heading">
            <h2>03. Spring Boot</h2>
            <p>One of the most important areas for modern Java backend interviews.</p>
        </div>

        <div class="module-grid">

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring Boot Fundamentals</h3>
                <ul>
                    <li>What is Spring Boot?</li>
                    <li>Spring vs Spring Boot</li>
                    <li>Auto Configuration</li>
                    <li>@SpringBootApplication</li>
                    <li>Starter Dependencies</li>
                    <li>Embedded Tomcat</li>
                    <li>Spring Boot Application Lifecycle</li>
                    <li>ApplicationContext Creation</li>
                    <li>Conditional Annotations</li>
                    <li>Custom Auto Configuration</li>
                    <li>Spring Boot 4 architecture</li>
                </ul>
                <div class="prepare">
                    Prepare: Explain what happens internally when
                    SpringApplication.run() executes.
                </div>
            </div>

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring Boot Configuration</h3>
                <ul>
                    <li>application.properties</li>
                    <li>application.yml</li>
                    <li>Profiles</li>
                    <li>@Profile</li>
                    <li>@ConfigurationProperties</li>
                    <li>Externalized Configuration</li>
                    <li>Environment Variables</li>
                    <li>Command Line Arguments</li>
                    <li>Configuration Priority</li>
                    <li>Custom Starters</li>
                </ul>
                <div class="prepare">
                    Prepare: Configure separate development,
                    testing and production environments.
                </div>
            </div>

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring Boot Actuator</h3>
                <ul>
                    <li>What is Actuator?</li>
                    <li>/health</li>
                    <li>/info</li>
                    <li>/metrics</li>
                    <li>/beans</li>
                    <li>/env</li>
                    <li>Custom Health Indicator</li>
                    <li>Readiness and Liveness</li>
                    <li>Production Monitoring</li>
                </ul>
                <div class="prepare">
                    Prepare: Implement health monitoring
                    and create a custom HealthIndicator.
                </div>
            </div>

        </div>
    </section>


    <!-- DATA -->

    <section class="section" id="data">

        <div class="section-heading">
            <h2>04. Spring Data & Persistence</h2>
            <p>Understand how Java applications communicate with databases.</p>
        </div>

        <div class="module-grid">

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring JDBC</h3>
                <ul>
                    <li>JDBC Architecture</li>
                    <li>JdbcTemplate</li>
                    <li>RowMapper</li>
                    <li>PreparedStatement</li>
                    <li>NamedParameterJdbcTemplate</li>
                    <li>Exception Translation</li>
                    <li>Connection Management</li>
                </ul>
                <div class="prepare">
                    Prepare: Implement CRUD using JdbcTemplate.
                </div>
            </div>

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring ORM & JPA</h3>
                <ul>
                    <li>ORM Concepts</li>
                    <li>JPA vs Hibernate</li>
                    <li>Entity and Repository</li>
                    <li>Entity Lifecycle</li>
                    <li>OneToOne Mapping</li>
                    <li>OneToMany Mapping</li>
                    <li>ManyToOne Mapping</li>
                    <li>ManyToMany Mapping</li>
                    <li>Lazy vs Eager Loading</li>
                    <li>N+1 Query Problem</li>
                    <li>JPQL and Native Queries</li>
                    <li>First-Level and Second-Level Cache</li>
                </ul>
                <div class="prepare">
                    Prepare: Build relational entity mappings
                    and optimize database queries.
                </div>
            </div>

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring Data JPA</h3>
                <ul>
                    <li>JpaRepository</li>
                    <li>CrudRepository</li>
                    <li>PagingAndSortingRepository</li>
                    <li>Derived Query Methods</li>
                    <li>@Query</li>
                    <li>@Modifying</li>
                    <li>Pagination and Sorting</li>
                    <li>Specification API</li>
                    <li>Auditing</li>
                    <li>Optimistic Locking</li>
                    <li>Pessimistic Locking</li>
                </ul>
                <div class="prepare">
                    Prepare: Develop a complete database-driven
                    application with pagination and sorting.
                </div>
            </div>

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring Transaction Management</h3>
                <ul>
                    <li>@Transactional</li>
                    <li>Transaction Management</li>
                    <li>ACID Properties</li>
                    <li>Propagation Types</li>
                    <li>Isolation Levels</li>
                    <li>Rollback Rules</li>
                    <li>Read-Only Transactions</li>
                    <li>Transaction Proxy</li>
                    <li>Self Invocation Problem</li>
                </ul>
                <div class="prepare">
                    Prepare: Explain transaction propagation with
                    real database examples.
                </div>
            </div>

        </div>
    </section>


    <!-- SECURITY -->

    <section class="section" id="security">

        <div class="section-heading">
            <h2>05. Spring Security</h2>
            <p>Essential for backend developers working with secured APIs.</p>
        </div>

        <div class="module-grid">

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring Security Fundamentals</h3>
                <ul>
                    <li>Authentication vs Authorization</li>
                    <li>SecurityFilterChain</li>
                    <li>Security Filters</li>
                    <li>DelegatingFilterProxy</li>
                    <li>FilterChainProxy</li>
                    <li>UserDetailsService</li>
                    <li>PasswordEncoder</li>
                    <li>BCryptPasswordEncoder</li>
                    <li>InMemory Authentication</li>
                    <li>Role-Based Authorization</li>
                    <li>Method-Level Security</li>
                </ul>
                <div class="prepare">
                    Prepare: Secure REST APIs using Spring Security
                    and database-based authentication.
                </div>
            </div>

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>JWT & OAuth2</h3>
                <ul>
                    <li>Session-Based Authentication</li>
                    <li>Stateless Authentication</li>
                    <li>JWT Structure</li>
                    <li>JWT Generation and Validation</li>
                    <li>Access Token and Refresh Token</li>
                    <li>OAuth 2.0 Fundamentals</li>
                    <li>OpenID Connect</li>
                    <li>Resource Server</li>
                    <li>Authorization Server Concepts</li>
                    <li>CSRF and CORS</li>
                </ul>
                <div class="prepare">
                    Prepare: Develop login and registration APIs
                    with JWT authentication.
                </div>
            </div>

        </div>
    </section>


    <!-- MICROSERVICES -->

    <section class="section" id="microservices">

        <div class="section-heading">
            <h2>06. Spring Cloud & Microservices</h2>
            <p>Important for developers preparing for backend and enterprise roles.</p>
        </div>

        <div class="module-grid">

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Microservices Fundamentals</h3>
                <ul>
                    <li>Monolithic vs Microservices</li>
                    <li>Microservices Architecture</li>
                    <li>Service Independence</li>
                    <li>Database per Service</li>
                    <li>Inter-Service Communication</li>
                    <li>Synchronous vs Asynchronous</li>
                    <li>Service Discovery</li>
                    <li>Load Balancing</li>
                    <li>Fault Tolerance</li>
                    <li>Distributed Transactions</li>
                </ul>
                <div class="prepare">
                    Prepare: Design an e-commerce application
                    using multiple independent services.
                </div>
            </div>

            <div class="module-card">
                <span class="priority high">HIGH PRIORITY</span>
                <h3>Spring Cloud</h3>
                <ul>
                    <li>Eureka Server and Client</li>
                    <li>Service Registry</li>
                    <li>API Gateway</li>
                    <li>Spring Cloud Gateway</li>
                    <li>OpenFeign</li>
                    <li>RestTemplate</li>
                    <li>WebClient</li>
                    <li>Centralized Configuration</li>
                    <li>Config Server</li>
                    <li>Load Balancing</li>
                    <li>Circuit Breaker</li>
                    <li>Resilience4j</li>
                </ul>
                <div class="prepare">
                    Prepare: Build User, Hotel and Rating services
                    and connect them through Feign and Eureka.
                </div>
            </div>

            <div class="module-card">
                <span class="priority medium">MEDIUM PRIORITY</span>
                <h3>Distributed Systems</h3>
                <ul>
                    <li>Circuit Breaker Pattern</li>
                    <li>Retry Pattern</li>
                    <li>Rate Limiting</li>
                    <li>Bulkhead Pattern</li>
                    <li>Saga Pattern</li>
                    <li>Event-Driven Architecture</li>
                    <li>Distributed Tracing</li>
                    <li>Idempotency</li>
                    <li>Centralized Logging</li>
                </ul>
                <div class="prepare">
                    Prepare: Explain what happens when a dependent
                    microservice becomes unavailable.
                </div>
            </div>

        </div>
    </section>


    <!-- ADVANCED -->

    <section class="section" id="advanced">

        <div class="section-heading">
            <h2>07. Advanced & Specialized Spring Projects</h2>
            <p>
                Additional technologies that can help distinguish
                experienced developers from entry-level candidates.
            </p>
        </div>

        <div class="module-grid">

            <div class="module-card">
                <span class="priority medium">MEDIUM PRIORITY</span>
                <h3>Spring Batch</h3>
                <ul>
                    <li>Batch Processing</li>
                    <li>Job and Step</li>
                    <li>ItemReader</li>
                    <li>ItemProcessor</li>
                    <li>ItemWriter</li>
                    <li>Chunk Processing</li>
                    <li>JobRepository</li>
                    <li>Retry and Skip</li>
                </ul>
                <div class="prepare">
                    Prepare: Read a CSV file and store records
                    in a database using Spring Batch.
                </div>
            </div>

            <div class="module-card">
                <span class="priority medium">MEDIUM PRIORITY</span>
                <h3>Spring Integration & Messaging</h3>
                <ul>
                    <li>Messaging Architecture</li>
                    <li>Message Channels</li>
                    <li>Message Endpoints</li>
                    <li>Message Brokers</li>
                    <li>Apache Kafka</li>
                    <li>Spring Kafka</li>
                    <li>Producer and Consumer</li>
                    <li>Event-Based Communication</li>
                </ul>
                <div class="prepare">
                    Prepare: Build a producer-consumer
                    application using Kafka.
                </div>
            </div>

            <div class="module-card">
                <span class="priority medium">MEDIUM PRIORITY</span>
                <h3>Spring Testing</h3>
                <ul>
                    <li>JUnit 5 / JUnit 6</li>
                    <li>Mockito</li>
                    <li>@SpringBootTest</li>
                    <li>@WebMvcTest</li>
                    <li>@DataJpaTest</li>
                    <li>MockMvc</li>
                    <li>Unit Testing</li>
                    <li>Integration Testing</li>
                    <li>Testcontainers</li>
                </ul>
                <div class="prepare">
                    Prepare: Write unit and integration tests
                    for controller, service and repository layers.
                </div>
            </div>

            <div class="module-card">
                <span class="priority advanced">ADVANCED</span>
                <h3>Spring AI</h3>
                <ul>
                    <li>Introduction to Spring AI</li>
                    <li>LLM Integration</li>
                    <li>ChatClient</li>
                    <li>Prompt Engineering</li>
                    <li>Embeddings</li>
                    <li>Vector Databases</li>
                    <li>Retrieval Augmented Generation (RAG)</li>
                    <li>Tool Calling</li>
                </ul>
                <div class="prepare">
                    Prepare: Create a simple AI-powered
                    REST application using Spring AI.
                </div>
            </div>

            <div class="module-card">
                <span class="priority advanced">ADVANCED</span>
                <h3>Observability & Production</h3>
                <ul>
                    <li>Micrometer</li>
                    <li>Prometheus</li>
                    <li>Grafana</li>
                    <li>Distributed Tracing</li>
                    <li>OpenTelemetry</li>
                    <li>Log Aggregation</li>
                    <li>Application Monitoring</li>
                    <li>Health Checks</li>
                </ul>
                <div class="prepare">
                    Prepare: Monitor an application and
                    investigate production failures.
                </div>
            </div>

            <div class="module-card">
                <span class="priority advanced">ADVANCED</span>
                <h3>Modern Spring Ecosystem</h3>
                <ul>
                    <li>Spring Modulith</li>
                    <li>Spring GraphQL</li>
                    <li>Spring Session</li>
                    <li>Spring REST Docs</li>
                    <li>Spring WebSocket</li>
                    <li>Native Image and AOT</li>
                    <li>Docker Integration</li>
                    <li>Kubernetes Fundamentals</li>
                </ul>
                <div class="prepare">
                    Prepare: Understand where these technologies
                    are useful in enterprise applications.
                </div>
            </div>

        </div>
    </section>


    <!-- INTERVIEW FORMATS -->

    <section class="section" id="interview">

        <div class="section-heading">
            <h2>08. How Companies Evaluate Spring Developers</h2>
            <p>
                Prepare for different interview formats rather than
                memorizing definitions alone.
            </p>
        </div>

        <div class="format-grid">

            <div class="format-card">
                <h3>01. Conceptual Round</h3>
                <p>
                    Explain IoC, DI, Bean Lifecycle, AOP,
                    Auto Configuration, Transactions and
                    Spring Security.
                </p>
            </div>

            <div class="format-card">
                <h3>02. Coding Round</h3>
                <p>
                    Develop CRUD APIs, write repository queries,
                    implement dependency injection and solve
                    Java programming problems.
                </p>
            </div>

            <div class="format-card">
                <h3>03. Debugging Round</h3>
                <p>
                    Investigate 404, 401, 403, 500 errors,
                    bean creation exceptions, circular dependencies
                    and database failures.
                </p>
            </div>

            <div class="format-card">
                <h3>04. Scenario-Based Round</h3>
                <p>
                    Explain transaction failures, slow APIs,
                    database connection issues, security problems
                    and service failures.
                </p>
            </div>

            <div class="format-card">
                <h3>05. Project Discussion</h3>
                <p>
                    Explain your project architecture, design
                    decisions, API communication, database design,
                    security and challenges.
                </p>
            </div>

            <div class="format-card">
                <h3>06. System Design Round</h3>
                <p>
                    Design scalable REST APIs, microservices,
                    authentication systems, database architecture
                    and fault-tolerant applications.
                </p>
            </div>

        </div>
    </section>


    <!-- ROADMAP -->

    <section class="section" id="roadmap">

        <div class="section-heading">
            <h2>09. Recommended Preparation Sequence</h2>
            <p>
                Follow this learning order to build your Spring
                knowledge progressively.
            </p>
        </div>

        <div class="roadmap">

            <div class="roadmap-item">
                <h3>Phase 1 - Core Spring</h3>
                <p>
                    IoC, DI, Beans, Bean Lifecycle, Configuration,
                    Annotations and AOP.
                </p>
            </div>

            <div class="roadmap-item">
                <h3>Phase 2 - Spring MVC & REST</h3>
                <p>
                    DispatcherServlet, MVC Flow, Controllers,
                    REST APIs, Validation and Exception Handling.
                </p>
            </div>

            <div class="roadmap-item">
                <h3>Phase 3 - Spring Boot</h3>
                <p>
                    Auto Configuration, Starters, Profiles,
                    Embedded Server, Configuration and Actuator.
                </p>
            </div>

            <div class="roadmap-item">
                <h3>Phase 4 - Database Integration</h3>
                <p>
                    JDBC, Hibernate, JPA, Spring Data JPA,
                    Transactions and Query Optimization.
                </p>
            </div>

            <div class="roadmap-item">
                <h3>Phase 5 - Spring Security</h3>
                <p>
                    Authentication, Authorization, Security Filters,
                    JWT, OAuth2, CSRF and CORS.
                </p>
            </div>

            <div class="roadmap-item">
                <h3>Phase 6 - Microservices</h3>
                <p>
                    Eureka, API Gateway, Feign Client,
                    Config Server, Resilience4j and Kafka.
                </p>
            </div>

            <div class="roadmap-item">
                <h3>Phase 7 - Testing & Deployment</h3>
                <p>
                    JUnit, Mockito, Integration Testing,
                    Docker, Monitoring and Production Readiness.
                </p>
            </div>

            <div class="roadmap-item">
                <h3>Phase 8 - Advanced Technologies</h3>
                <p>
                    WebFlux, Spring Batch, Spring AI,
                    GraphQL and Spring Modulith.
                </p>
            </div>

        </div>
    </section>


    <!-- TECHNICAL SKILLS -->

    <div class="skill-box">

        <h2>10. Additional Skills Expected Alongside Spring</h2>

        <p style="color:#cbd5e1; margin-bottom:18px;">
            Spring knowledge alone is not enough for a backend developer.
            Prepare these supporting technologies as well.
        </p>

        <div class="skills">
            <span>Core Java</span>
            <span>OOPs</span>
            <span>Collections</span>
            <span>Java 8+</span>
            <span>Streams API</span>
            <span>Multithreading</span>
            <span>Exception Handling</span>
            <span>SQL</span>
            <span>Oracle</span>
            <span>MySQL</span>
            <span>PostgreSQL</span>
            <span>Hibernate</span>
            <span>REST API</span>
            <span>Postman</span>
            <span>Git & GitHub</span>
            <span>Maven</span>
            <span>JUnit</span>
            <span>Mockito</span>
            <span>Docker</span>
            <span>Linux Basics</span>
            <span>Microservices</span>
            <span>Kafka</span>
        </div>

    </div>

</div>

<footer>
    <h2>Prepare Today. Build Tomorrow.</h2>

    <p>
        Spring Interview Preparation Roadmap | 2026-2027
    </p>

    <p style="margin-top:10px;">
        Understand Concepts | Practice Coding | Build Projects
    </p>
</footer>

</body>
</html>
