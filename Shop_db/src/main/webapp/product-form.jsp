<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.example.shop_db.model.Product" %>

<html>
<head>
    <title>Product Form</title>
</head>

<body>

<center>

    <h1>Product Management</h1>

    <h2>
        <a href="list">Back</a>
    </h2>

</center>

<div align="center">

    <form action="<%= request.getAttribute("product") == null ? "insert" : "update" %>" method="post">

        <table border="1" cellpadding="5">

            <caption>
                <h2>
                    <%= request.getAttribute("product") == null
                            ? "Add New Product"
                            : "Edit Product" %>
                </h2>
            </caption>

            <%
                Product existingProduct =
                        (Product) request.getAttribute("product");

                if (existingProduct != null) {
            %>

            <input type="hidden" name="id"
                   value="<%= existingProduct.getId() %>" />

            <%
                }
            %>

            <tr>
                <th>Name:</th>

                <td>
                    <input type="text"
                           name="name"
                           size="45"

                           value="<%= existingProduct != null
                                   ? existingProduct.getName()
                                   : "" %>"
                    />
                </td>
            </tr>

            <tr>
                <th>Price:</th>

                <td>
                    <input type="text"
                           name="price"
                           size="45"

                           value="<%= existingProduct != null
                                   ? existingProduct.getPrice()
                                   : "" %>"
                    />
                </td>
            </tr>

            <tr>
                <th>Image URL:</th>

                <td>
                    <input type="text"
                           name="urlImage"
                           size="45"

                           value="<%= existingProduct != null
                                   ? existingProduct.getUrlImage()
                                   : "" %>"
                    />
                </td>
            </tr>

            <tr>
                <td colspan="2" align="center">
                    <input type="submit" value="Save" />
                </td>
            </tr>

        </table>

    </form>

</div>

</body>
</html>