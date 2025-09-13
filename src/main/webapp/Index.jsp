<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<meta charset="UTF-8">
<title>Registration</title>
</head>
<body>
	<body style="background-color: #99edc3;">

	<nav style="background-color: #28a76d;">
		<div
			class="container-fluid d-flex align-items-center justify-content-between mt-5">

			<div class="d-flex align-items-center">
				<h2 class="h4 mb-2 mt-2 fw-bold text-white ms-2"> REGISTRATION</h2>
			</div>		

		</div>
	</nav>

	<br />
	<br />
	<div class="row">
		<div class="col-4" style="margin-left: 10rem;">
			<form action="MyIndex" method="post">

				<div class="mb-3">
					<label for="uname" class="form-label">User ID:</label> <input
						type="text" id="uname" name="uname" class="form-control" autocomplete="off" />
				</div>

				<div class="mb-3">
					<label for="pass" class="form-label">Password:</label> <input
						type="password" id="pass" name="pass" class="form-control" autocomplete="off"/>
				</div>

				<div class="mb-3">
					<label for="rtpass" class="form-label">Confirm Password:</label> <input
						type="password" id="rtpass" name="rtpass" class="form-control" autocomplete="off"/>
				</div>

				<div class="d-flex justify-content-center">
					<button class="btn btn-success">Submit</button>
				</div>

			</form>
		</div>

		<div class="col-8"></div>
	</div>
	
</body>
</html>