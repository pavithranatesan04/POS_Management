<html>
<body>
  <center> 
  <h2>Add Transaction</h2>
  <form action="MainServlet" method="post">
    <input type="hidden" name="operation" value="newRecord">
    Customer Name: <input type="text" name="customerName"><br><br>
    Item Name: <input type="text" name="itemName"><br><br>
    Date (yyyy-MM-dd): <input type="text" name="transDate"><br><br>
    Quantity: <input type="text" name="quantity"><br><br>
    Price: <input type="text" name="price"><br><br>
    Remarks: <input type="text" name="remarks"><br><br> <br>
    <input type="submit" value="Submit">
  </form>
  </center>
</body>
</html>