<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Joined View</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="page-shell">
    <%@ include file="fragments/navbar.jspf" %>

    <section class="hero">
        <div>
            <span class="eyebrow">Joined Data</span>
            <h2>Book and Author Details</h2>
            <p>This page shows the result of the custom join query from the repository layer.</p>
        </div>
        <a class="primary-action" href="${pageContext.request.contextPath}/books">Back to Books</a>
    </section>

    <div class="panel">
        <div class="panel-header">
            <div>
                <h3>Joined Result</h3>
                <p>Repository method used: findBookAuthorDetails()</p>
            </div>
            <span class="pill">${joinedRows.size()} rows</span>
        </div>

        <div class="table-wrap">
            <table>
                <thead>
                <tr>
                    <th>Book ID</th>
                    <th>Title</th>
                    <th>ISBN</th>
                    <th>Author Name</th>
                    <th>Author Email</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach items="${joinedRows}" var="row">
                    <tr>
                        <td><c:out value="${row.bookId}"/></td>
                        <td><c:out value="${row.bookTitle}"/></td>
                        <td><c:out value="${row.isbn}"/></td>
                        <td><c:out value="${row.authorName}"/></td>
                        <td><c:out value="${row.authorEmail}"/></td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>
