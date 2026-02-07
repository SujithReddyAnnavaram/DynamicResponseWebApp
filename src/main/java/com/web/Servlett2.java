package com.web;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Servlett2")
public class Servlett2 extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public Servlett2() {
      System.out.println("Servlett2 Obj has been created");
    }

	protected void 
	doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		
		PrintWriter writer = response.getWriter();
//		writer.println("Hello  "+name);
//		writer.println("Successfully registered "+email);
		
		// Set content type and character encoding
		response.setContentType("text/html; charset=UTF-8");

		// Write HTML with CSS styling
		writer.println("<!DOCTYPE html>");
		writer.println("<html lang=\"en\">");
		writer.println("<head>");
		writer.println("    <meta charset=\"UTF-8\">");
		writer.println("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
		writer.println("    <title>Registration Success</title>");
		writer.println("    <style>");
		writer.println("        body {");
		 writer.println("            font-family: 'Arial', sans-serif;");
		 writer.println("            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);");
		 writer.println("            margin: 0;");
		 writer.println("            padding: 0;");
		 writer.println("            color: #333;");
		 writer.println("            display: flex;");
		 writer.println("            justify-content: center;");
		 writer.println("            align-items: center;");
		 writer.println("            min-height: 100vh;");
		 writer.println("        }");
		 writer.println("        .container {");
		 writer.println("            background: white;");
		 writer.println("            border-radius: 15px;");
		 writer.println("            box-shadow: 0 10px 30px rgba(0,0,0,0.1);");
		 writer.println("            width: 90%;");
		 writer.println("            max-width: 600px;");
		 writer.println("            overflow: hidden;");
		 writer.println("        }");
		 writer.println("        .header {");
		 writer.println("            background: #2c3e50;");
		 writer.println("            color: white;");
		 writer.println("            padding: 20px;");
		 writer.println("            text-align: center;");
		 writer.println("            font-size: 24px;");
		 writer.println("            font-weight: bold;");
		 writer.println("        }");
		 writer.println("        .content {");
		 writer.println("            padding: 30px;");
		 writer.println("            text-align: center;");
		 writer.println("        }");
		 writer.println("        .message {");
		 writer.println("            font-size: 18px;");
		 writer.println("            color: #27ae60;");
		 writer.println("            margin-bottom: 20px;");
		 writer.println("        }");
		 writer.println("        .details {");
		 writer.println("            font-size: 16px;");
		 writer.println("            color: #34495e;");
		 writer.println("            margin-bottom: 20px;");
		 writer.println("        }");
		 writer.println("        .success-icon {");
		 writer.println("            font-size: 60px;");
		 writer.println("            color: #27ae60;");
		 writer.println("            margin-bottom: 20px;");
		 writer.println("        }");
		 writer.println("        .footer {");
		 writer.println("            background: #f8f9fa;");
		 writer.println("            padding: 15px;");
		 writer.println("            text-align: center;");
		 writer.println("            font-size: 14px;");
		 writer.println("            color: #7f8c8d;");
		 writer.println("            border-top: 1px solid #eee;");
		 writer.println("        }");
		 writer.println("        @media (max-width: 768px) {");
		 writer.println("            .container {");
		 writer.println("                width: 95%;");
		 writer.println("            }");
		 writer.println("            .header {");
		 writer.println("                font-size: 20px;");
		 writer.println("            }");
		 writer.println("        }");
		 writer.println("    </style>");
		 writer.println("</head>");
		 writer.println("<body>");
		 writer.println("    <div class=\"container\">");
		 writer.println("        <div class=\"header\">");
		 writer.println("            Registration Complete");
		 writer.println("        </div>");
		 writer.println("        <div class=\"content\">");
		 writer.println("            <div class=\"success-icon\">✓</div>");
		 writer.println("            <div class=\"message\">Hello " + name + "!</div>");
		 writer.println("            <div class=\"details\">You have been successfully registered with email: " + email + "</div>");
		 writer.println("        </div>");
		 writer.println("        <div class=\"footer\">");
		 writer.println("            Thank you for joining our community");
		 writer.println("        </div>");
		 writer.println("    </div>");
		 writer.println("</body>");
		 writer.println("</html>");
		writer.close();
		
	}

}
