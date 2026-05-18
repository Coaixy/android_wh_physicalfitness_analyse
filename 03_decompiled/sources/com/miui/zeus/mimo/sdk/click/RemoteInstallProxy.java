package com.miui.zeus.mimo.sdk.click;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.systemAdSolution.landingPageV2.service.ILandingPageServiceV2;
import com.miui.zeus.mimo.sdk.m;
import ijiami_1011.s.s.s;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class RemoteInstallProxy {

    /* renamed from: a, reason: collision with root package name */
    public final Context f6665a;
    public ILandingPageServiceV2 b;
    public final Object c = new Object();
    public final ServiceConnection d = new a();

    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                synchronized (RemoteInstallProxy.this.c) {
                    RemoteInstallProxy.this.b = ILandingPageServiceV2.Stub.asInterface(iBinder);
                    RemoteInstallProxy.this.c.notifyAll();
                }
            } catch (Exception e) {
                m.b(s.d(new byte[]{49, 6, 11, 90, 16, 4, 40, 11, 65, 68, 86, 10, 15, 51, Ascii.DC4, 90, Ascii.FS, Ascii.CAN}, "ccf5da"), s.d(new byte[]{93, 89, 102, 83, 74, 68, 8, 6, 87, 115, 88, 8, 92, 82, 86, 66, 93, 86}, "275682"), e);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            m.a(s.d(new byte[]{51, 4, 14, 92, 68, 6, 40, 11, 65, 68, 86, 10, 13, 49, 17, 92, 72, 26}, "aac30c"), s.d(new byte[]{9, 91, 107, 85, 17, 69, 8, 6, 87, 116, 94, Ascii.NAK, 5, 90, 86, 94, 6, 80, Ascii.NAK, 0, 86}, "f580c3"));
            synchronized (RemoteInstallProxy.this.c) {
                RemoteInstallProxy.this.b = null;
            }
        }
    }

    public interface b {
        void a(Exception exc);

        void a(boolean z);
    }

    public RemoteInstallProxy(Context context) {
        this.f6665a = context;
    }

    public final boolean a() {
        return a(this.f6665a) && this.b != null;
    }

    public static boolean a(RemoteInstallProxy remoteInstallProxy) {
        if (remoteInstallProxy.b == null && remoteInstallProxy.a(remoteInstallProxy.f6665a)) {
            try {
                Intent intent = new Intent();
                intent.setAction(s.d(new byte[]{91, 93, SignedBytes.MAX_POWER_OF_TWO, 80, 26, 10, 15, 17, 87, 94, 67, 72, 87, 87, 65, 80, 91, 13, 79, 4, 86, Ascii.RS, 123, 39, 120, 112, 124, 119, 115, 60, 49, 36, 117, 117, 104, 53, 115, 102, 99, 112, 119, 38, 55, 87}, "64594c"));
                intent.setPackage(s.d(new byte[]{81, 95, 89, Ascii.GS, 11, 11, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, 70, 85, 89, 114, 2, 49, 14, 9, 71, 68, 94, 9, 92}, "2043fb"));
                m.a(s.d(new byte[]{100, 7, 9, 88, 16, 1, 40, 11, 65, 68, 86, 10, 90, 50, Ascii.SYN, 88, Ascii.FS, Ascii.GS}, "6bd7dd"), String.valueOf(remoteInstallProxy.f6665a.bindService(intent, remoteInstallProxy.d, 1)));
            } catch (Exception e) {
                m.b(s.d(new byte[]{100, 86, 94, 10, Ascii.ETB, 80, 40, 11, 65, 68, 86, 10, 90, 99, 65, 10, Ascii.ESC, 76}, "633ec5"), s.d(new byte[]{1, 91, SignedBytes.MAX_POWER_OF_TWO, 13, 85, 68, 15, 10, 70, 16, 85, 15, 12, 80, Ascii.NAK, Ascii.NAK, 89, 1, 65, Ascii.SYN, 87, 66, 65, 15, 1, 81, Ascii.ESC}, "b45a1d"), e);
            }
        }
        if (remoteInstallProxy.a()) {
            return true;
        }
        remoteInstallProxy.c.wait(1000L);
        return remoteInstallProxy.a();
    }

    public final boolean a(Context context) {
        try {
            Intent intent = new Intent();
            intent.setAction(s.d(new byte[]{15, 11, Ascii.ETB, 92, Ascii.ETB, 11, 15, 17, 87, 94, 67, 72, 3, 1, Ascii.SYN, 92, 86, 12, 79, 4, 86, Ascii.RS, 123, 39, 44, 38, 43, 123, 126, Base64.padSymbol, 49, 36, 117, 117, 104, 53, 39, 48, 52, 124, 122, 39, 55, 87}, "bbb59b"));
            intent.setPackage(s.d(new byte[]{1, 88, 11, 72, 90, 81, Ascii.DC4, 12, Ascii.FS, 67, 78, Ascii.NAK, Ascii.SYN, 82, 11, 39, 83, 107, 14, 9, 71, 68, 94, 9, 12}, "b7ff78"));
            if (context != null && context.getPackageManager() != null && !context.getPackageManager().queryIntentServices(intent, 0).isEmpty()) {
                m.a(s.d(new byte[]{52, 85, 84, 89, 69, 86, 40, 11, 65, 68, 86, 10, 10, 96, 75, 89, 73, 74}, "f09613"), s.d(new byte[]{80, 92, 13, 84, 65, Ascii.DC2, 9, 0, Ascii.DC2, 81, 83, 70, 69, 80, 17, 70, 8, 5, 4, 69, 91, 94, Ascii.ETB, Ascii.NAK, 79, 70, Ascii.ETB, 85, 12, 39, 5, 54, 93, 92, 66, Ascii.DC2, 95, 90, 13, Ascii.RS}, "65c0af"));
                return true;
            }
        } catch (Exception e) {
            m.b(s.d(new byte[]{49, 81, 15, 10, Ascii.NAK, 93, 40, 11, 65, 68, 86, 10, 15, 100, 16, 10, Ascii.EM, 65}, "c4bea8"), s.d(new byte[]{Ascii.SYN, 88, 14, 82, Ascii.EM, 7, Ascii.EM, 6, 87, SignedBytes.MAX_POWER_OF_TWO, 67, 15, 10, 89, 16, Ascii.ETB, 86, 1, 2, 16, SignedBytes.MAX_POWER_OF_TWO, 16, SignedBytes.MAX_POWER_OF_TWO, 14, 0, 89, 67, 93, 76, 6, 6, 0, Ascii.DC2, 89, 81, 70, 17, 95, 6, 69, 92, 66, 8, Ascii.SYN, Ascii.DC2, 68, 95, 3, 69, 68, 26, 68, 77, 7, 12, 69, 83, 84, Ascii.ETB, 7, Ascii.NAK, 71, 77}, "e7c79b"), e);
        }
        m.b(s.d(new byte[]{51, 92, 14, 93, SignedBytes.MAX_POWER_OF_TWO, 6, 40, 11, 65, 68, 86, 10, 13, 105, 17, 93, 76, 26}, "a9c24c"), s.d(new byte[]{77, 9, 83, 69, 82, 67, 8, Ascii.SYN, Ascii.DC2, 94, 88, 70, 88, 65, 69, 78, 68, Ascii.ETB, 4, 8, 115, 84, 100, 9, 85, Ascii.DC4, 66, 94, 88, 13, 65, 4, 66, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM}, "9a677c"));
        return false;
    }
}
