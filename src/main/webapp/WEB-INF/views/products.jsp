<%@ include file="header.jspf" %>

<c:if test="${not empty param.order}">
    <div class="alert alert-success">Order #${param.order} placed successfully.</div>
</c:if>

<div class="d-flex justify-content-between align-items-center mb-4">
    <div>
        <h1 class="h3 mb-1">Electronic Products</h1>
        <p class="text-muted mb-0">Browse products and add items to your cart.</p>
    </div>
</div>

<div class="row g-4">
    <c:forEach items="${products}" var="product">
        <div class="col-sm-6 col-lg-4">
            <div class="product-card">
                <img src="${product.imageUrl}" alt="${product.name}">
                <div class="card-body p-3">
                    <div class="d-flex justify-content-between gap-2">
                        <h2 class="h5 mb-0">${product.name}</h2>
                        <span class="badge text-bg-secondary align-self-start">${product.category}</span>
                    </div>
                    <p class="text-muted mb-0">${product.description}</p>
                    <div class="d-flex justify-content-between align-items-center mt-auto">
                        <span class="price"><fmt:formatNumber value="${product.price}" type="currency" currencySymbol="₹"/></span>
                        <small class="text-muted">${product.stock} in stock</small>
                    </div>
                    <form method="post" action="${pageContext.request.contextPath}/cart">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="productId" value="${product.id}">
                        <button class="btn btn-primary w-100" type="submit">Add to Cart</button>
                    </form>
                </div>
            </div>
        </div>
    </c:forEach>
</div>

<%@ include file="footer.jspf" %>
