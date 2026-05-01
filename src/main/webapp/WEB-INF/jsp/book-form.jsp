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
            <span class="eyebrow">Book Form</span>
            <h2>${pageTitle}</h2>
            <p>Enter the book details and select the author.</p>
        </div>
    </section>

    <c:choose>
        <c:when test="${editMode}">
            <c:url var="formAction" value="/books/${bookForm.id}"/>
        </c:when>
        <c:otherwise>
            <c:url var="formAction" value="/books"/>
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
                    <span>Title</span>
                    <input type="text" name="title" maxlength="150" value="${bookForm.title}" required>
                </label>

                <label>
                    <span>ISBN</span>
                    <input type="text" name="isbn" maxlength="20" value="${bookForm.isbn}" required>
                </label>

                <label>
                    <span>Genre</span>
                    <input type="text" name="genre" maxlength="60" value="${bookForm.genre}" required>
                </label>

                <label>
                    <span>Price</span>
                    <input type="number" name="price" min="0.01" step="0.01" value="${bookForm.price}" required>
                </label>

                <label>
                    <span>Publication Year</span>
                    <input type="number" name="publicationYear" min="1" value="${bookForm.publicationYear}" required>
                </label>

                <label>
                    <span>Author</span>
                    <select name="authorId" required>
                        <option value="">Select an author</option>
                        <c:forEach items="${authors}" var="author">
                            <option value="${author.id}" ${author.id == bookForm.authorId ? 'selected' : ''}>
                                <c:out value="${author.name}"/>
                            </option>
                        </c:forEach>
                    </select>
                </label>
            </div>

            <div class="form-actions">
                <a class="secondary-action" href="${pageContext.request.contextPath}/books">Back to Books</a>
                <button type="submit" class="primary-action">${submitLabel}</button>
            </div>
        </form>
    </div>
</div>
</body>
</html>
