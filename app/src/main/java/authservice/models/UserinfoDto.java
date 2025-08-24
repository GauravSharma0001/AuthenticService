package authservice.models;

import authservice.entities.Users;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;
import lombok.*;

@JsonNaming(PropertyNamingStrategy.SnakeCaseStrategy.class)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserinfoDto extends Users
{

    @NonNull
    private String firstName; // first_name

    @NonNull
    private String lastName; //last_name


    private Long phoneNumber;

    private String email; // email

}