<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<meta charset="UTF-8">
<title>Registration_p2</title>
</head>
<body>
	<body style="background-color: #99edc3;">

	<nav style="background-color: #28a76d;">
		<div
			class="container-fluid d-flex align-items-center justify-content-between mt-5">

			<div class="d-flex align-items-center">
				<h2 class="h4 mb-2 mt-2 fw-bold text-white ms-2"> REGISTRATION cont..</h2>
			</div>		

		</div>
	</nav>

	<br />
	<br />
	<div class="row">
		<div class="col-4" style="margin-left: 10rem;">
			<form action="MyBasics" method="post">

				<div class="mb-3">
					<label for="fname" class="form-label">First name:</label> <input
						type="text" id="fname" name="fname" class="form-control" autocomplete="off" />
				</div>

				<div class="mb-3">
					<label for="mname" class="form-label">Middle name:</label> <input
						type="text" id="mname" name="mname" class="form-control" autocomplete="off" />
				</div>

				<div class="mb-3">
					<label for="lname" class="form-label">Last name:</label> <input
						type="text" id="lname" name="lname" class="form-control" autocomplete="off" />
				</div>
				<div class="mb-3">
					<label for="email" class="form-label">Email ID:</label> <input
						type="email" id="email" name="email" class="form-control" autocomplete="off"/>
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