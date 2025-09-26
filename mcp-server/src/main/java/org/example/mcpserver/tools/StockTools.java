package org.example.mcpserver.tools;

import jdk.jfr.Description;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

public class StockTools {
    private List<Company> companies = List.of(
            new Company("Maroc Telecom","Telecom",3.6,10600,"Maroc"),
            new Company("OCP","Extraction minière",5.6,20000,"Maroc")
    );
    @Tool(description = "Get all companies")
    public List<Company> getAllCompanies() {
        return companies;
    }
    @Tool
    public Company getCompanyByName(String name) {
        return companies.stream().filter(c->c.name().equals(name)).findFirst().
                orElseThrow(()->new RuntimeException("Company not found"));
    }
    @Tool
    public Stock getStockByName(String name) {
        return new Stock(name,LocalDate.now(),300+Math.random()*100);
    }
}
record Company(String name,
               String activite,
               @Description("in milliard MAD")
               double turnover,
               int employeCount,
               String country ){}
record Stock(String companyName, LocalDate date ,double stock){}