package com.inn.mirzas_ai.service;

import com.inn.mirzas_ai.dto.AuthResponse;
import com.inn.mirzas_ai.dto.OtpNotificationDTO;
import com.inn.mirzas_ai.dto.RegisterAndLoginResponseDTO;
import com.inn.mirzas_ai.dto.UserDTO;
import com.inn.mirzas_ai.model.OTPValidationModel;
import com.inn.mirzas_ai.model.UserInfo;
import com.inn.mirzas_ai.model.UserRole;
import com.inn.mirzas_ai.repository.OTPValidationRepository;
import com.inn.mirzas_ai.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final NotificationProducerService notificationProducerService;
    private final OTPValidationRepository otpRepo;

    private final SecureRandom random= new SecureRandom();

    public AuthService(PasswordEncoder encoder,JwtService jwtService,UserRepository repository, AuthenticationManager authenticationManager,NotificationProducerService service,OTPValidationRepository repo){
        this.jwtService=jwtService;
        this.encoder=encoder;
        this.userRepository=repository;
        this.authenticationManager=authenticationManager;
        this.notificationProducerService=service;
        this.otpRepo=repo;
    }

    public AuthResponse createUserInfo(UserDTO userDTO){
        try{
            if (this.userRepository.findByEmailAndIsVerified(userDTO.email(), true).isPresent()) {
                throw new Exception("Email already exists");
            }
            System.out.println("inside method create");
                UserInfo user = new UserInfo();
                user.setEmail(userDTO.email());
                user.setName(userDTO.name());
                user.setPassword(encoder.encode(userDTO.password()));
                user.setCreatedAt(LocalDateTime.now());
                user.setRole(UserRole.USER);
                user.setVerified(true);
                user.setProvider("Local");
                user=this.userRepository.save(user);
                String token= jwtService.generateToken(user.getId(),user.getEmail());
                return new AuthResponse("User created successfully",true,token,user.getName(),user.getEmail(),user.getId());
        } catch (Exception e) {
            return new AuthResponse(e.getMessage(),false,null,null,null,null);
        }
    }

    public AuthResponse login(String email,String password) throws Exception {
        System.out.println("login method inside");
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email,password));
        System.out.println("login method inside 2");

        UserInfo user=userRepository.findByEmailAndIsVerified(email,true).orElseThrow(()-> new IllegalArgumentException("Invalid login details"));
        String token= jwtService.generateToken(user.getId(),user.getEmail());
        return new AuthResponse("Login successfully",true,token,user.getName(),user.getEmail(),user.getId());
    }


    public ResponseEntity<RegisterAndLoginResponseDTO> sendOtp(UserDTO userDTO){
        try {
            if (this.userRepository.findByEmailAndIsVerified(userDTO.email(), true).isPresent()) {
                throw new Exception("Email already exists");
            }
            UserInfo user = createUserInfos(userDTO);
            String otp = generateOtp();
            OTPValidationModel otpObj = new OTPValidationModel();
            otpObj.setUserId(user.getId());
            otpObj.setOtpType("userCreation");
            otpObj.setHashCode(otp);
            otpObj.setVerified(false);
            otpObj.setExpiresAt(LocalDateTime.now().plusMinutes(3));
            this.otpRepo.save(otpObj);
            OtpNotificationDTO otpDto = new OtpNotificationDTO(otpObj.getId().toString(), user.getId(), user.getName(), user.getEmail(), otp, null, "userCreation");
            notificationProducerService.sendOtpToUser(otpDto);
            return ResponseEntity.ok(new RegisterAndLoginResponseDTO("OTP Sent Successfully!",true));
        } catch (Exception e) {
            return ResponseEntity.ok(new RegisterAndLoginResponseDTO(e.getMessage(),false));
        }
    }

    public ResponseEntity<RegisterAndLoginResponseDTO> verifyOtp(OtpNotificationDTO otp) throws Exception{
        try {
            UserInfo user = this.userRepository.findByEmailAndIsVerified(otp.email(), false).get();
            OTPValidationModel otpObj = this.otpRepo.findFirstByUserIdOrderByIdDesc(user.getId())
                    .orElseThrow(() -> new RuntimeException("Otp Not Found"));

            if (otpObj.isVerified()) {
                throw new Exception("OTP already Used");
            }

            if (LocalDateTime.now().isAfter(otpObj.getExpiresAt())) {
                throw new Exception("OTP is expired");
            }

            if (!otpObj.getHashCode().equals(otp.passCode())) {
                throw new Exception("Invalid OTP");
            }
            otpObj.setVerified(true);
            this.otpRepo.save(otpObj);
            user.setVerified(true);
            this.userRepository.save(user);

            RegisterAndLoginResponseDTO dto = new RegisterAndLoginResponseDTO("Welcome to Mirza's family.....",true);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            return ResponseEntity.ok(new RegisterAndLoginResponseDTO(e.getMessage(),false));
        }
    }

    public String generateOtp(){
        return String.format("%06d",random.nextInt(10000));
    }

    public UserInfo createUserInfos(UserDTO userDTO){
       try{
           UserInfo user=new UserInfo();
           user.setEmail(userDTO.email());
           user.setName(userDTO.name());
           user.setPassword(encoder.encode(userDTO.password()));
           user.setCreatedAt(LocalDateTime.now());
           user.setRole(UserRole.USER);
           user.setProvider("Local");
           user.setVerified(false);
           user=this.userRepository.save(user);
           return user;
       } catch (Exception e) {
           throw new RuntimeException(e);
       }
    }
}
