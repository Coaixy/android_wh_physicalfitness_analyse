package com.byazt.nc;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hd.qj;
import com.byazt.hd.z;
import com.byazt.hv.dm;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.iv.v;
import com.byazt.nc.eb;
import com.byazt.nf.mi;
import com.byazt.tmb.id;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.smtt.sdk.TbsListener;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k {
    public static volatile k st;
    public boolean ix;
    public Object l;
    public AtomicBoolean k = new AtomicBoolean(false);
    public AtomicInteger eb = new AtomicInteger(3);
    public AtomicBoolean re = new AtomicBoolean(false);

    private k() {
        this.ix = false;
        try {
            Object obj = Build.class.getDeclaredField("SDK_VERSION_NAME").get(null);
            if (obj instanceof String) {
                Locale locale = Locale.ROOT;
                this.ix = "android 5.3.1".toLowerCase(locale).compareTo(((String) obj).toLowerCase(locale)) <= 0;
            }
        } catch (Throwable unused) {
            this.ix = false;
        }
    }

    private void eb() {
        mi.st(new Runnable() { // from class: com.byazt.nc.k.2
            @Override // java.lang.Runnable
            public void run() {
                z.ix(jf.getContext(), "跳转微信失败。", 1, 17, 0, 0);
            }
        });
    }

    private boolean k() {
        if (jf.getContext() == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage("com.tencent.mm");
        if (v.st(intent, 0).size() > 0) {
            return true;
        }
        if (uh.gi()) {
            return false;
        }
        return uh.ix("com.tencent.mm");
    }

    public static k l() {
        if (st == null) {
            synchronized (k.class) {
                try {
                    if (st == null) {
                        st = new k();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public int ix() {
        return this.ix ? 1 : 0;
    }

    public boolean st() {
        return this.ix;
    }

    private void st(String str) {
        Method st2;
        if (!this.k.get() && this.eb.getAndDecrement() > 0) {
            if (TextUtils.isEmpty(str)) {
                st("wc_init_fail", "error_appid");
                return;
            }
            if (!k()) {
                st("wc_init_fail", "error_no_wechat");
                return;
            }
            if (!this.ix) {
                st("wc_init_fail", "error_no_sdk");
                return;
            }
            try {
                Method st3 = qj.st("com.tencent.mm.opensdk.openapi.WXAPIFactory", "createWXAPI", Context.class, String.class);
                if (st3 != null) {
                    Function<SparseArray<Object>, Object> an = dm.iy().an();
                    Object apply = an != null ? an.apply(com.byazt.kz.k.st().st(3).st(Context.class).ix()) : null;
                    if (apply == null) {
                        apply = jf.getContext();
                    }
                    if (apply == null && (st2 = qj.st("com.bytedance.sdk.openadsdk.TTAppContextHolder", "getContext", new Class[0])) != null) {
                        apply = st2.invoke(null, null);
                    }
                    if (apply == null) {
                        st("wc_init_fail", "error_sdk");
                        return;
                    }
                    this.l = st3.invoke(null, apply, str);
                    st("wc_init_suc", "");
                    this.k.set(true);
                }
            } catch (Throwable th) {
                st("wc_init_fail", "error_sdk_" + th.getMessage());
            }
        }
    }

    private void st(String str, String str2) {
        try {
            final com.byazt.ir.ix<com.byazt.ir.ix> ix = com.byazt.ir.ix.ix();
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_message", str2);
                ix.ix(jSONObject.toString());
            }
            ix.st(str);
            ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.nc.k.1
                @Override // com.byazt.lvb.st
                public com.byazt.ir.st st() {
                    return ix;
                }
            }, str);
        } catch (Throwable unused) {
        }
    }

    public void st(zw zwVar, String str, String str2, final eb.st stVar, String str3, boolean z) {
        try {
            if (zwVar == null) {
                stVar.ix();
                eb();
                return;
            }
            id xv = zwVar.xv();
            if (xv == null) {
                st("wc_init_fail", "wechat data is null");
                stVar.ix();
                eb();
                return;
            }
            st(xv.dm());
            if (this.l == null) {
                stVar.ix();
                eb();
                return;
            }
            Object newInstance = WXLaunchMiniProgram.Req.class.newInstance();
            Field declaredField = WXLaunchMiniProgram.Req.class.getDeclaredField("userName");
            declaredField.setAccessible(true);
            declaredField.set(newInstance, str);
            Field declaredField2 = WXLaunchMiniProgram.Req.class.getDeclaredField("path");
            declaredField2.setAccessible(true);
            declaredField2.set(newInstance, str2);
            Field declaredField3 = WXLaunchMiniProgram.Req.class.getDeclaredField("miniprogramType");
            declaredField3.setAccessible(true);
            try {
                declaredField3.set(newInstance, WXLaunchMiniProgram.Req.class.getDeclaredField("MINIPTOGRAM_TYPE_RELEASE").get(null));
            } catch (Throwable unused) {
                declaredField3.set(newInstance, 0);
            }
            Method method = this.l.getClass().getMethod("sendReq", WXLaunchMiniProgram.Req.class.getSuperclass());
            xv.ix(2);
            com.byazt.zc.k.st(zwVar, str3, "deeplink_success_realtime", (Throwable) null);
            HashMap hashMap = new HashMap();
            hashMap.put("source", "WeChatOpenSdkProcessor");
            com.byazt.zc.k.dm(zwVar, str3, "open_url_app", hashMap);
            com.byazt.zc.dm.st().st(zwVar, str3, z, false);
            method.invoke(this.l, newInstance);
            mi.st(new Runnable() { // from class: com.byazt.nc.k.3
                @Override // java.lang.Runnable
                public void run() {
                    stVar.st();
                }
            });
        } catch (Throwable th) {
            st("wc_init_fail", "invoke:" + th.getMessage());
            stVar.ix();
            eb();
        }
    }
}
