<%@ include file="header.jspf" %>

<div class="row justify-content-center">
    <div class="col-md-6 col-lg-5">
        <div class="form-panel">
            <h1 class="h3 mb-3">Login</h1>
            <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
            <c:if test="${not empty message}"><div class="alert alert-success">${message}</div></c:if>
            <form method="post" action="${pageContext.request.contextPath}/login">
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input class="form-control" type="email" name="email" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input class="form-control" type="password" name="password" required>
                </div>
                <button class="btn btn-primary w-100" type="submit">Login</button>
            </form>
        </div>
    </div>
</div>

<%@ include file="footer.jspf" %>
