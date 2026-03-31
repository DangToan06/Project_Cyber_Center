package com.cyber.util;

import org.mindrot.jbcrypt.BCrypt;

public class HashUtil {
//    Độ khó thuật toán băm
    private static final int SALT_ROUNDS = 12;

//    Mã hóa từ chuỗi thuần sang băm
    public static String hashPassword(String password) {
        return  BCrypt.hashpw(password, BCrypt.gensalt(SALT_ROUNDS));
    }

//    Kiểm tra mật khẩu người dùng nhập vào có khớp với mật khẩu trong DB không
    public  static boolean checkPassword(String password, String hashedPassword) {
        try {
            return  BCrypt.checkpw(password, hashedPassword);
        }catch (Exception e){
            return false;
        }
    }
}
