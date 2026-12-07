
<!doctype html>
<html lang="en">

<head>
    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport"
        content="width=device-width, initial-scale=1, shrink-to-fit=no">

    <!-- Bootstrap CSS -->
    <link rel="stylesheet"
        href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css"
        integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm"
        crossorigin="anonymous">

    <title>Student Registration</title>
</head>

<body>

    <div class="container mt-5">

        <h2 class="text-center mb-4">Student Registration</h2>

        <form action="data" method="post">

            <!-- Email -->
            <div class="form-group">
                <label for="email">Email Address</label>

                <input type="email" class="form-control"
                    id="email" name="email"
                    aria-describedby="emailHelp"
                    placeholder="Enter email">

                <small id="emailHelp" class="form-text text-muted">
                    We'll never share your email with anyone else.
                </small>
            </div>

            <!-- Username -->
            <div class="form-group">
                <label for="username">UserName</label>

                <input type="text" class="form-control"
                    id="username" name="username"
                    aria-describedby="usernameHelp"
                    placeholder="Enter name">

                <small id="usernameHelp" class="form-text text-muted">
                    Enter the unique name.
                </small>
            </div>

            <!-- Password -->
            <div class="form-group">
                <label for="password">Password</label>

                <input type="password" class="form-control"
                    id="password" name="password"
                    aria-describedby="passwordHelp"
                    placeholder="Enter password">

                <small id="passwordHelp" class="form-text text-muted">
                    Enter a strong password.
                </small>
            </div>

            <!-- Submit Button -->
            <div class="container text-center">
                <button type="submit" class="btn btn-success">
                    Sign Up
                </button>
            </div>

        </form>

    </div>

</body>
</html>
