
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:url var="saveUrl" value="/admin/products/save">
    <c:param name="${_csrf.parameterName}" value="${_csrf.token}" />
</c:url>

<div class="mc-product-admin">

    <h2>Nutrition Product Management</h2>
    <p>Add and manage food products for MotherCare customers.</p>

    <!-- Success and Error Messages -->
    <c:if test="${not empty successMessage}">
        <div class="mp-success" role="status">
            <c:out value="${successMessage}" />
        </div>
    </c:if>

    <c:if test="${not empty errorMessage}">
        <div class="mp-error" role="alert">
            <c:out value="${errorMessage}" />
        </div>
    </c:if>

    <!-- Add / Edit Product Form -->
    <section class="mp-panel">

        <h3>
            ${empty editingProduct ? 'Add Food Product' : 'Edit Food Product'}
        </h3>

        <form method="post"
              action="<c:out value='${saveUrl}'/>"
              enctype="multipart/form-data">

            <input type="hidden"
                   name="productId"
                   value="${editingProduct.productId}">

            <div class="mp-grid">

                <label>
                    Product name *
                    <input name="productName"
                           required
                           maxlength="120"
                           value="<c:out value='${editingProduct.productName}'/>"
                           placeholder="Fresh apples">
                </label>

                <label>
                    Food category *
                    <select name="category" required>
                        <option value="">Select category</option>

                        <c:forTokens
                            items="Fruits,Vegetables,Grains and Cereals,Pulses and Legumes,Dairy Products,Nuts and Seeds,Protein Foods,Baby Foods,Healthy Snacks"
                            delims=","
                            var="cat">

                            <option value="${cat}"
                                ${editingProduct.category eq cat ? 'selected' : ''}>
                                ${cat}
                            </option>

                        </c:forTokens>
                    </select>
                </label>

                <label>
                    Nutrition audience *
                    <select name="audience" required>
                        <option value="">Select audience</option>

                        <c:forTokens
                            items="PREGNANCY,BABY,BOTH"
                            delims=","
                            var="aud">

                            <option value="${aud}"
                                ${editingProduct.audience eq aud ? 'selected' : ''}>
                                ${aud}
                            </option>

                        </c:forTokens>
                    </select>
                </label>

                <label>
                    Retailer *
                    <input name="retailerName"
                           required
                           maxlength="40"
                           value="<c:out value='${editingProduct.retailerName}'/>"
                           placeholder="BigBasket, Blinkit, Zepto">
                </label>

            </div>

            <label>
                Description and safety guidance
                <textarea name="description"
                          maxlength="1000"
                          rows="4"
                          placeholder="Benefits, suitable age, preparation and allergy guidance"><c:out value="${editingProduct.description}"/></textarea>
            </label>

            <label>
                Purchase link *
                <input type="url"
                       name="purchaseUrl"
                       required
                       maxlength="1000"
                       value="<c:out value='${editingProduct.purchaseUrl}'/>"
                       placeholder="https://...">
            </label>

            <!-- Image Upload -->
            <div id="mpPaste"
                 class="mp-upload"
                 tabindex="0"
                 aria-label="Paste product image here">

                <strong>Upload or paste a product image</strong>

                <p>Choose a file, or focus this area and press Ctrl + V.</p>

                <input type="file"
                       id="mpImage"
                       name="image"
                       accept="image/jpeg,image/png,image/webp"
                       ${empty editingProduct ? 'required' : ''}>

                <p>JPG, PNG or WEBP, up to 5 MB.</p>

                <img id="mpPreview"
                     alt="Product image preview"
                     <c:if test="${not empty editingProduct}">
                         src="<c:out value='${pageContext.request.contextPath}${editingProduct.imagePath}'/>"
                     </c:if>
                     ${empty editingProduct ? 'hidden' : ''}>

                <p id="mpMessage" role="status"></p>

            </div>

            <!-- Form Actions -->
            <div class="mp-actions">

                <a class="mp-secondary"
                   href="${pageContext.request.contextPath}/admin/products">
                    Cancel / Clear
                </a>

                <button class="mp-primary" type="submit">
                    Save Product
                </button>

            </div>

        </form>

    </section>

    <!-- Uploaded Products Table -->
    <section class="mp-panel">

        <h3>Uploaded Food Products</h3>

        <div class="mp-table-wrap">

            <table>
                <thead>
                    <tr>
                        <th>Image</th>
                        <th>Product</th>
                        <th>Audience</th>
                        <th>Retailer</th>
                        <th>Status</th>
                        <th>Actions</th>
                    </tr>
                </thead>

                <tbody>

                    <c:forEach items="${products}" var="product">

                        <tr>

                            <td>
                                <img class="mp-thumb"
                                     src="<c:out value='${pageContext.request.contextPath}${product.imagePath}'/>"
                                     alt="">
                            </td>

                            <td>
                                <strong>
                                    <c:out value="${product.productName}" />
                                </strong>
                                <br>
                                <c:out value="${product.category}" />
                            </td>

                            <td>
                                <c:out value="${product.audience}" />
                            </td>

                            <td>
                                <a href="<c:out value='${product.purchaseUrl}'/>"
                                   target="_blank"
                                   rel="noopener noreferrer">
                                    <c:out value="${product.retailerName}" />
                                </a>
                            </td>

                            <td>
                                <span class="${product.active ? 'mp-active' : 'mp-inactive'}">
                                    ${product.deleted ? 'Deleted' : (product.active ? 'Active' : 'Inactive')}
                                </span>
                            </td>

                            <td>

                                <c:if test="${not product.deleted}">

                                    <a href="${pageContext.request.contextPath}/admin/products?editId=${product.productId}">
                                        Edit
                                    </a>

                                    <!-- Activate / Deactivate -->
                                    <form method="post"
                                          action="${pageContext.request.contextPath}/admin/products/${product.productId}/status">

                                        <input type="hidden"
                                               name="${_csrf.parameterName}"
                                               value="${_csrf.token}">

                                        <input type="hidden"
                                               name="active"
                                               value="${not product.active}">

                                        <button type="submit" class="mp-secondary">
                                            ${product.active ? 'Deactivate' : 'Activate'}
                                        </button>

                                    </form>

                                    <!-- Soft Delete -->
                                    <form method="post"
                                          action="${pageContext.request.contextPath}/admin/products/${product.productId}/delete"
                                          onsubmit="return confirm('Hide and soft-delete this product?');">

                                        <input type="hidden"
                                               name="${_csrf.parameterName}"
                                               value="${_csrf.token}">

                                        <button class="mp-secondary" type="submit">
                                            Delete
                                        </button>

                                    </form>

                                </c:if>

                                <!-- Restore Deleted Product -->
                                <c:if test="${product.deleted}">

                                    <form method="post"
                                          action="${pageContext.request.contextPath}/admin/products/${product.productId}/restore">

                                        <input type="hidden"
                                               name="${_csrf.parameterName}"
                                               value="${_csrf.token}">

                                        <button class="mp-secondary" type="submit">
                                            Restore
                                        </button>

                                    </form>

                                </c:if>

                            </td>

                        </tr>

                    </c:forEach>

                    <c:if test="${empty products}">
                        <tr>
                            <td colspan="6">
                                No food products uploaded yet.
                            </td>
                        </tr>
                    </c:if>

                </tbody>
            </table>

        </div>

    </section>

