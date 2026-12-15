<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div class="container-fluid mc-nutrition-page">

    <%-- =====================================
         PAGE HEADER
    ====================================== --%>

    <section class="mc-nutrition-hero">

        <span class="mc-nutrition-eyebrow">
            MOTHERCARE HEALTH & WELLNESS
        </span>

        <h2>Nutrition & Healthy Eating</h2>

        <p>
            Discover general nutrition guidance for a healthy
            pregnancy and your baby's first year.
        </p>

        <div class="mc-nutrition-tags">
            <span>Pregnancy Nutrition</span>
            <span>Baby Nutrition</span>
            <span>0–12 Months</span>
        </div>

    </section>


    <%-- =====================================
         NUTRITION NAVIGATION
    ====================================== --%>

    <section class="mc-nutrition-section">

        <h4>Explore Nutrition</h4>

        <p class="text-muted">
            Choose the nutrition information you want to explore.
        </p>

        <div class="row g-3">

            <div class="col-md-6">

                <a href="#pregnancyNutrition"
                   class="mc-nutrition-navigation-card">

                    <div class="mc-nutrition-icon">
                        🤰
                    </div>

                    <div>
                        <h5>Pregnancy Nutrition</h5>

                        <p>
                            Balanced foods, important nutrients
                            and safe eating during pregnancy.
                        </p>

                        <span>Explore Pregnancy Nutrition →</span>
                    </div>

                </a>

            </div>


            <div class="col-md-6">

                <a href="#babyNutrition"
                   class="mc-nutrition-navigation-card">

                    <div class="mc-nutrition-icon">
                        👶
                    </div>

                    <div>
                        <h5>Baby Nutrition</h5>

                        <p>
                            General feeding guidance for babies
                            from birth to 12 months.
                        </p>

                        <span>Explore Baby Nutrition →</span>
                    </div>

                </a>

            </div>

        </div>

    </section>


    <%-- =====================================
         PREGNANCY NUTRITION
    ====================================== --%>

    <section class="mc-nutrition-section"
             id="pregnancyNutrition">

        <div class="mc-nutrition-section-heading">

            <div>
                <span class="mc-nutrition-eyebrow">
                    FOR EXPECTING MOTHERS
                </span>

                <h3>Pregnancy Nutrition</h3>

                <p>
                    A varied, balanced diet helps support
                    your health during pregnancy.
                </p>
            </div>

            <div class="mc-nutrition-heading-icon">
                🤰
            </div>

        </div>


        <%-- Important food groups --%>

        <div class="row g-3">

            <div class="col-md-6 col-xl-4">

                <div class="mc-nutrition-card">

                    <div class="mc-food-icon">🥬</div>

                    <h5>Vegetables & Fruits</h5>

                    <p>
                        Include a variety of colourful vegetables
                        and fruits in your daily meals.
                    </p>

                    <div class="mc-food-examples">
                        <strong>Examples</strong>

                        <p>
                            Spinach, carrots, tomatoes,
                            oranges, apples and bananas.
                        </p>
                    </div>

                </div>

            </div>


            <div class="col-md-6 col-xl-4">

                <div class="mc-nutrition-card">

                    <div class="mc-food-icon">🌾</div>

                    <h5>Whole Grains</h5>

                    <p>
                        Choose whole grains and fibre-rich
                        foods as part of balanced meals.
                    </p>

                    <div class="mc-food-examples">
                        <strong>Examples</strong>

                        <p>
                            Brown rice, oats, whole wheat
                            and millets.
                        </p>
                    </div>

                </div>

            </div>


            <div class="col-md-6 col-xl-4">

                <div class="mc-nutrition-card">

                    <div class="mc-food-icon">🥚</div>

                    <h5>Protein-Rich Foods</h5>

                    <p>
                        Include suitable protein sources
                        to support your nutritional needs.
                    </p>

                    <div class="mc-food-examples">
                        <strong>Examples</strong>

                        <p>
                            Lentils, beans, fully cooked eggs,
                            chicken and fish.
                        </p>
                    </div>

                </div>

            </div>


            <div class="col-md-6 col-xl-4">

                <div class="mc-nutrition-card">

                    <div class="mc-food-icon">🥛</div>

                    <h5>Calcium-Rich Foods</h5>

                    <p>
                        Include calcium-rich foods to support
                        bone and dental health.
                    </p>

                    <div class="mc-food-examples">
                        <strong>Examples</strong>

                        <p>
                            Pasteurised milk, curd,
                            paneer and fortified alternatives.
                        </p>
                    </div>

                </div>

            </div>


            <div class="col-md-6 col-xl-4">

                <div class="mc-nutrition-card">

                    <div class="mc-food-icon">🫘</div>

                    <h5>Iron & Folate Sources</h5>

                    <p>
                        Include foods that provide iron
                        and folate as part of your diet.
                    </p>

                    <div class="mc-food-examples">
                        <strong>Examples</strong>

                        <p>
                            Lentils, beans, leafy vegetables
                            and well-cooked meat.
                        </p>
                    </div>

                </div>

            </div>


            <div class="col-md-6 col-xl-4">

                <div class="mc-nutrition-card">

                    <div class="mc-food-icon">💧</div>

                    <h5>Hydration</h5>

                    <p>
                        Drink water regularly and follow
                        your healthcare provider's advice.
                    </p>

                    <div class="mc-food-examples">
                        <strong>Daily habit</strong>

                        <p>
                            Keep drinking water available
                            throughout your day.
                        </p>
                    </div>

                </div>

            </div>

        </div>


        <%-- Foods to be careful about --%>

        <div class="mc-food-safety-card">

            <h5>
                <span>⚠️</span>
                Pregnancy Food Safety
            </h5>

            <p>
                Some foods require special care during pregnancy.
            </p>

            <ul>

                <li>
                    Avoid alcohol during pregnancy.
                </li>

                <li>
                    Avoid raw or undercooked meat, seafood
                    and eggs.
                </li>

                <li>
                    Avoid unpasteurised milk and dairy products.
                </li>

                <li>
                    Wash fruits and vegetables thoroughly.
                </li>

                <li>
                    Choose fish with lower mercury levels
                    and follow local medical guidance.
                </li>

                <li>
                    Discuss caffeine intake, supplements
                    and dietary restrictions with your
                    healthcare provider.
                </li>

            </ul>

        </div>

    </section>


    <%-- =====================================
         BABY NUTRITION
    ====================================== --%>

    <section class="mc-nutrition-section"
             id="babyNutrition">

        <div class="mc-nutrition-section-heading">

            <div>
                <span class="mc-nutrition-eyebrow">
                    FOR YOUR LITTLE ONE
                </span>

                <h3>Baby Nutrition – 0 to 12 Months</h3>

                <p>
                    Explore general feeding guidance
                    for different stages of your baby's first year.
                </p>
            </div>

            <div class="mc-nutrition-heading-icon">
                👶
            </div>

        </div>


        <%-- BABY AGE SELECTOR --%>

        <div class="mc-baby-age-heading">
            Baby Nutrition by Age
        </div>


        <div class="row g-3">

            <%-- 0 TO 6 MONTHS --%>

            <div class="col-md-6">

                <div class="mc-baby-age-card">

                    <div class="mc-baby-age-top">

                        <span class="mc-age-badge">
                            0–6 MONTHS
                        </span>

                        <span class="mc-baby-icon">🍼</span>

                    </div>

                    <h5>Early Infant Feeding</h5>

                    <p>
                        Breast milk is recommended as the
                        exclusive source of nutrition during
                        the first six months.
                    </p>

                    <h6>General guidance</h6>

                    <ul>
                        <li>
                            Breastfeed exclusively when possible.
                        </li>

                        <li>
                            Feed according to the baby's hunger cues.
                        </li>

                        <li>
                            If breast milk is not used, discuss
                            appropriate infant formula with
                            a healthcare professional.
                        </li>

                        <li>
                            Do not introduce water or solid foods
                            before around six months unless
                            medically advised.
                        </li>
                    </ul>

                </div>

            </div>


            <%-- 6 TO 8 MONTHS --%>

            <div class="col-md-6">

                <div class="mc-baby-age-card">

                    <div class="mc-baby-age-top">

                        <span class="mc-age-badge">
                            6–8 MONTHS
                        </span>

                        <span class="mc-baby-icon">🥣</span>

                    </div>

                    <h5>Beginning Complementary Foods</h5>

                    <p>
                        Around six months, suitable babies
                        can begin complementary foods while
                        continuing breast milk or formula.
                    </p>

                    <h6>General food examples</h6>

                    <ul>
                        <li>
                            Soft, thick mashed vegetables.
                        </li>

                        <li>
                            Iron-rich foods such as mashed lentils.
                        </li>

                        <li>
                            Mashed fruits such as banana.
                        </li>

                        <li>
                            Well-cooked and appropriately mashed
                            egg or other suitable protein foods.
                        </li>
                    </ul>

                    <div class="mc-baby-frequency">
                        WHO general guidance: 2–3 complementary
                        meals daily between 6 and 8 months.
                    </div>

                </div>

            </div>


            <%-- 9 TO 11 MONTHS --%>

            <div class="col-md-6">

                <div class="mc-baby-age-card">

                    <div class="mc-baby-age-top">

                        <span class="mc-age-badge">
                            9–11 MONTHS
                        </span>

                        <span class="mc-baby-icon">🍲</span>

                    </div>

                    <h5>Growing Food Variety</h5>

                    <p>
                        Gradually introduce more food variety
                        and suitable textures as your baby develops.
                    </p>

                    <h6>General food examples</h6>

                    <ul>
                        <li>
                            Soft, finely chopped vegetables.
                        </li>

                        <li>
                            Soft rice and lentil preparations.
                        </li>

                        <li>
                            Mashed or finely chopped fruits.
                        </li>

                        <li>
                            Suitable soft finger foods
                            with close supervision.
                        </li>
                    </ul>

                    <div class="mc-baby-frequency">
                        WHO general guidance: 3–4 complementary
                        meals daily between 9 and 11 months.
                    </div>

                </div>

            </div>


            <%-- AROUND 12 MONTHS --%>

            <div class="col-md-6">

                <div class="mc-baby-age-card">

                    <div class="mc-baby-age-top">

                        <span class="mc-age-badge">
                            AROUND 12 MONTHS
                        </span>

                        <span class="mc-baby-icon">🍽️</span>

                    </div>

                    <h5>Moving Towards Family Foods</h5>

                    <p>
                        Many babies can gradually move towards
                        suitable family foods around their first
                        birthday.
                    </p>

                    <h6>General food examples</h6>

                    <ul>
                        <li>
                            Soft, appropriately cut family foods.
                        </li>

                        <li>
                            Vegetables, fruits and grains.
                        </li>

                        <li>
                            Suitable protein-rich foods.
                        </li>

                        <li>
                            Continue breastfeeding if desired
                            and appropriate.
                        </li>
                    </ul>

                    <div class="mc-baby-frequency">
                        Discuss feeding transitions and milk choices
                        with your child's healthcare professional.
                    </div>

                </div>

            </div>

        </div>


        <%-- BABY FOOD SAFETY --%>

        <div class="mc-food-safety-card mc-baby-safety">

            <h5>
                <span>🛡️</span>
                Important Baby Feeding Safety
            </h5>

            <ul>

                <li>
                    Never give honey to babies younger than
                    12 months.
                </li>

                <li>
                    Avoid choking hazards such as whole nuts,
                    whole grapes and hard raw vegetables.
                </li>

                <li>
                    Keep food textures suitable for the baby's
                    developmental ability.
                </li>

                <li>
                    Always supervise your baby while eating.
                </li>

                <li>
                    Prepare food hygienically using clean hands
                    and utensils.
                </li>

                <li>
                    Never force-feed your baby.
                </li>

                <li>
                    Ask a pediatrician about allergies,
                    growth concerns and feeding difficulties.
                </li>

            </ul>

        </div>

    </section>


