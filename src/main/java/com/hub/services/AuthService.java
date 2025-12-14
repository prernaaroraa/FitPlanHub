package com.hub.services;


import com.hub.dao.UserDao;
import com.hub.pojo.User;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

public class AuthService {
    private UserDao userDao;
    private OtpService otpService;
    private JavaMailSender mailSender;

    public void setUserDao(UserDao userDao) { this.userDao = userDao; }
    public void setOtpService(OtpService otpService) { this.otpService = otpService; }
    public void setMailSender(JavaMailSender mailSender) { this.mailSender = mailSender; }

    public String hash(String pwd) { return BCrypt.hashpw(pwd, BCrypt.gensalt(12)); }
    public boolean verify(String plain, String hash) { return BCrypt.checkpw(plain, hash); }

    public boolean sendLoginOtp(String email) {
        String code = otpService.generate(email);
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Your FitPlanHub Login OTP");
        msg.setText("Use this OTP to login: " + code + " (valid for 5 minutes)");
        try { mailSender.send(msg); return true; } catch (Exception e) { return false; }
    }

    public boolean verifyOtp(String email, String code) {
        return otpService.verify(email, code);
    }

    public User findUserByEmail(String email) { return userDao.findByEmail(email); }
}
