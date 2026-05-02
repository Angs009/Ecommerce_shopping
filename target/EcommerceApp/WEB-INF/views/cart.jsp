<%@ include file="header.jspf" %>

<h1 class="h3 mb-4">Shopping Cart</h1>

<c:choose>
    <c:when test="${empty cart}">
        <div class="empty-state">
            <h2 class="h5">Your cart is empty</h2>
            <a class="btn btn-primary mt-2" href="${pageContext.request.contextPath}/products">Continue Shopping</a>
        </div>
    </c:when>
    <c:otherwise>
        <div class="table-panel">
            <div class="table-responsive">
                <table class="table align-middle">
                    <thead>
                    <tr>
                        <th>Product</th>
                        <th>Quantity</th>
                        <th>Price</th>
                        <th>Subtotal</th>
                        <th></th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach items="${cart}" var="item">
                        <tr>
                            <td>${item.product.name}</td>
                            <td>${item.quantity}</td>
                            <td><fmt:formatNumber value="${item.product.price}" type="currency" currencySymbol="₹"/></td>
                            <td><fmt:formatNumber value="${item.subtotal}" type="currency" currencySymbol="₹"/></td>
                            <td class="text-end">
                                <form method="post" action="${pageContext.request.contextPath}/cart">
                                    <input type="hidden" name="action" value="remove">
                                    <input type="hidden" name="productId" value="${item.product.id}">
                                    <button class="btn btn-outline-danger btn-sm" type="submit">Remove</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
            <div class="d-flex justify-content-between align-items-center">
                <form method="post" action="${pageContext.request.contextPath}/cart">
                    <input type="hidden" name="action" value="clear">
                    <button class="btn btn-outline-secondary" type="submit">Clear Cart</button>
                </form>
                <div class="text-end">
                    <div class="h4">Total: <fmt:formatNumber value="${cartTotal}" type="currency" currencySymbol="₹"/></div>
                    <a class="btn btn-success" href="${pageContext.request.contextPath}/checkout">Checkout</a>
                </div>
            </div>
        </div>
    </c:otherwise>
</c:choose>

<%@ include file="footer.jspf" %>
