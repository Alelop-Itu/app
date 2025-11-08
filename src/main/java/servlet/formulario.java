package servlet;
/*Author: López Alejandra
/ Fecha: 7/11/2025
 / Descripción: Esta clase se encarga de presentar las validaciones de la información solicitada-
 /
*/
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

@WebServlet("/formulario")

/*Método doPost, se presenta las importaciones y variables para lograr la recopilación
 *y la impresión de la información
 */
public class formulario extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //Impresión pdf
        resp.setContentType("application/pdf");
        resp.setHeader("Content-Disposition", "attachment; filename=raices.pdf");

        double variable1, variable2, variable3;
        String mensaje;

        try {
            variable1 = Double.parseDouble(req.getParameter("variable1"));
            variable2 = Double.parseDouble(req.getParameter("variable2"));
            variable3 = Double.parseDouble(req.getParameter("variable3"));
        } catch (Exception e) {
            mensaje = "ingresar valores numéricos válidos.";
            generarPdf(resp, mensaje);
            return;
        }

        if (variable1 == 0) {
            mensaje = "El valor de variable1 no puede ser 0. No es una ecuación cuadrática.";
            generarPdf(resp, mensaje);
            return;
        }
        double discriminante = (variable2 * variable2) - (4 * variable1 * variable3);

        if (discriminante > 0) {
            double x1 = (-variable2 + Math.sqrt(discriminante)) / (2 * variable1);
            double x2 = (-variable2 - Math.sqrt(discriminante)) / (2 * variable1);
            mensaje = "Raíces Reales:\nx1 = " + x1 + "\nx2 = " + x2;
        } else if (discriminante == 0) {
            double x = -variable2 / (2 * variable1);
            mensaje = "Existe una sola raíz real:\nx = " + x;
        } else {
            mensaje = "No existen raíces reales (discriminante negativo).";
        }

        generarPdf(resp, mensaje);
    }

    private void generarPdf(HttpServletResponse resp, String contenido) throws IOException {
        OutputStream out = resp.getOutputStream();
        Document pdf = new Document();
        PdfWriter.getInstance(pdf, out);

        pdf.open();
        pdf.add(new Paragraph("Resultado del Cálculo de Raíces"));
        pdf.add(new Paragraph("-----------------------------------------"));
        pdf.add(new Paragraph(contenido));
        pdf.close();
    }
}