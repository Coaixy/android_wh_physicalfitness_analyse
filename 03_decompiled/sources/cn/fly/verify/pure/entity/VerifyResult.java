package cn.fly.verify.pure.entity;

import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.e;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class VerifyResult extends a {
    private String opToken;
    private String operator;
    private String securityPhone;
    private String token;
    private UiElement uiElement;

    public VerifyResult(String str, String str2, String str3) {
        this(str, str2, null, str3, null);
    }

    public String getOpToken() {
        return this.opToken;
    }

    public String getOperator() {
        return this.operator;
    }

    public String getSecurityPhone() {
        return this.securityPhone;
    }

    public String getToken() {
        return this.token;
    }

    public UiElement getUiElement() {
        return this.uiElement;
    }

    public void setSecurityPhone(String str) {
        this.securityPhone = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setUiElement(UiElement uiElement) {
        this.uiElement = uiElement;
    }

    @Override // cn.fly.verify.pure.entity.a
    public String toJson() {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put("securityPhone", this.securityPhone);
            hashMap.put("opToken", this.opToken);
            hashMap.put("token", this.token);
            hashMap.put("operator", this.operator);
            hashMap.put("uiElement", HashonHelper.fromJson(this.uiElement.toJson()));
            return HashonHelper.fromHashMap(hashMap);
        } catch (Throwable th) {
            e.a().a(th, "[FlyVerify][%s][%s] ==>%s", this.tag, "toJson", "Error parse entity to json");
            return "";
        }
    }

    public VerifyResult(String str, String str2, String str3, String str4, UiElement uiElement) {
        this.securityPhone = str;
        this.opToken = str2;
        this.token = str3;
        this.operator = str4;
        if (uiElement != null) {
            this.uiElement = uiElement;
        } else {
            this.uiElement = genUiElement(str4);
        }
    }
}
