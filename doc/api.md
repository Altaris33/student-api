```
WAR filename
      ↓
context path
      ↓
/student-api


@WebServlet
      ↓
servlet mapping
      ↓
/api/students


HTTP GET
      ↓
HttpServlet
      ↓
doGet()


HttpServletRequest
      ↓
incoming information


HttpServletResponse
      ↓
outgoing information


HTTP response
      ↓
status + headers + body
```

