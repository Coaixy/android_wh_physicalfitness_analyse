package com.zx.sdk.api;

import android.app.Activity;
import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface ZXApi {
    void addZXIDChangedListener(ZXIDChangedListener zXIDChangedListener);

    void allowPermissionDialog(boolean z);

    void checkPermission(Activity activity, PermissionCallback permissionCallback);

    void getAuthToken(Callback callback);

    void getOpenID(Callback callback, Context context);

    void getSAID(String str, String str2, String str3, String str4, String str5, SAIDCallback sAIDCallback);

    void getTag(Callback callback);

    String getVersion();

    void getZXID(ZXIDListener zXIDListener);

    void init(Context context);

    String invoke(String str, String str2);

    boolean isAllowPermissionDialog();

    boolean isEnable();

    void setDebug(boolean z);

    void setEnable(boolean z);
}
