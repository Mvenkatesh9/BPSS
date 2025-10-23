
<%@page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<c:if test="${not empty  deviceMsg}">
	<div class="notificationmsg">${deviceMsg}</div>
</c:if>

<div class="l-page-header">
	<h2 class="l-page-title">
		<span>Users</span>
	</h2>
	<!--BREADCRUMB-->
	<ul class="breadcrumb t-breadcrumb-page">
		<li><a href="javascript:void(0)">Home</a></li>
		<li class="active">Users</li>
	</ul>
</div>
<div class="l-box no-border" oncontextmenu="return false">
	<div class="l-box l-spaced-bottom">
		<div id="tables" class="resp-tabs-skin-1">
			<ul class="resp-tabs-list">
				<li id="nlist">Users List</li>
				<li id="vscrollTable">Create New User</li>
			</ul>

			<div class="resp-tabs-container">

				<div class="l-box">
					<div class="l-box-header">
						<h2 class="l-box-title">
							<span>Users</span> Table
						</h2>
					</div>
					<div class="l-box-body">
						<table id="dataTableId" cellspacing="0" width="100%"
							class="display">
							<thead>
								<tr>
									<th>User Name</th>
									<th>Email</th>
									<th>Phone</th>
									<th>Location</th>
									<th>Created Date Time</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="userList" items="${userList}">
									<tr>
										<td>${userList.firstname}</td>
										<td>${userList.email}</td>
										<td>${docsList.phone}</td>
										<td>${docsList.addLine1},${docsList.addLine2},
											${docsList.city}, ${docsList.state}</td>
										<td>${docsList.createdDate}</td>
								</c:forEach>
							</tbody>
						</table>
					</div>

				</div>

				<div class="l-row l-spaced-bottom">
					<div class="l-box">
						<div class="l-box-header">
							<h2 class="l-box-title">
								<span>Create </span> New User
							</h2>
						</div>
						<div class="l-box-body l-spaced">
							<form id="createDocument" class="form-horizontal validate"
								role="form" action="../admin/createNewUser" method="post"
								enctype="multipart/form-data">

								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">First
											Name<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="text" class="form-control" required="required"
												name="fName" id="fName">
										</div>
									</div>
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Last
											Name<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="text" class="form-control" required="required"
												name="lName" id="lName">
										</div>
									</div>
								</div>

								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Address
											Line 1 <font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="text" class="form-control" required="required"
												name="addLine1" id="addLine1">
										</div>
									</div>
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Address
											Line 2<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="text" class="form-control" required="required"
												name="addLine2" id="addLine2">
										</div>
									</div>
								</div>
								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">City
											<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="text" class="form-control" required="required"
												name="city" id="city">
										</div>
									</div>
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">State<font
											color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="text" class="form-control" required="required"
												name="state" id="state">
										</div>
									</div>
								</div>
								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Email
											<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="email" class="form-control" required="required"
												name="email" id="email">
										</div>
									</div>
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Phone<font
											color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="number" class="form-control" required="required"
												name="phone" id="phone">
										</div>
									</div>
								</div>
								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Password
											<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="password" class="form-control"
												required="required" name="password" id="password">
										</div>
									</div>
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="title">Re-enter
											Password<font color="red">*</font>
										</label>
										<div class="col-sm-8">
											<input type="password" class="form-control"
												required="required" name="cnfPassword" id="cnfPassword">
										</div>
									</div>
								</div>
								<div class="form-group row">
									<div class="col-sm-6">
										<label class="col-sm-4 control-label" for="basicSelect"></label>
										<div class="col-sm-8">
											<button type="submit" class="btn btn-green"
												id="createDocument" name="buttonName" value="Create"
												form="createDocument">Create</button>
										</div>
									</div>
								</div>
							</form>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>


