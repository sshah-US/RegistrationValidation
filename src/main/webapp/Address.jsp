<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">
<meta charset="UTF-8">
<title>Registration_p3</title>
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
	<form action="MyAddress" method="post">
		
		<div class="row">
			<div class="col-6" style="padding-left: 2rem;">
				<div class="mb-3">
					<label for="address" class="form-label">Address:</label>
					<input type="text" id="address" name="address" class="form-control" autocomplete="off"/>
				</div>

				<div class="mb-3">
					<label for="city" class="form-label">City:</label>
					<input type="text" id="city" name="city" class="form-control" autocomplete="off"/>
				</div>
			</div>

			<div class="col-6" style="padding-right: 2rem;">
				<div class="mb-3">
					<label for="state" class="form-label">State:</label>
					<input type="text" id="state" name="state" class="form-control" autocomplete="off"/>
				</div>

				<div class="mb-3">
					<label for="country" class="form-label">Country:</label>
					<input type="text" id="country" name="country" class="form-control" autocomplete="off"/>
				</div>
			</div>
			<div class="col-6 ms-4" style="padding-right: 2rem;">
				<div class="mb-3">
					<label for="zipcode" class="form-label">Zip Code:</label>
					<input type="text" id="zipcode" name="zipcode" class="form-control" autocomplete="off"/>
				</div>
			</div>
		</div>

		<div class="d-flex justify-content-center mt-3">
			<button type="submit" class="btn btn-success">Submit</button>
		</div>
	</form>
	
</body>
</html>