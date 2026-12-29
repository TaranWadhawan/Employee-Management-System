<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Something went wrong</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/static/css/app.css">
</head>
<body>
<main class="panel">
    <div class="card">
        <h1>Something went wrong</h1>
        <p class="muted">The page could not be shown. Check the Eclipse console for details.</p>
        <a class="btn primary" href="${pageContext.request.contextPath}/welcome">Go to home</a>
    </div>
</main>
</body>
</html>
