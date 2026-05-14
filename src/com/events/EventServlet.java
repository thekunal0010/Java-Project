package com.events;

import com.events.model.Event;
import com.events.service.EventService;
import com.events.exception.EventException;
import com.events.util.Pair;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.util.List;

public class EventServlet extends HttpServlet {

    private EventService eventService;
    private String dataFilePath;

    @Override
    public void init() throws ServletException {
        // Store data file in WEB-INF/data
        String basePath = getServletContext().getRealPath("/WEB-INF/data");
        File dir = new File(basePath);
        if (!dir.exists()) dir.mkdirs();
        dataFilePath = basePath + File.separator + "events.txt";
        eventService = new EventService(dataFilePath);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "list";

        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        switch (action) {
            case "delete":
                handleDelete(req, resp, out);
                break;
            case "updateStatus":
                handleUpdateStatus(req, resp, out);
                break;
            case "search":
                handleSearch(req, out);
                break;
            default:
                handleList(req, out);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        if ("add".equals(action)) {
            handleAdd(req, resp, out);
        } else {
            resp.sendRedirect("EventServlet");
        }
    }

    private void handleList(HttpServletRequest req, PrintWriter out) {
        List<Event> events = eventService.getAllEvents();
        Pair<String, Integer> count = eventService.getEventCount();
        String msg = req.getParameter("msg");
        String err = req.getParameter("err");
        printPage(out, events, count, msg, err, null);
    }

    private void handleAdd(HttpServletRequest req, HttpServletResponse resp, PrintWriter out) throws IOException {
        String name = req.getParameter("eventName");
        String date = req.getParameter("eventDate");
        String venue = req.getParameter("venue");
        String capStr = req.getParameter("capacity");
        String email = req.getParameter("organizerEmail");
        String type = req.getParameter("eventType");

        try {
            int cap = Integer.parseInt(capStr);
            Event e = new Event("", name, date, venue, cap, email, type);
            eventService.addEvent(e);
            resp.sendRedirect("EventServlet?msg=Event+added+successfully!");
        } catch (NumberFormatException ex) {
            resp.sendRedirect("EventServlet?err=Invalid+capacity+value.");
        } catch (EventException ex) {
            resp.sendRedirect("EventServlet?err=" + ex.getMessage().replace(" ", "+"));
        }
    }

    private void handleDelete(HttpServletRequest req, HttpServletResponse resp, PrintWriter out) throws IOException {
        String id = req.getParameter("id");
        try {
            boolean deleted = eventService.deleteEvent(id);
            if (deleted) resp.sendRedirect("EventServlet?msg=Event+deleted.");
            else resp.sendRedirect("EventServlet?err=Event+not+found.");
        } catch (EventException ex) {
            resp.sendRedirect("EventServlet?err=" + ex.getMessage().replace(" ", "+"));
        }
    }

    private void handleUpdateStatus(HttpServletRequest req, HttpServletResponse resp, PrintWriter out) throws IOException {
        String id = req.getParameter("id");
        String status = req.getParameter("status");
        try {
            eventService.updateStatus(id, status);
            resp.sendRedirect("EventServlet?msg=Status+updated.");
        } catch (EventException ex) {
            resp.sendRedirect("EventServlet?err=" + ex.getMessage().replace(" ", "+"));
        }
    }

    private void handleSearch(HttpServletRequest req, PrintWriter out) {
        String keyword = req.getParameter("q");
        List<Event> results = eventService.searchEvents(keyword == null ? "" : keyword);
        Pair<String, Integer> count = new Pair<>("Search Results", results.size());
        printPage(out, results, count, null, null, keyword);
    }

    private void printPage(PrintWriter out, List<Event> events, Pair<String, Integer> count,
                           String msg, String err, String searchKeyword) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'><head><meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1'>");
        out.println("<title>Event Management System</title>");
        out.println("<style>");
        out.println("* { box-sizing: border-box; margin: 0; padding: 0; }");
        out.println("body { font-family: Arial, sans-serif; background: #f0f2f5; color: #333; }");
        out.println("header { background: #2c3e50; color: white; padding: 16px 24px; }");
        out.println("header h1 { font-size: 22px; }");
        out.println(".container { max-width: 1100px; margin: 24px auto; padding: 0 16px; }");
        out.println(".card { background: white; border-radius: 8px; padding: 20px; margin-bottom: 20px; box-shadow: 0 1px 4px rgba(0,0,0,0.1); }");
        out.println(".form-grid { display: grid; grid-template-columns: 1fr 1fr; gap: 12px; }");
        out.println(".form-grid .full { grid-column: 1 / -1; }");
        out.println("input, select { width: 100%; padding: 8px 10px; border: 1px solid #ccc; border-radius: 4px; font-size: 14px; }");
        out.println("label { font-size: 13px; color: #555; display: block; margin-bottom: 4px; }");
        out.println(".btn { padding: 8px 18px; border: none; border-radius: 4px; cursor: pointer; font-size: 14px; }");
        out.println(".btn-primary { background: #2c3e50; color: white; }");
        out.println(".btn-danger { background: #e74c3c; color: white; }");
        out.println(".btn-success { background: #27ae60; color: white; }");
        out.println(".btn-sm { padding: 4px 10px; font-size: 12px; }");
        out.println("table { width: 100%; border-collapse: collapse; font-size: 14px; }");
        out.println("th { background: #2c3e50; color: white; padding: 10px 8px; text-align: left; }");
        out.println("td { padding: 8px; border-bottom: 1px solid #eee; }");
        out.println("tr:hover { background: #f9f9f9; }");
        out.println(".badge { padding: 3px 8px; border-radius: 12px; font-size: 12px; }");
        out.println(".badge-upcoming { background: #3498db; color: white; }");
        out.println(".badge-ongoing { background: #f39c12; color: white; }");
        out.println(".badge-completed { background: #27ae60; color: white; }");
        out.println(".badge-cancelled { background: #e74c3c; color: white; }");
        out.println(".alert { padding: 10px 14px; border-radius: 4px; margin-bottom: 16px; }");
        out.println(".alert-success { background: #d4edda; color: #155724; }");
        out.println(".alert-danger { background: #f8d7da; color: #721c24; }");
        out.println(".stats { display: flex; gap: 16px; margin-bottom: 20px; }");
        out.println(".stat-box { background: #2c3e50; color: white; padding: 16px 24px; border-radius: 8px; text-align: center; }");
        out.println(".stat-box span { font-size: 28px; font-weight: bold; }");
        out.println(".stat-box p { font-size: 13px; margin-top: 4px; }");
        out.println(".search-bar { display: flex; gap: 8px; margin-bottom: 16px; }");
        out.println(".search-bar input { flex: 1; }");
        out.println("h2 { font-size: 17px; margin-bottom: 16px; color: #2c3e50; }");
        out.println("</style></head><body>");

        out.println("<header><h1>&#128197; Event Management System</h1></header>");
        out.println("<div class='container'>");

        if (msg != null && !msg.isEmpty()) {
            out.println("<div class='alert alert-success'>" + msg + "</div>");
        }
        if (err != null && !err.isEmpty()) {
            out.println("<div class='alert alert-danger'>" + err + "</div>");
        }

        // Stats
        out.println("<div class='stats'>");
        out.println("<div class='stat-box'><span>" + count.getValue() + "</span><p>" + count.getKey() + "</p></div>");
        long upcoming = events.stream().filter(e -> "Upcoming".equals(e.getStatus())).count();
        out.println("<div class='stat-box'><span>" + upcoming + "</span><p>Upcoming</p></div>");
        out.println("</div>");

        // Add Event Form
        out.println("<div class='card'><h2>Add New Event</h2>");
        out.println("<form action='EventServlet' method='post'>");
        out.println("<input type='hidden' name='action' value='add'>");
        out.println("<div class='form-grid'>");
        out.println("<div><label>Event Name</label><input name='eventName' placeholder='Enter event name' required></div>");
        out.println("<div><label>Date</label><input type='date' name='eventDate' required></div>");
        out.println("<div><label>Venue</label><input name='venue' placeholder='Enter venue' required></div>");
        out.println("<div><label>Capacity</label><input type='number' name='capacity' placeholder='Max attendees' min='1' required></div>");
        out.println("<div><label>Organizer Email</label><input type='email' name='organizerEmail' placeholder='organizer@email.com' required></div>");
        out.println("<div><label>Event Type</label><select name='eventType'>");
        out.println("<option>Conference</option><option>Workshop</option><option>Seminar</option><option>Concert</option><option>Sports</option><option>General</option>");
        out.println("</select></div>");
        out.println("<div class='full'><button class='btn btn-primary' type='submit'>&#43; Add Event</button></div>");
        out.println("</div></form></div>");

        // Search
        out.println("<div class='card'>");
        out.println("<form action='EventServlet' method='get' class='search-bar'>");
        out.println("<input type='hidden' name='action' value='search'>");
        out.println("<input name='q' placeholder='Search by name, venue, or type...' value='" + (searchKeyword != null ? searchKeyword : "") + "'>");
        out.println("<button class='btn btn-primary' type='submit'>Search</button>");
        out.println("<a href='EventServlet' class='btn btn-success'>All Events</a>");
        out.println("</form>");

        // Events Table
        out.println("<h2>Events</h2>");
        if (events.isEmpty()) {
            out.println("<p style='color:#888;text-align:center;padding:30px'>No events found.</p>");
        } else {
            out.println("<table><tr><th>ID</th><th>Name</th><th>Date</th><th>Venue</th><th>Capacity</th><th>Type</th><th>Status</th><th>Actions</th></tr>");
            for (Event e : events) {
                String badgeClass = "badge-" + e.getStatus().toLowerCase();
                out.println("<tr>");
                out.println("<td>" + e.getEventId() + "</td>");
                out.println("<td>" + e.getEventName() + "</td>");
                out.println("<td>" + e.getEventDate() + "</td>");
                out.println("<td>" + e.getVenue() + "</td>");
                out.println("<td>" + e.getCapacity() + "</td>");
                out.println("<td>" + e.getEventType() + "</td>");
                out.println("<td><span class='badge " + badgeClass + "'>" + e.getStatus() + "</span></td>");
                out.println("<td>");

                // Status update dropdown
                out.println("<form action='EventServlet' method='get' style='display:inline'>");
                out.println("<input type='hidden' name='action' value='updateStatus'>");
                out.println("<input type='hidden' name='id' value='" + e.getEventId() + "'>");
                out.println("<select name='status' style='width:auto;padding:3px;font-size:12px'>");
                String[] statuses = {"Upcoming", "Ongoing", "Completed", "Cancelled"};
                for (String s : statuses) {
                    out.println("<option" + (s.equals(e.getStatus()) ? " selected" : "") + ">" + s + "</option>");
                }
                out.println("</select> ");
                out.println("<button class='btn btn-success btn-sm' type='submit'>&#10003;</button>");
                out.println("</form> ");

                // Delete
                out.println("<a href='EventServlet?action=delete&id=" + e.getEventId() + "' class='btn btn-danger btn-sm' onclick='return confirm(\"Delete this event?\")'>&times;</a>");
                out.println("</td></tr>");
            }
            out.println("</table>");
        }
        out.println("</div>");

        out.println("<p style='text-align:center;font-size:12px;color:#aaa;margin:10px'>Event Management System &mdash; Java Web App</p>");
        out.println("</div></body></html>");
    }
}
