<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
        <%-- For Tomcat 10, JSTL 2.0 uses the same URI but needs the Jakarta implementation JARs --%>
            <!DOCTYPE html>
            <html>

            <head>
                <meta charset="UTF-8">
                <title>View Bookings</title>
                <style>
                    body {
                        font-family: Arial, sans-serif;
                        padding: 20px;
                        background-color: #f4f7f6;
                    }

                    table {
                        width: 100%;
                        border-collapse: collapse;
                        background: white;
                        margin-top: 20px;
                        box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
                    }

                    th,
                    td {
                        border: 1px solid #ddd;
                        padding: 12px;
                        text-align: left;
                    }

                    th {
                        background-color: #0275d8;
                        color: white;
                    }

                    tr:nth-child(even) {
                        background-color: #f9f9f9;
                    }

                    h2 {
                        color: #333;
                    }

                    .nav {
                        margin-bottom: 20px;
                    }

                    .btn {
                        padding: 8px 15px;
                        background: #5cb85c;
                        color: white;
                        text-decoration: none;
                        border-radius: 4px;
                    }
                </style>
            </head>

            <body>
                <div class="nav">
                    <a href="${pageContext.request.contextPath}/index.jsp" class="btn">Add New Booking</a>
                </div>
                <h2>All Booking Records</h2>
                <table>
                    <tr>
                        <th>ID</th>
                        <th>Customer Name</th>
                        <th>Booking Date</th>
                        <th>Status</th>
                    </tr>
                    <c:forEach var="b" items="${bookings}">
                        <tr>
                            <td>${b.id}</td>
                            <td>${b.name}</td>
                            <td>${b.date}</td>
                            <td>${b.status}</td>
                        </tr>
                    </c:forEach>
                </table>
            </body>

            </html>