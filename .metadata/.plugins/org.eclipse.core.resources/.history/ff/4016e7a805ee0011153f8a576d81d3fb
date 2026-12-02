
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Spring MVC - Execution Flow</title>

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
        background: linear-gradient(135deg, #172554, #2563eb);
        color: white;
        padding: 35px 20px;
        text-align: center;
    }

    header h1 {
        font-size: 32px;
        margin-bottom: 8px;
    }

    header p {
        color: #dbeafe;
        font-size: 16px;
    }

    .container {
        max-width: 1100px;
        margin: 30px auto;
        padding: 0 20px;
    }

    .section {
        background: white;
        padding: 25px;
        border-radius: 12px;
        margin-bottom: 25px;
        box-shadow: 0 3px 12px rgba(0,0,0,0.06);
    }

    h2 {
        color: #1d4ed8;
        margin-bottom: 15px;
    }

    .intro {
        font-size: 16px;
        color: #475569;
    }

    /* FLOW DIAGRAM */

    .flow {
        display: flex;
        flex-direction: column;
        align-items: center;
        gap: 8px;
        margin-top: 25px;
    }

    .flow-box {
        width: 75%;
        max-width: 520px;
        padding: 15px;
        border-radius: 9px;
        text-align: center;
        border: 2px solid #2563eb;
        background: #eff6ff;
        font-weight: bold;
        color: #1e40af;
    }

    .flow-box small {
        display: block;
        font-weight: normal;
        color: #475569;
        margin-top: 4px;
    }

    .arrow {
        color: #2563eb;
        font-size: 26px;
        font-weight: bold;
        line-height: 1;
    }

    .user {
        background: #dcfce7;
        border-color: #16a34a;
        color: #166534;
    }

    .controller {
        background: #fef3c7;
        border-color: #d97706;
        color: #92400e;
    }

    .view {
        background: #f3e8ff;
        border-color: #9333ea;
        color: #6b21a8;
    }

    .response {
        background: #cffafe;
        border-color: #0891b2;
        color: #155e75;
    }

    .steps {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
        gap: 15px;
        margin-top: 20px;
    }

    .step-card {
        background: #f8fafc;
        padding: 18px;
        border-left: 4px solid #2563eb;
        border-radius: 8px;
    }

    .step-card h3 {
        color: #1d4ed8;
        font-size: 17px;
        margin-bottom: 8px;
    }

    .step-card p {
        font-size: 14px;
        color: #475569;
    }

    .highlight {
        background: #eff6ff;
        border-left: 4px solid #2563eb;
        padding: 15px;
        border-radius: 6px;
        margin-top: 15px;
    }

    .highlight strong {
        color: #1d4ed8;
    }

    footer {
        background: #172554;
        color: white;
        text-align: center;
        padding: 20px;
        margin-top: 30px;
    }

    @media(max-width: 600px) {
        header h1 {
            font-size: 25px;
        }

        .flow-box {
            width: 100%;
        }

        .section {
            padding: 18px;
        }
    }
</style>
</head>

<body>

<header>
    <h1>Spring MVC Architecture & Execution Flow</h1>
    <p>Understand how a client request travels through the Spring MVC framework</p>
</header>

