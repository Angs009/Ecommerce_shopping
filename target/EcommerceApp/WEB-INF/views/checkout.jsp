<%@ include file="header.jspf" %>

<h1 class="h3 mb-4">Checkout</h1>

<div class="row g-4">
    <div class="col-lg-7">
        <div class="table-panel">
            <h2 class="h5 mb-3">Order Summary</h2>
            <c:forEach items="${cart}" var="item">
                <div class="d-flex justify-content-between border-bottom py-2">
                    <span>${item.product.name} x ${item.quantity}</span>
                    <strong><fmt:formatNumber value="${item.subtotal}" type="currency" currencySymbol="₹"/></strong>
                </div>
            </c:forEach>
            <div class="d-flex justify-content-between pt-3 h5">
                <span>Total</span>
                <span><fmt:formatNumber value="${cartTotal}" type="currency" currencySymbol="₹"/></span>
            </div>
        </div>
    </div>
    <div class="col-lg-5">
        <div class="form-panel">
            <h2 class="h5 mb-3">Delivery Details</h2>
            <form method="post" action="${pageContext.request.contextPath}/checkout">
                <div class="mb-3">
                    <label class="form-label">Shipping Address</label>
                    <textarea class="form-control" rows="4" required></textarea>
                </div>
                <div class="mb-3">
                    <label class="form-label">Payment Method</label>
                    <select class="form-select">
                        <option>Cash on Delivery</option>
                        <option>UPI</option>
                        <option>Card</option>
                    </select>
                </div>
                <button class="btn btn-success w-100" type="submit">Place Order</button>
            </form>
        </div>
    </div>
</div>

<%@ include file="footer.jspf" %>
