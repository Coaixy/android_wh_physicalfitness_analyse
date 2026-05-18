package com.heytap.msp.push.callback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface ICallBackResultService {
    void onError(int i, String str, String str2, String str3);

    void onGetNotificationStatus(int i, int i2);

    void onGetPushStatus(int i, int i2);

    void onRegister(int i, String str, String str2, String str3);

    void onSetPushTime(int i, String str);

    void onUnRegister(int i, String str, String str2);
}
