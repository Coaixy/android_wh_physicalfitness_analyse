package com.bun.miitmdid.utilsforrequestpermission;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class PermissionTransparentActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    public int f3780a = 1111;
    public String[] b;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public native void run();
    }

    @Override // android.app.Activity
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    public native void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
}
