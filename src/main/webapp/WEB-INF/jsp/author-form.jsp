<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="page-shell">
    <%@ include file="fragments/navbar.jspf" %>

    <section class="hero compact">
        <div>
            <span class="eyebrow">Author Form</span>
            <h2>${pageTitle}</h2>
            <p>Enter the author details and submit the form.</p>
        </div>
    </section>

    <c:choose>
        <c:when test="${editMode}">
            <c:url var="formAction" value="/authors/${author.id}"/>
        </c:when>
        <c:otherwise>
            <c:url var="formAction" value="/authors"/>
        </c:otherwise>
    </c:choose>

    <div class="form-card">
        <c:if test="${not empty errorMessage}">
            <div class="alert error">${errorMessage}</div>
        </c:if>

        <c:if test="${not empty validationErrors}">
            <div class="alert error">
                <strong>Please check the following:</strong>
                <ul>
                    <c:forEach items="${validationErrors}" var="validationError">
                        <li><c:out value="${validationError}"/></li>
                    </c:forEach>
                </ul>
            </div>
        </c:if>

        <form action="${formAction}" method="post" class="entity-form">
            <div class="field-grid">
                <label>
                    <span>Name</span>
                    <input type="text" name="name" maxlength="100" value="${author.name}" required>
                </label>

                <label>
                    <span>Email</span>
                    <input type="email" name="email" maxlength="120" value="${author.email}" required>
                </label>

                <label>
                    <span>Country</span>
                    <input type="text" name="country" maxlength="80" value="${author.country}" required>
                </label>

                <label class="full-width">
                    <span>Biography</span>
                    <textarea name="biography" rows="5" maxlength="400">${author.biography}</textarea>
                </label>
            </div>

            <div class="form-actions">
                <a class="secondary-action" href="${pageContext.request.contextPath}/authors">Back to Authors</a>
                <button type="submit" class="primary-action">${submitLabel}</button>
            </div>
        </form>
    </div>
</div>
</body>
</html>
