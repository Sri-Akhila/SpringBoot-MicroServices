<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Home</title>
</head>
<body>
	<center>
    <form action="addAlien">
		<input type="text" name="aid" placeholder="Id"><br>
		<input type="text" name="aname" placeholder="Name"><br>
		<input type="text" name="tech" placeholder="Technology"><br>
		<input type="submit">
	</form>
	</center>
	
	<center>
		<form action="getAlien">
			<input type="text" name="aid" placeholder="getId"><br>
			<input type="submit">
		</form>
	</center>
	
	<center>
		<form action="deleteAlien">
		<input type="text" name="aid" placeholder="deleteId"><br>
		<input type="submit">
		</form>
	</center>
	
	<center>
			<form action="updateAlien">
			<input type="text" name="aid" placeholder="updateId"><br>
			<input type="text" name="aname" placeholder="updatename"><br>
			<input type="text" name="tech" placeholder="updatetech"><br>
			<input type="submit">
			</form>
		</center>
	
</body>
</html>