<div class="container">

    <div class="section">
        <h2>1. What is Spring MVC?</h2>
        <p class="intro">
            Spring MVC is a web framework built on the Model-View-Controller
            design pattern. It helps developers build web applications by
            separating application logic, data, and presentation.
        </p>

        <div class="highlight">
            <strong>Remember:</strong>
            Spring MVC follows the Front Controller design pattern.
            DispatcherServlet acts as the front controller that manages
            incoming HTTP requests.
        </div>
    </div>

    <div class="section">
        <h2>2. Spring MVC Execution Flow Diagram</h2>

        <p class="intro">
            Follow the complete request-response cycle:
        </p>

        <div class="flow">

            <div class="flow-box user">
                Client / Browser
                <small>User sends an HTTP request</small>
            </div>

            <div class="arrow">↓</div>

            <div class="flow-box">
                DispatcherServlet
                <small>Receives and manages the request</small>
            </div>

            <div class="arrow">↓</div>

            <div class="flow-box">
                HandlerMapping
                <small>Finds the appropriate Controller</small>
            </div>

            <div class="arrow">↓</div>

            <div class="flow-box controller">
                Controller
                <small>Processes the request and prepares Model data</small>
            </div>

            <div class="arrow">↓</div>

            <div class="flow-box">
                Model
                <small>Contains data to be displayed</small>
            </div>

            <div class="arrow">↓</div>

            <div class="flow-box">
                ViewResolver
                <small>Resolves the logical view name</small>
            </div>

            <div class="arrow">↓</div>

            <div class="flow-box view">
                View (JSP)
                <small>Displays the response using model data</small>
            </div>

            <div class="arrow">↓</div>

            <div class="flow-box response">
                HTTP Response
                <small>HTML response sent back to browser</small>
            </div>

        </div>
    </div>

    <div class="section">
        <h2>3. Step-by-Step Execution</h2>

        <div class="steps">

            <div class="step-card">
                <h3>Step 1: Client Request</h3>
                <p>
                    The user enters a URL or clicks a button.
                    The browser sends an HTTP request to the server.
                </p>
            </div>

            <div class="step-card">
                <h3>Step 2: DispatcherServlet</h3>
                <p>
                    DispatcherServlet receives the request.
                    It acts as the central coordinator of Spring MVC.
                </p>
            </div>

            <div class="step-card">
                <h3>Step 3: HandlerMapping</h3>
                <p>
                    HandlerMapping identifies which controller and
                    handler method should process the request.
                </p>
            </div>

            <div class="step-card">
                <h3>Step 4: Controller</h3>
                <p>
                    The controller executes the required business
                    logic and prepares the response data.
                </p>
            </div>

            <div class="step-card">
                <h3>Step 5: Model</h3>
                <p>
                    The Model stores the data that needs to be
                    transferred from the controller to the JSP page.
                </p>
            </div>

            <div class="step-card">
                <h3>Step 6: ViewResolver</h3>
                <p>
                    ViewResolver converts the logical view name
                    returned by the controller into the actual JSP location.
                </p>
            </div>

            <div class="step-card">
                <h3>Step 7: View (JSP)</h3>
                <p>
                    The JSP page receives the model data and generates
                    dynamic HTML content.
                </p>
            </div>

            <div class="step-card">
                <h3>Step 8: HTTP Response</h3>
                <p>
                    The generated HTML response is sent back to the
                    browser and displayed to the user.
                </p>
            </div>

        </div>
    </div>

    <div class="section">
        <h2>4. Important Spring MVC Components</h2>

        <div class="steps">

            <div class="step-card">
                <h3>DispatcherServlet</h3>
                <p>Front Controller responsible for handling incoming requests.</p>
            </div>

            <div class="step-card">
                <h3>HandlerMapping</h3>
                <p>Maps incoming requests to suitable controller methods.</p>
            </div>

            <div class="step-card">
                <h3>Controller</h3>
                <p>Handles application requests and coordinates processing.</p>
            </div>

            <div class="step-card">
                <h3>Model</h3>
                <p>Transfers data from controller to the view.</p>
            </div>

            <div class="step-card">
                <h3>ViewResolver</h3>
                <p>Identifies the actual view based on the logical view name.</p>
            </div>

            <div class="step-card">
                <h3>View</h3>
                <p>Responsible for presenting data to the user.</p>
            </div>

        </div>
    </div>

    <div class="section">
        <h2>5. Real-Time Example</h2>

        <p class="intro">
            Suppose a student wants to access a welcome page.
        </p>

        <div class="highlight">
            <strong>Request URL:</strong> /firstWish
            <br><br>

            <strong>Execution:</strong>
            <br>
            1. Browser sends request to /firstWish.
            <br>
            2. DispatcherServlet receives the request.
            <br>
            3. HandlerMapping identifies the controller.
            <br>
            4. Controller executes the firstWish() method.
            <br>
            5. Controller returns the logical view name "wish".
            <br>
            6. ViewResolver locates /WEB-INF/views/wish.jsp.
            <br>
            7. JSP generates the HTML page.
            <br>
            8. Browser displays the welcome message.
        </div>
    </div>

    <div class="section">
        <h2>6. Key Points to Remember</h2>

        <ul style="padding-left:22px; color:#475569;">
            <li>DispatcherServlet is the Front Controller.</li>
            <li>Controller handles the incoming request.</li>
            <li>Model carries data to the view.</li>
            <li>ViewResolver resolves the JSP page location.</li>
            <li>JSP generates the final HTML response.</li>
            <li>Spring MVC follows the MVC design pattern.</li>
        </ul>
    </div>

</div>

<footer>
    <h3>Happy Learning Spring MVC!</h3>
    <p>Understand the Flow | Understand the Framework</p>
</footer>

</body>
</html>
