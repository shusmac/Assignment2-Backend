package Scenario3;
import java.io.Serializable;
import java.util.*;

class Member implements Serializable {
    int memberId;
    String name, email, phone;
    List<IssueRecord> history = new ArrayList<>();

    public Member(int memberId, String name, String email, String phone) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}
