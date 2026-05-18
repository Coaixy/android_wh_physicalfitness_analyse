package com.byazt.iw;

import android.app.Activity;
import android.os.Bundle;

@com.byazt.od.st(st = {0, 1, 796, 797})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ApiDownloadHandleNotificationActivity extends Activity {
    public static final String[] st = {"android.permission.POST_NOTIFICATIONS"};
    public ApiDownloadHandlerService ix = new ApiDownloadHandlerService();

    private native void st();

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
}
