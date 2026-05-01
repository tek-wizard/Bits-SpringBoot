<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
<div class="page-shell">
    <%@ include file="fragments/navbar.jspf" %>

    <section class="hero">
        <div>
            <span class="eyebrow">Books</span>
            <h2>Book List</h2>
            <p>View all books and edit the selected record when needed.</p>
        </div>
        <a class="primary-action" href="${pageContext.request.contextPath}/books/new">Add Book</a>
    </section>

    <c:if test="${not empty successMessage}">
        <div class="alert success">${successMessage}</div>
    </c:if>

    <div class="panel">
        <div class="panel-header">
            <div>
                <h3>All Books</h3>
                <p>Each book is linked to one author.</p>
            </div>
            <span class="pill">${books.size()} books</span>
        </div>

        <c:choose>
            <c:when test="${empty books}">
                <div class="empty-state">No books found.</div>
            </c:when>
            <c:otherwise>
                <div class="table-wrap">
                    <table>
                        <thead>
                        <tr>
                            <th>ID</th>
                            <th>Title</th>
                            <th>ISBN</th>
                            <th>Genre</th>
                            <th>Price</th>
                            <th>Year</th>
                            <th>Author</th>
                            <th>Action</th>
                        </tr>
                        </thead>
                        <tbody>
                        <c:forEach items="${books}" var="book">
                            <tr>
                                <td><c:out value="${book.id}"/></td>
                                <td><c:out value="${book.title}"/></td>
                                <td><c:out value="${book.isbn}"/></td>
                                <td><c:out value="${book.genre}"/></td>
                                <td>$<c:out value="${book.price}"/></td>
                                <td><c:out value="${book.publicationYear}"/></td>
                                <td><c:out value="${book.author.name}"/></td>
                                <td>
                                    <a class="table-link" href="${pageContext.request.contextPath}/books/${book.id}/edit">Edit</a>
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
