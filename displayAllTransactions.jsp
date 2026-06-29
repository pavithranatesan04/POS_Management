<%@ page import="com.wipro.pos.bean.PosBean, java.util.List" %>
<html>
<body>
  <center> 
  <h2>All Transactions</h2>
  <%
    String msg = (String) request.getAttribute("message");
    List<PosBean> list = (List<PosBean>) request.getAttribute("list");
    if (msg != null) {
  %>
      <p><%= msg %></p>
  <% } else if (list != null) {
      for (PosBean b : list) { %>
        <p>----- Record -----</p>
        <p>Trans ID: <%= b.getTransId() %></p>
        <p>Customer: <%= b.getCustomerName() %></p>
        <p>Item: <%= b.getItemName() %></p>
        <p>Date: <%= b.getTransDate() %></p>
        <p>Quantity: <%= b.getQuantity() %></p>
        <p>Price: <%= b.getPrice() %></p>
        <p>Total: <%= b.getTotalAmount() %></p>
        <p>Remarks: <%= b.getRemarks() %></p>
  <%  } } %>
  </center>
</body>
</html>