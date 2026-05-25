package studio.thinkground.testproject.controller;

import org.springframework.web.bind.annotation.*;
import studio.thinkground.testproject.data.dto.MemberDTO;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/post-api")
public class PostController {

    //http://localhost:8080/api/v1/post-api/default
    @PostMapping(value = "/default")
    public String postMethod(){
        return "Hello Word";
    }

    //http://localhost:8080/api/v1/post-api/member
    @PostMapping("/member")
    public String postMember(@RequestBody Map<String,String> postData) {
        StringBuilder sb = new StringBuilder();

        postData.entrySet().forEach(map -> {
            sb.append(map.getKey() + " : " + map.getValue() + "\n");
            });
        return sb.toString();
    }



    //http://localhost:8080/api/v1/post-api/member2
    @PostMapping("/member2")
    public String postMember2(@RequestBody MemberDTO memberDTO) {
        return memberDTO.toString();
    }




}
