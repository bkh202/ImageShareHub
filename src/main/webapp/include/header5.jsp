
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1">
<meta name="description" content="">
<meta name="author" content="">
<link rel="shortcut icon" href="assets/ico/favicon.ico">

<title>
	<%
	if (request.getAttribute("title") == null) {
		out.print("UploadImage");
	} else {
		out.print(request.getAttribute("title"));
	}
	%>
</title>

<!-- Bootstrap core CSS -->
<link href="assets/css/bootstrap.css" rel="stylesheet">
<!-- Custom styles -->
<link href="assets/css/header.css" rel="stylesheet">

<link href="assets/css/font-awesome.min.css" rel="stylesheet">

<!-- HTML5 shim and Respond.js IE8 support -->
<!--[if lt IE 9]>
    <script src="https://oss.maxcdn.com/libs/html5shiv/3.7.0/html5shiv.js"></script>
    <script src="https://oss.maxcdn.com/libs/respond.js/1.4.2/respond.min.js"></script>
  <![endif]-->
<script src="assets/js/modernizr.js"></script>
</head>

<body>

	<!-- Fixed navbar -->
	<nav class="navbar navbar-default navbar-fixed-top" role="navigation">
		<div class="container">
			<div class="navbar-header">
				<button type="button" class="navbar-toggle" data-toggle="collapse"
					data-target=".navbar-collapse">
					<span class="sr-only">Toggle navigation</span> <span
						class="icon-bar"></span> <span class="icon-bar"></span> <span
						class="icon-bar"></span>
				</button>
				<a class="navbar-brand"
					href="#">ImageShareHub</a>
			</div>

			<div class="navbar-collapse collapse">
				<ul class="nav navbar-nav navbar-right">
					<li><a
						href="#">HOME</a></li>
					<li><a
						href="${pageContext.request.contextPath}/site?action=login">LOGIN</a></li>
					<li><a
						href="${pageContext.request.contextPath}/site?action=signup">SIGN
							UP</a></li>
					<li><a
						href="${pageContext.request.contextPath}/site?action=login">DASHBOARD
							</a></li>

				</ul>
			</div>
		</div>
	</nav>

</body>
</html>
