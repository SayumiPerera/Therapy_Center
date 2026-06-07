package lk.ijse.therapy_center.tm;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PatientTM {
    private int id;
    private String name;
    private String nic ;
    private int age;
    private String gender;
    private String phone;
    private String email;

}
