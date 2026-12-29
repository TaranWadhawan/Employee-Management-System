<%@ include file="common/head.jspf" %>
<div class="split">
    <%@ include file="common/aside.jspf" %>
    <main class="panel">
        <button type="button" class="icon-btn floating" data-theme-toggle aria-label="Switch light or dark theme">&#9680;</button>
        <div class="card">
            <h1>Log in</h1>
            <p class="muted">New here? <a href="${ctx}/register">Create an account</a></p>

            <c:if test="${not empty success}"><div class="alert ok" role="status"><c:out value="${success}"/></div></c:if>
            <c:if test="${not empty error}"><div class="alert bad shake" role="alert"><c:out value="${error}"/></div></c:if>
            <c:if test="${param.loggedout != null}"><div class="alert ok" role="status">You have logged out.</div></c:if>
            <c:if test="${param.required != null}"><div class="alert info" role="status">Please log in to see that page.</div></c:if>
            <c:if test="${param.expired != null}"><div class="alert info" role="status">Your form expired. Please try again.</div></c:if>

            <form method="post" action="${ctx}/login" id="loginForm">
                <input type="hidden" name="_csrf" value="${sessionScope.csrfToken}">
                <div class="field">
                    <label for="loginId">Login id</label>
                    <input id="loginId" name="loginId" required autofocus autocomplete="username"
                           autocapitalize="none" value="<c:out value='${loginId}'/>">
                </div>
                <div class="field">
                    <label for="password">Password</label>
                    <div class="with-btn">
                        <input id="password" name="password" type="password" required autocomplete="current-password">
                        <button type="button" data-reveal="password">Show</button>
                    </div>
                    <span class="hint warn" id="capsHint" hidden>Caps Lock is on</span>
                </div>
                <button type="submit" class="btn primary block">Log in</button>
            </form>
        </div>
    </main>
</div>
</body>
</html>
