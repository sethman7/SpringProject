package studio.thinkground.testproject.controller;

import org.springframework.web.bind.annotation.*;
import studio.thinkground.testproject.data.dto.MemberDTO;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/get-api")
public class GetController {

    @GetMapping(value = "/hello")
    public String getHello(){
        return "Hello Word";
    }

    @GetMapping("/variable1/{variable}")
    public String getvariable1(@PathVariable String variable){
        return variable;
    }

    @GetMapping("/variable2/{variable}")
    public String getvariable2(@PathVariable("variable") String var){
        return var;
    }


    //http://localhost:8080/api/v1/get-api/request1?name=kobg&email=bumlost123@naver.com&organization=steam
    @GetMapping("/request1")
    public String getRequestParam1(
        @RequestParam String name,
        @RequestParam String email,
        @RequestParam String organization) {
        return name + " " + email + " " + organization;
    }


    //http://localhost:8080/api/v1/get-api/request2?name=haerin&age=20&height=164.5
    @GetMapping("/request2")
    public String getRequestParam2(@RequestParam Map<String,String> param) {
        StringBuilder sb = new StringBuilder();

        param.entrySet().forEach(map -> {
            sb.append(map.getKey() + " : " + map.getValue() + "\n");
            });
        return sb.toString();
    }



    //http://localhost:8080/api/v1/get-api/request3?name=kobg&email=bumlost123@naver.com&organization=steam
    @GetMapping("/request3")
    public String getRequestParam3(MemberDTO memberDTO) {
        return memberDTO.toString();
    }




}
