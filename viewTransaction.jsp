<html>
<body>
  <center> 
  <h2>View Transaction</h2>
  <form action="MainServlet" method="post">
    <input type="hidden" name="operation" value="viewRecord">
    Customer Name: <input type="text" name="customerName"><br><br>
    Date (yyyy-MM-dd): <input type="text" name="transDate"><br><br>
    <input type="submit" value="Search">
  </form> 
  </center>
</body>
</html>