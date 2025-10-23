
       <%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!-- Page Summary Widget-->
        <div class="widget-page-summary">
          <div class="l-col-lg-4" style="width: 69em;">
            <h2 class="page-title">Welcome to <span> ${FirstName}<c:if test="${not empty MiddleName}"> ${MiddleName}</c:if> ${LastName}</span>.</h2>
            <h4 class="page-sub-title">Your <span id="rotating-text">Dashboard</span></h4><a href="#" class="page-summary-info-switcher"><i class="fa fa-bars"></i></a>
          </div>
          <div class="l-col-lg-8 page-summary-info">
            <div class="l-row">
              <!-- Page Summary Clock-->
              <div class="summary-time-status clock-wrapper l-col-md-8 l-col-sm-6">
                <div id="clock"></div>
              </div>
              <!-- Page Summary Weather-->
              <div class="summary-time-status weather-wrapper l-col-md-4 l-col-sm-6">
                <div id="weather">
                  <div class="l-span-sm-6 l-span-xs-12">
                    <div class="weather-location">India</div>
                    <div class="weather-description">Hyderabad</div>
                  </div>
                  <div class="l-span-sm-3 l-span-xs-9">
                    <div class="weather-temp">65°F</div>
                  </div>
                  <div class="l-span-sm-3 l-span-xs-3">
                    <div class="weather-icon"><i class="ac ac-0"></i></div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
            <div class="container-login100">
            <div class="row">
             <div class="col-md-12" style="text-align: center;">
             <h1 style="font-family: poppins; font-size: 24px;">ClinIV Signature Application</h1>
             </div>
            </div>
          </div>
   