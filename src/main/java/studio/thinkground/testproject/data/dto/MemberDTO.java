package studio.thinkground.testproject.data.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

//@Data
@Getter
@Setter
@ToString
public class MemberDTO {

    private String name;
    private String email;
    private String organization;
}
