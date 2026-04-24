<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ung dung tim kiem nha</title>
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
            border: 3px solid #8ea1df;
            padding: 40px 24px 48px;
            box-sizing: border-box;
        }

        h1 {
            text-align: center;
            margin: 0 0 36px;
            font-size: 46px;
            letter-spacing: 0.5px;
            text-transform: uppercase;
        }

        form {
            width: min(560px, 100%);
            margin: 0 auto;
        }

        .row {
            display: grid;
            grid-template-columns: 120px 1fr;
            gap: 20px;
            align-items: center;
            margin-bottom: 22px;
            font-size: 34px;
        }

        .row input {
            height: 52px;
            padding: 10px 14px;
            font-size: 28px;
            border: 1px solid #d8d8d8;
            box-sizing: border-box;
        }

        .actions {
            margin-top: 30px;
            text-align: center;
        }

        button {
            border: none;
            background: #acd8e8;
            font-size: 32px;
            padding: 10px 30px;
            cursor: pointer;
        }

        button:hover {
            opacity: 0.9;
        }

        @media (max-width: 768px) {
            h1 {
                font-size: 32px;
            }

            .row {
                grid-template-columns: 90px 1fr;
                font-size: 26px;
                gap: 12px;
            }

            .row input {
                height: 44px;
                font-size: 22px;
            }

            button {
                font-size: 26px;
            }
        }
    </style>
</head>
<body>
<div class="wrapper">
    <h1>UNG DUNG TIM KIEM NHA</h1>
    <form action="search" method="post">
        <div class="row">
            <label for="id">id</label>
            <input id="id" name="id" type="text" value="<%= session.getAttribute("searchId") == null ? "" : session.getAttribute("searchId") %>">
        </div>

        <div class="row">
            <label for="address">address</label>
            <input id="address" name="address" type="text" value="<%= session.getAttribute("searchAddress") == null ? "" : session.getAttribute("searchAddress") %>">
        </div>

        <div class="row">
            <label for="area">area</label>
            <input id="area" name="area" type="text" value="<%= session.getAttribute("searchArea") == null ? "" : session.getAttribute("searchArea") %>">
        </div>

        <div class="row">
            <label for="type">type</label>
            <input id="type" name="type" type="text" value="<%= session.getAttribute("searchType") == null ? "" : session.getAttribute("searchType") %>">
        </div>

        <div class="actions">
            <button type="submit">Search</button>
        </div>
    </form>
</div>
</body>
</html>
