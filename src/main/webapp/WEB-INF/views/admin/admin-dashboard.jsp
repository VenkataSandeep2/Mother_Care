
<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="mc-admin-dashboard">

    <%-- ADMIN WELCOME --%>

    <section class="mc-admin-welcome">

        <div>

            <span class="mc-admin-eyebrow">
                ADMINISTRATION PORTAL
            </span>

            <h2>Welcome, Administrator</h2>

            <p>
                Monitor MotherCare customers,
                nutrition products and application activities.
            </p>

        </div>

        <div class="mc-admin-welcome-icon">
            MC
        </div>

    </section>


    <%-- DASHBOARD STATISTICS --%>

    <section class="mc-admin-stat-grid">

        <a href="${pageContext.request.contextPath}/admin/dashboard?status=ALL#customer-management"
           class="mc-admin-stat-card mc-admin-blue">

            <span>Registered Customers</span>

            <strong>
                <c:out value="${totalCustomers}"/>
            </strong>

            <small>View all customers →</small>

        </a>


        <a href="${pageContext.request.contextPath}/admin/dashboard?status=ACTIVE#customer-management"
           class="mc-admin-stat-card mc-admin-green">

            <span>Active Customers</span>

            <strong>
                <c:out value="${activeCustomers}"/>
            </strong>

            <small>View active accounts →</small>

        </a>


        <a href="${pageContext.request.contextPath}/admin/dashboard?status=INACTIVE#customer-management"
           class="mc-admin-stat-card mc-admin-red">

            <span>Inactive Customers</span>

            <strong>
                <c:out value="${inactiveCustomers}"/>
            </strong>

            <small>View inactive accounts →</small>

        </a>


        <div class="mc-admin-stat-card mc-admin-purple">

            <span>Nutrition Products</span>

            <strong>
                <c:out value="${totalProducts}"/>
            </strong>

            <small>
                <c:out value="${activeProducts}"/>
                active products
            </small>

        </div>

    </section>


    <%-- CUSTOMER MANAGEMENT --%>

    <section class="mc-admin-panel"
             id="customer-management">

        <div class="mc-admin-panel-heading">

            <div>

                <h4>Registered Customers</h4>

                <p>
                    View and filter registered
                    MotherCare customer accounts.
                </p>

            </div>

            <span class="mc-admin-result-count">

                ${customers.size()} result(s)

            </span>

        </div>


        <%-- SEARCH AND FILTER --%>

        <form method="get"
              action="${pageContext.request.contextPath}/admin/dashboard#customer-management"
              class="mc-admin-filter-form">

            <div class="mc-admin-search-field">

                <label for="adminKeyword">
                    Search Customers
                </label>

                <input type="search"
                       id="adminKeyword"
                       name="keyword"
                       maxlength="100"
                       value="<c:out value='${keyword}'/>"
                       placeholder="Name, mobile or email"/>

            </div>


            <div class="mc-admin-status-field">

                <label for="adminStatus">
                    Account Status
                </label>

                <select name="status"
                        id="adminStatus">

                    <option value="ALL"
                        ${selectedStatus eq 'ALL'
                          ? 'selected' : ''}>

                        All Customers

                    </option>

                    <option value="ACTIVE"
                        ${selectedStatus eq 'ACTIVE'
                          ? 'selected' : ''}>

                        Active Customers

                    </option>

                    <option value="INACTIVE"
                        ${selectedStatus eq 'INACTIVE'
                          ? 'selected' : ''}>

                        Inactive Customers

                    </option>

                </select>

            </div>


            <button type="submit"
                    class="mc-admin-primary-btn">

                Search

            </button>


            <a href="${pageContext.request.contextPath}/admin/dashboard#customer-management"
               class="mc-admin-reset-btn">

                Reset

            </a>

        </form>


        <%-- CUSTOMER TABLE --%>

        <div class="mc-admin-table-wrapper">

            <table class="mc-admin-table">

                <thead>

                    <tr>

                        <th>User ID</th>

                        <th>Customer Name</th>

                        <th>Mobile Number</th>

                        <th>Email Address</th>

                        <th>Account Status</th>

                    </tr>

                </thead>

                <tbody>

                    <c:forEach var="customer"
                               items="${customers}">

                        <tr>

                            <td>

                                #<c:out value="${customer.userId}"/>

                            </td>

                            <td>

                                <strong>
                                    <c:out value="${customer.fullName}"/>
                                </strong>

                            </td>

                            <td>

                                <c:out value="${customer.mobileNumber}"/>

                            </td>

                            <td>

                                <c:out value="${customer.email}"/>

                            </td>

                            <td>

                                <c:choose>

                                    <c:when test="${customer.status eq 'ACTIVE'}">

                                        <span class="mc-admin-status-active">

                                            Active

                                        </span>

                                    </c:when>

                                    <c:when test="${customer.status eq 'INACTIVE'}">

                                        <span class="mc-admin-status-inactive">

                                            Inactive

                                        </span>

                                    </c:when>

                                    <c:otherwise>

                                        <c:out value="${customer.status}"/>

                                    </c:otherwise>

                                </c:choose>

                            </td>

                        </tr>

                    </c:forEach>


                    <c:if test="${empty customers}">

                        <tr>

                            <td colspan="5"
                                class="mc-admin-empty">

                                No matching customer records found.

                            </td>

                        </tr>

                    </c:if>

                </tbody>

            </table>

        </div>

    </section>


    <%-- QUICK MANAGEMENT --%>

    <section class="mc-admin-panel">

        <div class="mc-admin-panel-heading">

            <div>

                <h4>Application Management</h4>

                <p>
                    Manage MotherCare educational content.
                </p>

            </div>

        </div>


        <div class="mc-admin-management-grid">

            <div class="mc-admin-management-card">

                <h5>Nutrition Products</h5>

                <p>
                    Manage pregnancy and baby nutrition
                    products, images and purchase links.
                </p>

                <span class="mc-admin-pending">
                    Next implementation
                </span>

            </div>


            <div class="mc-admin-management-card">

                <h5>Pregnancy Food Planner</h5>

                <p>
                    Manage week-wise and day-wise
                    recommended food options.
                </p>

                <span class="mc-admin-pending">
                    Further testing required
                </span>

            </div>

        </div>

    </section>

</div>
