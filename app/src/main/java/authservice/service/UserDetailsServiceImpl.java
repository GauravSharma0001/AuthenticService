package authservice.service;

import authservice.entities.Users;

import authservice.models.UserinfoDto;
import authservice.repos.UserRepo;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Component
@AllArgsConstructor
@Data
public class UserDetailsServiceImpl implements UserDetailsService
{

    @Autowired
    private final UserRepo userRepository;

    @Autowired
    private final PasswordEncoder passwordEncoder;

//    @Autowired
//    private final UsersProducer UsersProducer;


    private static final Logger log = LoggerFactory.getLogger(UserDetailsServiceImpl.class);

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
    {

        log.debug("Entering in loadUserByUsername Method...");
        Users user = userRepository.findByUsername(username);
        if(user == null){
            log.error("Username not found: " + username);
            throw new UsernameNotFoundException("could not found user..!!");
        }
        log.info("User Authenticated Successfully..!!!");
        return new CustomUser(user);
    }

    public Users checkIfUserAlreadyExist(UserinfoDto UsersDto){
        return userRepository.findByUsername(UsersDto.getUsername());
    }

    public String signupUser(UserinfoDto UsersDto){
        //        ValidationUtil.validateUserAttributes(UsersDto);
        UsersDto.setPassword(passwordEncoder.encode(UsersDto.getPassword()));
        if(Objects.nonNull(checkIfUserAlreadyExist(UsersDto))){
            return null;
        }
        String userId = UUID.randomUUID().toString();
        Users Users = new Users(userId, UsersDto.getUsername(), UsersDto.getPassword(), new HashSet<>());
        userRepository.save(Users);
        // pushEventToQueue
       // UsersProducer.sendEventToKafka(UsersEventToPublish(UsersDto, userId));
        return userId;
    }

    public String getUserByUsername(String userName){
        return Optional.of(userRepository.findByUsername(userName)).map(Users::getUserId).orElse(null);
    }

//    private UsersEvent UsersEventToPublish(UsersDto UsersDto, String userId){
//        return UsersEvent.builder()
//                .userId(userId)
//                .firstName(UsersDto.getUsername())
//                .lastName(UsersDto.getLastName())
//                .email(UsersDto.getEmail())
//                .phoneNumber(UsersDto.getPhoneNumber()).build();

//    }
}