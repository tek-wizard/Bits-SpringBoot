<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="page-shell">
    <section class="hero">
        <div>
            <span class="eyebrow">Application Error</span>
            <h2>${errorTitle}</h2>
            <p>${errorMessage}</p>
        </div>
        <a class="primary-action" href="${pageContext.request.contextPath}/authors">Return to Dashboard</a>
    </section>
</div>
</body>
</html>
