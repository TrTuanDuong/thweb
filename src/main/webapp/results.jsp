<%@ page import="java.util.List" %>
<%@ page import="com.tt.houses.model.House" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sach nha</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #ececec;
        }

        .wrapper {
            width: min(900px, 92%);
            margin: 60px auto;
            background: #efe9cf;
            border: 2px solid #8f8f8f;
            padding: 34px 24px 44px;
            box-sizing: border-box;
        }

        h2 {
            text-align: center;
            font-size: 52px;
            margin: 0 0 34px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: #fff;
        }

        th, td {
            border: 1px solid #8f8f8f;
            padding: 10px;
            text-align: left;
            font-size: 26px;
        }

        .availability {
            text-align: center;
        }

        .buy-btn {
            border: none;
            background: #acd8e8;
            font-size: 24px;
            padding: 6px 16px;
            cursor: pointer;
        }

        .sold {
            display: inline-block;
            background: #f1b9a9;
            padding: 6px 12px;
            font-size: 24px;
        }

        .back {
            margin-top: 30px;
            text-align: center;
        }

        .back a {
            display: inline-block;
            text-decoration: none;
            color: #000;
            background: #efb8ad;
            padding: 10px 36px;
            font-size: 30px;
        }

        .empty {
            text-align: center;
            font-size: 28px;
            margin-top: 16px;
        }

        @media (max-width: 768px) {
            h2 {
                font-size: 32px;
            }

            th, td {
                font-size: 17px;
                padding: 6px;
            }

            .buy-btn, .sold {
                font-size: 16px;
            }

            .back a {
                font-size: 20px;
            }
        }
    </style>
</head>
<body>
<div class="wrapper">
    <h2>Danh sach nha dang tim kiem</h2>

    <%
        List<House> houses = (List<House>) request.getAttribute("houses");
        if (houses != null && !houses.isEmpty()) {
    %>
    <table>
        <thead>
        <tr>
            <th>id</th>
            <th>address</th>
            <th>area</th>
            <th>type</th>
            <th>availability</th>
        </tr>
        </thead>
        <tbody>
        <% for (House house : houses) { %>
        <tr>
            <td><%= house.getId() %></td>
            <td><%= house.getAddress() %></td>
            <td><%= house.getArea() %></td>
            <td><%= house.getType() %></td>
            <td class="availability">
                <% if (!house.isSold()) { %>
                <form action="buy" method="post" style="margin:0;">
                    <input type="hidden" name="id" value="<%= house.getId() %>">
                    <button class="buy-btn" type="submit">Buy</button>
                </form>
                <% } else { %>
                <span class="sold">Sold</span>
                <% } %>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>
    <% } else { %>
    <p class="empty">Khong co ket qua phu hop. Vui long thu lai.</p>
    <% } %>

    <div class="back">
        <a href="index.jsp">Back</a>
    </div>
</div>
</body>
</html>
