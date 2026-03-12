<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>Add Booking</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                background-color: #f4f7f6;
                display: flex;
                justify-content: center;
                align-items: center;
                height: 100vh;
                margin: 0;
            }

            .container {
                background: white;
                padding: 30px;
                border-radius: 8px;
                box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
                width: 350px;
            }

            h2 {
                text-align: center;
                color: #333;
            }

            input,
            select {
                width: 100%;
                padding: 10px;
                margin: 10px 0;
                border: 1px solid #ddd;
                border-radius: 4px;
                box-sizing: border-box;
            }

            input[type="submit"] {
                background-color: #5cb85c;
                color: white;
                border: none;
                cursor: pointer;
                font-size: 16px;
            }

            input[type="submit"]:hover {
                background-color: #4cae4c;
            }

            .footer {
                text-align: center;
                margin-top: 15px;
            }

            a {
                color: #0275d8;
                text-decoration: none;
            }
        </style>
    </head>

    <body>
        <div class="container">
            <h2>Add New Booking</h2>
            <form action="${pageContext.request.contextPath}/booking" method="post">
                <label>Customer Name:</label>
                <input type="text" name="name" required placeholder="Enter Name">

                <label>Booking Date:</label>
                <input type="date" name="date" required>

                <label>Status:</label>
                <select name="status">
                    <option value="Confirmed">Confirmed</option>
                    <option value="Pending">Pending</option>
                    <option value="Cancelled">Cancelled</option>
                </select>

                <input type="submit" value="Add Booking">
            </form>
            <div class="footer">
                <a href="booking?action=view">View All Bookings</a>
            </div>
        </div>
    </body>

    </html>