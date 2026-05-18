package com.zjwh.android_wh_physicalfitness.entity.request;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class QRegisterCheckVerCode {
    private String code;
    private String password;
    private String phone;

    public QRegisterCheckVerCode() {
    }

    public String getCode() {
        return this.code;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public QRegisterCheckVerCode(String phone, String code, String psw) {
        this.phone = phone;
        this.code = code;
        this.password = psw;
    }
}
