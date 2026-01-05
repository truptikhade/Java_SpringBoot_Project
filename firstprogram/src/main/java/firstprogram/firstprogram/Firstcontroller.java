package firstprogram.firstprogram;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class Firstcontroller {
    @Value("${spring.application.name}")
	String appname;
    @RequestMapping("/")
    public String value(){
        System.out.println("appname :"+appname);
        String index = valueindex();
        return index;
    }
    
    public String valueindex(){
        return "index.html";
        
    }
}
