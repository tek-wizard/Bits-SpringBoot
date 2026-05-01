<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Authors</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="page-shell">
    <%@ include file="fragments/navbar.jspf" %>

    <section class="hero">
        <div>
            <span class="eyebrow">Authors</span>
            <h2>Author List</h2>
            <p>View all authors and open the form to add or edit data.</p>
        </div>
        <a class="primary-action" href="${pageContext.request.contextPath}/authors/new">Add Author</a>
    </section>

    <c:if test="${not empty successMessage}">
        <div class="alert success">${successMessage}</div>
    </c:if>

    <div class="panel">
        <div class="panel-header">
            <div>
                <h3>All Authors</h3>
                <p>Sample data is loaded when the application starts.</p>
            </div>
            <span class="pill">${authors.size()} authors</span>
        </div>

        <c:choose>
            <c:when test="${empty authors}">
                <div class="empty-state">No authors found.</div>
            </c:when>
            <c:otherwise>
                <div class="table-wrap">
                    <table>
                        <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Country</th>
                            <th>Biography</th>
                            <th>Action</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${authors}" var="author">
                            <tr>
                                <td><c:out value="${author.id}"/></td>
                                <td><c:out value="${author.name}"/></td>
                                <td><c:out value="${author.email}"/></td>
                                <td><c:out value="${author.country}"/></td>
                                <td><c:out value="${author.biography}"/></td>
                                <td>
                                    <a class="table-link" href="${pageContext.request.contextPath}/authors/${author.id}/edit">Edit</a>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>
</body>
</html>
