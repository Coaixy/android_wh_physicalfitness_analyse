package com.zx.a.I8b7;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.cdo.oaps.ad.Launcher;
import com.zx.a.I8b7.f0;
import com.zx.a.I8b7.i4;
import com.zx.sdk.api.Callback;
import com.zx.sdk.api.PermissionCallback;
import com.zx.sdk.api.SAIDCallback;
import com.zx.sdk.api.ZXApi;
import com.zx.sdk.api.ZXIDChangedListener;
import com.zx.sdk.api.ZXIDListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class r2 implements ZXApi {

    /* renamed from: a, reason: collision with root package name */
    public String f12701a;

    public r2(String str) throws IllegalStateException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalStateException("ZX_APPID not found");
        }
        this.f12701a = str;
    }

    @Override // com.zx.sdk.api.ZXApi
    public void addZXIDChangedListener(ZXIDChangedListener zXIDChangedListener) {
        try {
            f0.b.f12637a.a(this.f12701a, "addZXIDChangedListener", "");
            i3 b = i3.b();
            String str = this.f12701a;
            b.getClass();
            i4.f.f12665a.f12664a.execute(new p3(b, str, zXIDChangedListener));
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager.registerListener(listener) failed: "));
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public void allowPermissionDialog(boolean z) {
        try {
            f0.b.f12637a.a(this.f12701a, "allowPermissionDialog", "enable=" + z);
            i3 b = i3.b();
            b.getClass();
            i4.f.f12665a.f12664a.execute(new n3(b, z));
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager.allowPermissionDialog failed: "));
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public void checkPermission(Activity activity, PermissionCallback permissionCallback) {
        try {
            f0.b.f12637a.a(this.f12701a, "checkPermission", "");
            if (permissionCallback == null) {
                return;
            }
            i3 b = i3.b();
            b.getClass();
            i4.f.f12665a.f12664a.execute(new h3(b, permissionCallback, activity));
        } catch (Throwable th) {
            y.b(th.getMessage());
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public void getAuthToken(Callback callback) {
        try {
            f0.b.f12637a.a(this.f12701a, "getAuthToken", "");
            if (callback == null) {
                return;
            }
            i3 b = i3.b();
            String str = this.f12701a;
            b.getClass();
            i4.f.f12665a.f12664a.execute(new l3(b, str, callback));
        } catch (Throwable th) {
            y.b(th.getMessage());
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public void getOpenID(Callback callback, Context context) {
        try {
            f0.b.f12637a.a(this.f12701a, "getOpenID", "");
            if (callback != null) {
                i3 b = i3.b();
                b.getClass();
                i4.f.f12665a.c.execute(new e3(b, context, callback));
            }
        } catch (Throwable th) {
            if (callback != null) {
                callback.onFailed(10000, th.getMessage());
            }
            r3.a(th, q3.a("ZXManager.getOpenID(cb) failed: "));
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public void getSAID(String str, String str2, String str3, String str4, String str5, SAIDCallback sAIDCallback) {
        try {
            f0.b.f12637a.a(this.f12701a, "getUAID", "");
            if (sAIDCallback != null) {
                i3 b = i3.b();
                String str6 = this.f12701a;
                b.getClass();
                i4.f.f12665a.f12664a.execute(new j3(b, str6, str, str2, str3, str4, str5, sAIDCallback));
            }
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager getSAID onFailed:"));
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public void getTag(Callback callback) {
        try {
            f0.b.f12637a.a(this.f12701a, "getTag", "");
            if (callback == null) {
                return;
            }
            i3 b = i3.b();
            String str = this.f12701a;
            b.getClass();
            i4.f.f12665a.f12664a.execute(new k3(b, str, callback));
        } catch (Throwable th) {
            y.b(th.getMessage());
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public String getVersion() {
        f0.b.f12637a.a(this.f12701a, "getVersion", "");
        return "3.3.7.58976";
    }

    @Override // com.zx.sdk.api.ZXApi
    public void getZXID(ZXIDListener zXIDListener) {
        try {
            f0.b.f12637a.a(this.f12701a, "getZXID", "");
            if (zXIDListener != null) {
                i3 b = i3.b();
                String str = this.f12701a;
                b.getClass();
                i4.f.f12665a.f12664a.execute(new d3(b, str, zXIDListener));
            }
        } catch (Throwable th) {
            if (zXIDListener != null) {
                zXIDListener.onFailed(10000, th.getMessage());
            }
            r3.a(th, q3.a("ZXManager.getZXID(zxidListener) failed: "));
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public void init(Context context) {
        try {
            f0.b.f12637a.a(this.f12701a, "init", "");
            i3.a(context);
        } catch (Throwable th) {
            y.b("ZXManager.init failed:" + th);
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public String invoke(String str, String str2) {
        try {
            f0.b.f12637a.a(this.f12701a, Launcher.Method.INVOKE_CALLBACK, "method=" + str + "&argument" + str2);
            return i3.b().a(str, str2);
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager.invoke failed: "));
            return null;
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public boolean isAllowPermissionDialog() {
        try {
            f0.b.f12637a.a(this.f12701a, "isAllowPermissionDialog", "");
            i3.b().getClass();
            return x3.u == 1;
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager.isAllowPermissionDialog failed: "));
            return false;
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public boolean isEnable() {
        try {
            f0.b.f12637a.a(this.f12701a, "isEnable", "");
            i3.b().getClass();
            return x3.t == 1;
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager.isEnable failed: "));
            return false;
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public void setDebug(boolean z) {
        try {
            f0.b.f12637a.a(this.f12701a, "setDebug", "isDebug=" + z);
            i3 b = i3.b();
            b.getClass();
            i4.f.f12665a.f12664a.execute(new o3(b, z));
        } catch (Throwable th) {
            y.b(th.getMessage());
        }
    }

    @Override // com.zx.sdk.api.ZXApi
    public void setEnable(boolean z) {
        try {
            f0.b.f12637a.a(this.f12701a, "setEnable", "enable=" + z);
            i3 b = i3.b();
            b.getClass();
            i4.f.f12665a.f12664a.execute(new m3(b, z));
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager.setEnable failed: "));
        }
    }
}
