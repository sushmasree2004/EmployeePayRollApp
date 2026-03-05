package com.payroll.payRollSlip;

import java.io.FileWriter;
import java.io.IOException;

/**
 * FileService handles saving payslip data to files.
 */

public class FileService 
{
    public String savePayslipAsText(Payslip payslip) throws IOException 
    {
        String fileName = "Payslip_" + payslip.getEmployee().getEmpId() +
                          "_" + System.currentTimeMillis() + ".txt";
        
        try (FileWriter fw = new FileWriter(fileName)) 
        {
            fw.write(payslip.toString());
        }
        return fileName;
    }

    public String savePayslipAsPdf(Payslip payslip) throws IOException 
    {
        String fileName = "Payslip_" + payslip.getEmployee().getEmpId() +
                          "_" + System.currentTimeMillis() + ".pdf";
        
        try (FileWriter fw = new FileWriter(fileName)) 
        {
        	
            // Simplified demo: writing text content into .pdf file
            fw.write(payslip.toString());
        }
        return fileName;
    }
}
