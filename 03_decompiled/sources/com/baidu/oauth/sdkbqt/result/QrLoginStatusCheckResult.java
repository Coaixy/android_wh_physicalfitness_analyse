package com.baidu.oauth.sdkbqt.result;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class QrLoginStatusCheckResult extends OauthResult {
    public static final int ERROR_CODE_QR_CODE_EXPRIED = -208;
    public static final String ERROR_MSG_QR_CODE_EXPRIED = "二维码过期";
    public static final int QR_LOGIN_STATUS_LOGIN_DONE = 0;
    public static final int QR_LOGIN_STATUS_QR_CODE_expired = 2;
    public static final int QR_LOGIN_STATUS_SCAN_DONE = 1;
    public static final int QR_LOGIN_STATUS_UEER_CANCEL = 3;

    /* renamed from: a, reason: collision with root package name */
    private String f3698a;
    private String b;
    public int status;

    public QrLoginStatusCheckResult() {
        this.msgMap.put(-208, ERROR_MSG_QR_CODE_EXPRIED);
    }

    public String getCode() {
        return this.f3698a;
    }

    public String getState() {
        return this.b;
    }

    public void setCode(String str) {
        this.f3698a = str;
    }

    public void setState(String str) {
        this.b = str;
    }
}
