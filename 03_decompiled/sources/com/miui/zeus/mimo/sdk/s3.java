package com.miui.zeus.mimo.sdk;

import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.click.RemoteInstallProxy;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class s3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6864a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ RemoteInstallProxy.b d;
    public final /* synthetic */ RemoteInstallProxy e;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f6865a;

        public a(boolean z) {
            this.f6865a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            s3.this.d.a(this.f6865a);
        }
    }

    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Exception f6866a;

        public b(Exception exc) {
            this.f6866a = exc;
        }

        @Override // java.lang.Runnable
        public void run() {
            s3.this.d.a(false);
            s3.this.d.a(this.f6866a);
        }
    }

    public s3(RemoteInstallProxy remoteInstallProxy, String str, String str2, String str3, RemoteInstallProxy.b bVar) {
        this.e = remoteInstallProxy;
        this.f6864a = str;
        this.b = str2;
        this.c = str3;
        this.d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemoteInstallProxy remoteInstallProxy;
        boolean z;
        try {
            try {
                try {
                    synchronized (this.e.c) {
                        try {
                            if (RemoteInstallProxy.a(this.e)) {
                                m.a(ijiami_1011.s.s.s.d(new byte[]{101, 3, 15, 93, Ascii.ETB, 4, 40, 11, 65, 68, 86, 10, 91, 54, 16, 93, Ascii.ESC, Ascii.CAN}, "7fb2ca"), ijiami_1011.s.s.s.d(new byte[]{74, 81, 84, 83, 79, Ascii.EM, Ascii.NAK, 10, Ascii.DC2, 92, 86, 19, 86, 87, 93, 13}, "845769") + this.f6864a + ijiami_1011.s.s.s.d(new byte[]{19, 16, 13, 81, 17, 92, Ascii.DC2, 4}, "3fd011"));
                                z = this.e.b.handleDeeplinkViaMsa(this.b, this.f6864a, this.c);
                            } else {
                                z = false;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    o8.d(new a(z));
                } catch (Exception e) {
                    m.b(ijiami_1011.s.s.s.d(new byte[]{107, 6, 9, 89, 71, 84, 40, 11, 65, 68, 86, 10, 85, 51, Ascii.SYN, 89, 75, 72}, "9cd631"), ijiami_1011.s.s.s.d(new byte[]{74, 81, 92, 86, Ascii.DC2, 82, 65, 13, 83, 94, 83, 10, 93, Ascii.DC4, 84, Ascii.EM, 92, Ascii.ETB}, "8419f7"), e);
                    o8.d(new b(e));
                    if (!this.e.a()) {
                        return;
                    }
                    RemoteInstallProxy remoteInstallProxy2 = this.e;
                    remoteInstallProxy2.f6665a.unbindService(remoteInstallProxy2.d);
                    remoteInstallProxy = this.e;
                }
                if (this.e.a()) {
                    RemoteInstallProxy remoteInstallProxy3 = this.e;
                    remoteInstallProxy3.f6665a.unbindService(remoteInstallProxy3.d);
                    remoteInstallProxy = this.e;
                    remoteInstallProxy.b = null;
                }
            } catch (Throwable th2) {
                try {
                    if (this.e.a()) {
                        RemoteInstallProxy remoteInstallProxy4 = this.e;
                        remoteInstallProxy4.f6665a.unbindService(remoteInstallProxy4.d);
                        this.e.b = null;
                    }
                } catch (Exception unused) {
                }
                throw th2;
            }
        } catch (Exception unused2) {
        }
    }
}
