<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

        <!--HEADER-->
        <header class="l-header l-header-1 t-header-1">
          <div class="navbar navbar-ason">
            <div class="container-fluid">
              <div id="ason-navbar-collapse" class="collapse navbar-collapse">
                <ul class="nav navbar-nav">
                    <!-- <li>
						<a href="../admin/dashboard" style="color: white; font-family: poppins;"><span class="title">Home</span>
						</a>
					</li> -->
					<li>
						<a href="../admin/users" style="color: white; font-family: poppins;"><span class="title">Users</span>
						</a>
					</li>	
                  
                </ul>
                <ul class="nav navbar-nav navbar-right">
                  <li>
                    <!-- Profile Widget-->
                    <div class="widget-profile profile-in-header">
                      <button type="button" data-toggle="dropdown" class="btn dropdown-toggle"><span class="">${sessionScope.UserName} </span><img src="${ sessionScope.profiePicture.dPicture}" alt="Profile picture"/></button>
                      <ul role="menu" class="dropdown-menu">
                        <li><a href="../admin/changePassword"><i class="fa fa-cog"></i>Change Password</a></li>
                        <li class="lock"><a href="../logout"><i class="fa fa-lock"></i>Log Out</a></li>
                      </ul>
                    </div>
                  </li>
                </ul>
              </div>
            </div>
          </div>
          </header>