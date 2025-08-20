import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;


@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Books{
    private String Title;
    private String Author;
    private String ISBN;
    private LocalDate Date;
    private boolean availability;


    public boolean getAvailability() {
        return this.availability;
    }
}
