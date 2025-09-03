package com.in28minutes.springboot.myfirstwebapp.hello;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SayHelloController {
    //"say-hello" => "Hello! what are you learning today?"


    @RequestMapping("/say-hello")
    @ResponseBody
    public String sayHello() {
        return "Hello ! what are you learning today?";
    }

    @RequestMapping("/say-hello-html")
    @ResponseBody
    public String sayHelloHtml(){

        StringBuffer sb = new StringBuffer();
        sb.append("<html>");
        sb.append("<head>");
        sb.append("<title>My First HTML Page - Changed</title>");
        sb.append("</head>");
        sb.append("<body>");
        sb.append("<h1>My First html page with body - Changed</h1>");
        sb.append("</body>");
        sb.append("</html>");

        return sb.toString();
    }

    //JSP sayHello.jsp

    //"say-hello-jsp" =>sayHello.jsp

    @RequestMapping("say-hello-jsp")
    public String sayHelloJsp(){
        return "Hello ! what are you learning today? JSP";
    }
}
