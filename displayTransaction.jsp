<%@ page import="com.wipro.pos.bean.PosBean" %>
<html>
<body>
  <center> 
  <h2>Transaction Details</h2>
  <%
    String msg = (String) request.getAttribute("message");
    PosBean bean = (PosBean) request.getAttribute("bean");
    if (msg != null) {
  %>
      <p><%= msg %></p>
  <% } else if (bean != null) { %>
      <p>Trans ID: <%= bean.getTransId() %></p>
      <p>Customer: <%= bean.getCustomerName() %></p>
      <p>Item: <%= bean.getItemName() %></p>
      <p>Date: <%= bean.getTransDate() %></p>
      <p>Quantity: <%= bean.getQuantity() %></p>
      <p>Price: <%= bean.getPrice() %></p>
      <p>Total: <%= bean.getTotalAmount() %></p>
      <p>Remarks: <%= bean.getRemarks() %></p>
  <% } %>
  </center>
</body>
</html>