package mg.itu.test;

import mg.itu.annotation.Controller;
import mg.itu.annotation.UrlMapping;

@Controller
public class EmpController {
    
    @UrlMapping("/Emp/new")
    public void MethController() {
        System.out.println("EmpController - MethController called");
    }
    
    @UrlMapping("/Emp/list")
    public void listEmployees() {
        System.out.println("EmpController - listEmployees called");
    }
}
