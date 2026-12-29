<%@ include file="common/head.jspf" %>
<div class="split">
    <%@ include file="common/aside.jspf" %>
    <main class="panel">
        <button type="button" class="icon-btn floating" data-theme-toggle aria-label="Switch light or dark theme">&#9680;</button>
        <div class="card wide">
            <h1>Create your account</h1>
            <p class="muted">All fields are required. Already registered? <a href="${ctx}/login">Log in</a></p>
            <div class="progress" aria-hidden="true"><span id="progressBar"></span></div>
            <p class="muted small" id="progressText"></p>

            <form:form method="post" action="${ctx}/register" modelAttribute="form" id="registerForm" novalidate="novalidate">
                <input type="hidden" name="_csrf" value="${sessionScope.csrfToken}">

                <fieldset>
                    <legend>Personal details</legend>
                    <div class="field full">
                        <label for="name">Name</label>
                        <form:input path="name" maxlength="60" autocomplete="name" placeholder="e.g. Priya Sharma"/>
                        <form:errors path="name" cssClass="error"/>
                    </div>
                    <div class="field">
                        <label for="dateOfBirth">Date of birth <span class="hint" id="ageHint"></span></label>
                        <form:input path="dateOfBirth" type="date" autocomplete="bday"/>
                        <form:errors path="dateOfBirth" cssClass="error"/>
                    </div>
                    <div class="field">
                        <span class="label" id="genderLabel">Gender</span>
                        <div class="segmented" role="radiogroup" aria-labelledby="genderLabel">
                            <c:forEach var="g" items="${genders}">
                                <label><form:radiobutton path="gender" value="${g}"/><span>${g.label}</span></label>
                            </c:forEach>
                        </div>
                        <form:errors path="gender" cssClass="error"/>
                    </div>
                </fieldset>

                <fieldset>
                    <legend>Where you live</legend>
                    <div class="field full">
                        <label for="address">Address <span class="hint" id="addressCount"></span></label>
                        <form:textarea path="address" rows="3" maxlength="200" autocomplete="street-address"/>
                        <form:errors path="address" cssClass="error"/>
                    </div>
                    <div class="field">
                        <label for="state">State</label>
                        <form:select path="state">
                            <form:option value="">Select state</form:option>
                            <form:options items="${states}"/>
                        </form:select>
                        <form:errors path="state" cssClass="error"/>
                    </div>
                    <div class="field">
                        <label for="city">City</label>
                        <form:select path="city">
                            <form:option value="">Select city</form:option>
                            <form:options items="${cities}"/>
                        </form:select>
                        <form:errors path="city" cssClass="error"/>
                    </div>
                </fieldset>

                <fieldset>
                    <legend>Sign-in details</legend>
                    <div class="field full">
                        <label for="loginId">Login id <span class="hint" id="loginHint"></span></label>
                        <form:input path="loginId" maxlength="30" autocomplete="username" autocapitalize="none"/>
                        <form:errors path="loginId" cssClass="error"/>
                    </div>
                    <div class="field">
                        <label for="password">Password</label>
                        <div class="with-btn">
                            <form:password path="password" maxlength="64" autocomplete="new-password"/>
                            <button type="button" data-reveal="password">Show</button>
                        </div>
                        <div class="meter" data-level="0" id="meter"><i></i><i></i><i></i><i></i></div>
                        <span class="hint" id="strengthText">8+ characters, with a letter and a number</span>
                        <form:errors path="password" cssClass="error"/>
                    </div>
                    <div class="field">
                        <label for="confirmPassword">Confirm password</label>
                        <div class="with-btn">
                            <form:password path="confirmPassword" maxlength="64" autocomplete="new-password"/>
                            <button type="button" data-reveal="confirmPassword">Show</button>
                        </div>
                        <form:errors path="confirmPassword" cssClass="error"/>
                    </div>
                </fieldset>

                <button type="submit" class="btn primary block">Register</button>
            </form:form>
        </div>
    </main>
</div>
</body>
</html>
