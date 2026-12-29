<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}"/>
<header class="topbar">
    <a class="brand" href="${ctx}/welcome"><span class="logo">EP</span><span class="brand-name">Employee Portal</span></a>
    <nav>
        <a class="${param.page == 'welcome' ? 'active' : ''}" href="${ctx}/welcome">Welcome</a>
        <a class="${param.page == 'database' ? 'active' : ''}" href="${ctx}/database">Database</a>
    </nav>
    <div class="actions">
        <button type="button" class="icon-btn" data-theme-toggle aria-label="Switch light or dark theme">&#9680;</button>
        <form method="post" action="${ctx}/logout">
            <input type="hidden" name="_csrf" value="${sessionScope.csrfToken}">
            <button class="btn ghost" type="submit">Log out</button>
        </form>
    </div>
</header>