<!-- =========================================
     RECOMMENDED FOOD PRODUCTS
========================================= -->

<section class="mc-nutrition-section"
         id="recommendedProducts">

    <div class="mc-nutrition-section-heading">

        <div>
            <span class="mc-nutrition-eyebrow">
                MOTHERCARE FOOD PRODUCTS
            </span>

            <h3>Recommended Food Products</h3>

            <p>
                Explore food products shared by MotherCare.
                Select a retailer link to view the product
                on the retailer's website.
            </p>
        </div>

        <div class="mc-nutrition-heading-icon">
            🛒
        </div>

    </div>

    <div class="row g-3">

        <c:forEach var="product" items="${foodProducts}">

            <div class="col-md-6 col-xl-4">

                <div class="mc-nutrition-card h-100">

                    <img
                        src="${pageContext.request.contextPath}${product.imagePath}"
                        alt="Food product"
                        class="w-100"
                        style="height:190px;object-fit:cover;border-radius:12px;"
                    />

                    <div class="mt-3">

                        <span class="badge bg-primary-subtle text-primary">
                            <c:out value="${product.category}"/>
                        </span>

                        <h5 class="mt-2">
                            <c:out value="${product.productName}"/>
                        </h5>

                        <p>
                            <c:out value="${product.description}"/>
                        </p>

                        <small class="text-muted">
                            For:
                            <c:out value="${product.audience}"/>
                        </small>

                        <div class="mt-3">

                            <a
                                href="<c:out value='${product.purchaseUrl}'/>"
                                target="_blank"
                                rel="noopener noreferrer"
                                class="btn btn-primary w-100">

                                View on
                                <c:out value="${product.retailerName}"/>
                                →

                            </a>

                        </div>

                    </div>

                </div>

            </div>

        </c:forEach>

        <c:if test="${empty foodProducts}">

            <div class="col-12">

                <div class="alert alert-light border">
                    New food products will be displayed here
                    when they are added by the MotherCare team.
                </div>

            </div>

        </c:if>

    </div>

    <p class="small text-muted mt-3">
        MotherCare provides product discovery links only.
        Product availability, price, delivery and purchase
        are managed by the external retailer.
        Check product ingredients, suitability and safety
        before purchasing.
    </p>

</section>


    <%-- =====================================
         MEDICAL DISCLAIMER
    ====================================== --%>

    <section class="mc-nutrition-disclaimer">

        <strong>Important Medical Disclaimer</strong>

        <p>
            MotherCare provides general educational nutrition
            information. Every pregnancy and baby is different.
            Individual dietary needs, allergies, medical conditions
            and feeding requirements should be assessed by a
            qualified healthcare professional.

            This information does not replace medical advice,
            diagnosis or treatment.
        </p>

    </section>

</div>
