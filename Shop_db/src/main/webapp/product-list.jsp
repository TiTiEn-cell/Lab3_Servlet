<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ page import="java.util.List" %>
<%@ page import="com.example.shop_db.model.Product" %>

<html>
<head>
    <title>Product Management</title>
</head>

<body>

<center>

    <h1>Product Management</h1>

    <h2>
        <a href="new">Add New Product</a>
    </h2>

</center>

<div align="center">

    <table border="1" cellpadding="5">

        <caption>
            <h2>List of Products</h2>
        </caption>

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Price</th>
            <th>Image</th>
            <th>Actions</th>
        </tr>

        <%
            List<Product> listProducts =
                    (List<Product>) request.getAttribute("listProducts");

            for (Product product : listProducts) {
        %>

        <tr>

            <td><%= product.getId() %></td>

            <td><%= product.getName() %></td>

            <td><%= product.getPrice() %></td>

            <td>
                <img
                        src="<%= product.getUrlImage() %>"
                        width="120"
                        height="120"
                />
            </td>

            <td>

                <a href="edit?id=<%= product.getId() %>">
                    Edit
                </a>

                &nbsp;&nbsp;&nbsp;&nbsp;

                <a href="delete?id=<%= product.getId() %>">
                    Delete
                </a>

            </td>

        </tr>

        <%
            }
        %>

    </table>

</div>

</body>
</html>