package com.acse.ottn.service;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.view.View;
import android.view.WindowManager;
import com.acse.ottn.m2;
import com.acse.ottn.model.AccessiblityModel;
import com.acse.ottn.r1;
import com.acse.ottn.service.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class MainService extends Service implements a.u0 {
    public static View c = null;
    public static WindowManager d = null;
    public static String e = "MainService";

    /* renamed from: a, reason: collision with root package name */
    public WindowManager.LayoutParams f2176a;
    public AccessiblityModel b;

    public class a implements r1.j0 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2177a;

        public a(String str) {
            this.f2177a = str;
        }

        @Override // com.acse.ottn.r1.j0
        public void a(int i, int i2) {
            if (i != 1) {
                m2.a().b(MainService.this);
            } else {
                if (i2 != 1) {
                    m2.a().b(MainService.this);
                    return;
                }
                m2 a2 = m2.a();
                MainService mainService = MainService.this;
                a2.a(mainService, this.f2177a, mainService);
            }
        }
    }

    @Override // com.acse.ottn.service.a.u0
    public native void a();

    @Override // com.acse.ottn.service.a.u0
    public native void a(String str);

    @SuppressLint({"ClickableViewAccessibility"})
    public final native void b();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native void onDestroy();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int i, int i2);
}