</div>

<style>
.mc-product-admin {
    padding: 24px;
    color: #23415e;
    background: #f4f8fc;
}

.mp-panel {
    background: white;
    border: 1px solid #dce7f1;
    border-radius: 14px;
    padding: 24px;
    margin: 20px 0;
}

.mp-grid {
    display: grid;
    grid-template-columns: repeat(2, minmax(0, 1fr));
    gap: 16px;
}

.mp-panel label {
    display: block;
    font-weight: 600;
    margin-bottom: 14px;
}

.mp-panel input:not([type=hidden]),
.mp-panel select,
.mp-panel textarea {
    display: block;
    width: 100%;
    box-sizing: border-box;
    padding: 10px;
    border: 1px solid #c8d8e8;
    border-radius: 8px;
    margin-top: 6px;
    font: inherit;
}

.mp-upload {
    border: 2px dashed #92b5d6;
    border-radius: 12px;
    padding: 20px;
    text-align: center;
    background: #f7fbff;
}

.mp-upload:focus {
    outline: 3px solid #2479c6;
}

.mp-upload img {
    max-width: 100%;
    max-height: 220px;
    object-fit: contain;
    margin: 12px auto;
}

.mp-actions {
    display: flex;
    justify-content: flex-end;
    gap: 12px;
    margin-top: 18px;
}

