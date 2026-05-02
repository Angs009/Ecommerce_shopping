<%@ include file="header.jspf" %>

<div class="d-flex justify-content-between align-items-center mb-4">
    <h1 class="h3 mb-0">Manage Products</h1>
    <a class="btn btn-outline-secondary" href="${pageContext.request.contextPath}/admin/customers">View Customers</a>
</div>

<div class="row g-4">
    <div class="col-lg-4">
        <div class="form-panel">
            <h2 class="h5 mb-3">Add Product</h2>
            <form method="post" action="${pageContext.request.contextPath}/admin/products">
                <div class="mb-3"><label class="form-label">Name</label><input class="form-control" name="name" required></div>
                <div class="mb-3"><label class="form-label">Category</label><input class="form-control" name="category" required></div>
                <div class="mb-3"><label class="form-label">Description</label><textarea class="form-control" name="description" rows="3" required></textarea></div>
                <div class="mb-3"><label class="form-label">Price</label><input class="form-control" name="price" type="number" min="0" step="0.01" required></div>
                <div class="mb-3"><label class="form-label">Stock</label><input class="form-control" name="stock" type="number" min="0" required></div>
                <div class="mb-3"><label class="form-label">Image URL</label><input class="form-control" name="imageUrl"></div>
                <button class="btn btn-primary w-100" type="submit">Add Product</button>
            </form>
        </div>
    </div>
    <div class="col-lg-8">
        <div class="table-panel">
            <div class="table-responsive">
                <table class="table align-middle">
                    <thead><tr><th>Name</th><th>Category</th><th>Price</th><th>Stock</th><th></th></tr></thead>
                    <tbody>
                    <c:forEach items="${products}" var="product">
                        <tr>
                            <td>${product.name}</td>
                            <td>${product.category}</td>
                            <td><fmt:formatNumber value="${product.price}" type="currency" currencySymbol="₹"/></td>
                            <td>${product.stock}</td>
                            <td class="text-end">
                                <form method="post" action="${pageContext.request.contextPath}/admin/products" onsubmit="return confirmDeleteProduct();">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="productId" value="${product.id}">
                                    <button class="btn btn-outline-danger btn-sm" type="submit">Delete</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<%@ include file="footer.jspf" %>
