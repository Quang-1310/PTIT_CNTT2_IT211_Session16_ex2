package ra.edu.ptit_cntt2_it211_session16_ex2.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    private Long id;
    private String fullName;
    private double salary;
}