.mp-primary,
.mp-secondary {
    display: inline-block;
    padding: 9px 15px;
    border: 1px solid #2479c6;
    border-radius: 8px;
    cursor: pointer;
    text-decoration: none;
}

.mp-primary {
    background: #2479c6;
    color: white;
}

.mp-secondary {
    background: white;
    color: #174f89;
}

.mp-table-wrap {
    overflow: auto;
}

.mp-panel table {
    width: 100%;
    min-width: 650px;
    border-collapse: collapse;
}

.mp-panel th,
.mp-panel td {
    padding: 12px;
    text-align: left;
    border-bottom: 1px solid #e2eaf2;
}

.mp-panel th {
    background: #edf4fb;
}

.mp-thumb {
    width: 64px;
    height: 64px;
    object-fit: contain;
}

.mp-active,
.mp-success {
    color: #17683e;
    background: #e4f5eb;
    padding: 8px;
    border-radius: 6px;
}

.mp-inactive,
.mp-error {
    color: #a33131;
    background: #fce8e8;
    padding: 8px;
    border-radius: 6px;
}

@media (max-width: 650px) {
    .mp-grid {
        grid-template-columns: 1fr;
    }

    .mc-product-admin,
    .mp-panel {
        padding: 12px;
    }
}
</style>

<script>
(function () {

    const input = document.getElementById('mpImage');
    const area = document.getElementById('mpPaste');
    const preview = document.getElementById('mpPreview');
    const message = document.getElementById('mpMessage');

    let objectUrl;

    const types = [
        'image/jpeg',
        'image/png',
        'image/webp'
    ];

    function valid(file) {
        return file &&
            types.includes(file.type) &&
            file.size <= 5 * 1024 * 1024 &&
            file.size > 0;
    }

    function show(file) {

        if (objectUrl) {
            URL.revokeObjectURL(objectUrl);
        }

        objectUrl = URL.createObjectURL(file);

        preview.src = objectUrl;
        preview.hidden = false;

        message.textContent = file.name + ' selected.';
    }

    // File Selection
    input.addEventListener('change', function () {

        const file = input.files[0];

        if (!file) {
            return;
        }

        if (!valid(file)) {
            input.value = '';
            message.textContent =
                'Choose a JPG, PNG or WEBP image up to 5 MB.';
            return;
        }

        show(file);

    });

    // Clipboard Image Paste
    area.addEventListener('paste', function (event) {

        const item = Array.from(event.clipboardData.items)
            .find(i => i.kind === 'file' && i.type.startsWith('image/'));

        if (!item) {
            return;
        }

        event.preventDefault();

        const blob = item.getAsFile();

        if (!valid(blob)) {
            message.textContent =
                'Unsupported image or image exceeds 5 MB.';
            return;
        }

        try {

            const ext = {
                'image/jpeg': 'jpg',
                'image/png': 'png',
                'image/webp': 'webp'
            }[blob.type];

            const file = new File(
                [blob],
                'clipboard.' + ext,
                { type: blob.type }
            );

            const transfer = new DataTransfer();

            transfer.items.add(file);
            input.files = transfer.files;

            show(file);

        } catch (e) {

            message.textContent =
                'Clipboard upload is unavailable. Save the image and choose the file instead.';

        }

    });

})();
</script>
