<%@ include file="common/head.jspf" %>
<jsp:include page="common/nav.jsp"><jsp:param name="page" value="database"/></jsp:include>
<main class="container">
    <h1>Database</h1>
    <p class="muted">Every row of the <code>employees</code> table, read with JDBC. Passwords are stored hashed and are never shown.</p>

    <section class="stats">
        <div class="stat"><b>${users.size()}</b><span>Total users</span></div>
        <div class="stat"><b>${states.size()}</b><span>States</span></div>
        <c:forEach var="entry" items="${byGender}">
            <div class="stat"><b>${entry.value}</b><span>${entry.key}</span></div>
        </c:forEach>
    </section>

    <div class="toolbar">
        <input type="search" id="tableSearch" placeholder="Search all columns" aria-label="Search the table">
        <select id="genderFilter" aria-label="Filter by gender">
            <option value="">All genders</option><option>Male</option><option>Female</option><option>Other</option>
        </select>
        <select id="stateFilter" aria-label="Filter by state">
            <option value="">All states</option>
            <c:forEach var="s" items="${states}"><option><c:out value="${s}"/></option></c:forEach>
        </select>
        <select id="pageSize" aria-label="Rows per page">
            <option value="10">10 rows</option><option value="25">25 rows</option><option value="50">50 rows</option>
        </select>
        <button type="button" class="btn ghost" id="exportCsv">Export CSV</button>
    </div>

    <div class="table-wrap">
        <table id="userTable">
            <thead>
            <tr>
                <th data-type="number">ID</th><th>Name</th><th>Date of birth</th><th data-type="number">Age</th>
                <th>Gender</th><th>Address</th><th>City</th><th>State</th><th>Login id</th><th>Registered</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="u" items="${users}">
                <tr>
                    <td data-label="ID">${u.id}</td>
                    <td data-label="Name"><c:out value="${u.name}"/></td>
                    <td data-label="Date of birth"><fmt:formatDate value="${u.dateOfBirth}" pattern="yyyy-MM-dd"/></td>
                    <td data-label="Age">${u.age}</td>
                    <td data-label="Gender">${u.gender.label}</td>
                    <td data-label="Address"><c:out value="${u.address}"/></td>
                    <td data-label="City"><c:out value="${u.city}"/></td>
                    <td data-label="State"><c:out value="${u.state}"/></td>
                    <td data-label="Login id"><c:out value="${u.loginId}"/></td>
                    <td data-label="Registered"><fmt:formatDate value="${u.createdAt}" pattern="yyyy-MM-dd HH:mm"/></td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
    <p class="empty" id="noRows" hidden>No rows match.</p>
    <div class="pager">
        <span id="pageInfo" class="muted"></span>
        <button type="button" class="btn ghost" id="prevPage">Previous</button>
        <button type="button" class="btn ghost" id="nextPage">Next</button>
    </div>
</main>
</body>
</html>
