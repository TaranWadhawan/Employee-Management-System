<%@ include file="common/head.jspf" %>
<jsp:include page="common/nav.jsp"><jsp:param name="page" value="welcome"/></jsp:include>
<main class="container">
    <section class="banner">
        <span class="avatar big"><c:out value="${currentUser.initials}"/></span>
        <div>
            <h1>Hello, <c:out value="${currentUser.name}"/>!</h1>
            <p>${greeting}. There ${users.size() == 1 ? 'is' : 'are'} <strong>${users.size()}</strong>
               registered ${users.size() == 1 ? 'person' : 'people'}.</p>
        </div>
    </section>

    <div class="toolbar">
        <h2>All registered users</h2>
        <input type="search" id="cardSearch" placeholder="Search name, login id, city or state" aria-label="Search users">
    </div>

    <ul class="grid" id="userGrid">
        <c:forEach var="u" items="${users}">
            <li class="person ${u.id == currentUser.id ? 'me' : ''}">
                <span class="avatar"><c:out value="${u.initials}"/></span>
                <div>
                    <h3><c:out value="${u.name}"/><c:if test="${u.id == currentUser.id}"> <em class="tag">You</em></c:if></h3>
                    <p class="muted">@<c:out value="${u.loginId}"/></p>
                    <p><c:out value="${u.city}"/>, <c:out value="${u.state}"/></p>
                </div>
            </li>
        </c:forEach>
    </ul>
    <p class="empty" id="noCards" hidden>No one matches that search.</p>
</main>
</body>
</html>
