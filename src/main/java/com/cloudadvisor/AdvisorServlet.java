package com.cloudadvisor;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AdvisorServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        int iaas = 0, paas = 0, saas = 0;

        int purpose = Integer.parseInt(request.getParameter("purpose"));
        int server = Integer.parseInt(request.getParameter("server"));
        int control = Integer.parseInt(request.getParameter("control"));
        int service = Integer.parseInt(request.getParameter("service"));
        int management = Integer.parseInt(request.getParameter("management"));
        int priority = Integer.parseInt(request.getParameter("priority"));

        if (purpose == 1) iaas += 3;
        else if (purpose == 2) paas += 3;
        else if (purpose == 3) saas += 3;

        if (server == 1) iaas += 2;
        else if (server == 2) {
            paas++;
            saas++;
        }

        if (control == 1) iaas += 2;
        else if (control == 2) {
            paas++;
            saas++;
        }

        if (service == 1) iaas += 2;
        else if (service == 2) paas += 2;
        else if (service == 3) saas += 2;

        if (management == 1) iaas += 2;
        else if (management == 2) paas += 2;
        else if (management == 3) saas += 2;

        if (priority == 1) iaas++;
        else if (priority == 2) paas++;
        else if (priority == 3) saas++;

        String model;
        String reason;
        String about;
        String features;
        String advantages;
        String examples;

        if (iaas > paas && iaas > saas) {

            model = "IaaS";
            reason = "You need more control over servers and infrastructure.";

            about = "Infrastructure as a Service (IaaS) provides virtual computing resources such as servers, storage and networking over the internet.";

            features = "Virtual Machines, Storage, Networking and Operating System Control.";

            advantages = "More control over infrastructure, flexible resources and pay-as-you-use pricing.";

            examples = "IBM Cloud Virtual Servers, Amazon EC2 and Microsoft Azure Virtual Machines.";

        }
        else if (paas > iaas && paas > saas) {

            model = "PaaS";
            reason = "You want to develop applications without managing servers.";

            about = "Platform as a Service (PaaS) provides a platform and tools to develop, test and deploy applications without managing the underlying infrastructure.";

            features = "Development Tools, Application Hosting, Runtime Environment and Database Support.";

            advantages = "Easy application development, less infrastructure management and faster deployment.";

            examples = "Google App Engine, Azure App Service and IBM Cloud Code Engine.";

        }
        else if (saas > iaas && saas > paas) {

            model = "SaaS";
            reason = "You prefer ready-to-use software.";

            about = "Software as a Service (SaaS) provides ready-to-use software applications over the internet. Users can access them through a web browser.";

            features = "Online Access, Ready-made Applications, Automatic Updates and Cloud Storage.";

            advantages = "Easy to use, no software installation required and less technical management.";

            examples = "Gmail, Microsoft 365 and Salesforce.";

        }
        else {

            model = "Multiple Models";
            reason = "Your requirements match more than one cloud model.";

            about = "Your selected answers have produced equal scores for multiple cloud service models.";

            features = "Your requirements include features of more than one cloud service model.";

            advantages = "You can compare the models and choose according to your needs.";

            examples = "IaaS, PaaS and SaaS.";

        }

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Cloud Advisor Result</title>");

        out.println("<style>");

        out.println("body {");
        out.println("font-family: Arial, sans-serif;");
        out.println("background-color: #eaf3ff;");
        out.println("text-align: center;");
        out.println("padding: 30px;");
        out.println("}");

        out.println(".container {");
        out.println("background-color: white;");
        out.println("max-width: 700px;");
        out.println("margin: auto;");
        out.println("padding: 30px;");
        out.println("border-radius: 12px;");
        out.println("box-shadow: 0 4px 12px rgba(0,0,0,0.12);");
        out.println("}");

        out.println("h1 { color: #123c69; }");
        out.println("h2 { color: #1769aa; }");

        out.println(".section {");
        out.println("background-color: #f4f8ff;");
        out.println("padding: 15px;");
        out.println("margin: 15px 0;");
        out.println("border-radius: 8px;");
        out.println("text-align: left;");
        out.println("}");

        out.println("</style>");
        out.println("</head>");

        out.println("<body>");
        out.println("<div class='container'>");

        out.println("<h1>Cloud Advisor Result</h1>");
        out.println("<h2>Recommended Model: " + model + "</h2>");

        out.println("<div class='section'>");
        out.println("<h3>Why is it Recommended?</h3>");
        out.println("<p>" + reason + "</p>");
        out.println("</div>");

        out.println("<div class='section'>");
        out.println("<h3>About " + model + "</h3>");
        out.println("<p>" + about + "</p>");
        out.println("</div>");

        out.println("<div class='section'>");
        out.println("<h3>Main Features</h3>");
        out.println("<p>" + features + "</p>");
        out.println("</div>");

        out.println("<div class='section'>");
        out.println("<h3>Advantages</h3>");
        out.println("<p>" + advantages + "</p>");
        out.println("</div>");

        out.println("<div class='section'>");
        out.println("<h3>Real-World Examples</h3>");
        out.println("<p>" + examples + "</p>");
        out.println("</div>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}