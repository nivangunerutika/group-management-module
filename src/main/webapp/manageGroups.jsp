<%@ page import="java.util.*,com.dao.GroupDAO,com.model.Group" %>
<html><body>
<link rel="stylesheet" href="css/style.css">
<h2>Manage Groups</h2>
<a href="addGroup.jsp">Add Group</a>
<table border="1">
<tr><th>Sr</th><th>Name</th><th>Status</th><th>Action</th></tr>
<%
GroupDAO dao = new GroupDAO();
List<Group> list = dao.getAllGroups();
int i=1;
for(Group g:list){
%>
<tr>
<td><%=i++%></td>
<td><%=g.getGroupName()%></td>
<td><%=g.isActive()?"Active":"Inactive"%></td>
<td>
<a href="toggleStatus?id=<%=g.getGroupId()%>&status=<%=!g.isActive()%>">
<%=g.isActive()?"Deactivate":"Activate"%>
</a>
</td>
</tr>
<%}%>
</table>
</body></html>