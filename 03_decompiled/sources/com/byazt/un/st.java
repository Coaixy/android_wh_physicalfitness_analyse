package com.byazt.un;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.aa.Collector;
import com.byazt.gk.lg;
import com.byazt.oeb.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DUMMY_VOICE_SLEEP, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st {
    public static volatile k dm = null;

    @SuppressLint({"StaticFieldLeak"})
    public static volatile com.byazt.gk.dm eb = null;
    public static boolean ix = true;
    public static ix k = null;
    public static ConcurrentHashMap<String, String> l = new ConcurrentHashMap<>(4);
    public static boolean mi = false;
    public static boolean re = true;

    @SuppressLint({"StaticFieldLeak"})
    public static lg st;

    public static boolean dm() {
        return true;
    }

    public static String eb() {
        lg lgVar = st;
        if (lgVar != null) {
            return lgVar.ax();
        }
        return null;
    }

    public static void ix() {
        com.byazt.yw.k.st();
    }

    public static ix k() {
        return k;
    }

    public static k l() {
        return dm;
    }

    public static String lg() {
        lg lgVar = st;
        return lgVar != null ? lgVar.mi() : "";
    }

    public static String m() {
        lg lgVar = st;
        return lgVar != null ? lgVar.m() : "";
    }

    public static String mi() {
        lg lgVar = st;
        return lgVar != null ? lgVar.dm() : "";
    }

    @Nullable
    public static JSONObject re() {
        if (eb != null) {
            return eb.jf();
        }
        return null;
    }

    @NonNull
    public static l sl() {
        return com.byazt.oeb.st.st();
    }

    public static void st(@NonNull Context context, @NonNull dm dmVar) {
        if (eb != null) {
            m.ix(new RuntimeException("Init Twice!"));
            return;
        }
        if (dmVar.mp() == null) {
            m.ix(new RuntimeException("need to involve setSensitiveInfoProvider!"));
            return;
        }
        Application application = (Application) context.getApplicationContext();
        com.byazt.yw.k eb2 = com.byazt.yw.k.eb();
        com.byazt.gk.dm dmVar2 = new com.byazt.gk.dm(application, dmVar);
        eb = dmVar2;
        lg lgVar = new lg(application, dmVar2);
        eb2.st(application, dmVar2, lgVar, new com.byazt.aa.st(dmVar.m()));
        st = lgVar;
        if (eb.f()) {
            application.registerReceiver(new Collector(), new IntentFilter());
        }
        m.k("Inited", null);
    }

    public static dm t() {
        if (eb != null) {
            return eb.oj();
        }
        return null;
    }

    public static String v() {
        lg lgVar = st;
        return lgVar != null ? lgVar.v() : "";
    }

    public static void ix(@NonNull String str, @NonNull JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() <= 0) {
            m.ix("call onEventData with invalid params, return", null);
            return;
        }
        try {
            com.byazt.yw.k.st(new com.byazt.oyg.k(str, jSONObject));
        } catch (Exception e) {
            m.l("call onEventData get exception: ", e);
        }
    }

    public static void st(boolean z) {
        ix = z;
    }

    public static void st() {
        lg lgVar;
        if (!ix || (lgVar = st) == null) {
            return;
        }
        lgVar.k();
    }

    public static void st(HashMap<String, Object> hashMap) {
        lg lgVar = st;
        if (lgVar != null) {
            lgVar.st(hashMap);
        }
    }

    public static <T> T st(String str, T t) {
        lg lgVar = st;
        if (lgVar != null) {
            return (T) lgVar.st(str, t);
        }
        return null;
    }

    public static void st(@NonNull String str, @Nullable JSONObject jSONObject) {
        com.byazt.yw.k.st(new com.byazt.oyg.eb(str, false, jSONObject != null ? jSONObject.toString() : null));
    }

    public static void st(@NonNull String str, @Nullable JSONObject jSONObject, int i) {
        com.byazt.yw.k.st(new com.byazt.oyg.eb(str, false, jSONObject != null ? jSONObject.toString() : null, i));
    }

    public static void st(@NonNull String str, @Nullable Bundle bundle) {
        JSONObject jSONObject = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        for (String str2 : bundle.keySet()) {
                            jSONObject2.put(str2, bundle.get(str2));
                        }
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject = jSONObject2;
                        m.ix(th);
                        st(str, jSONObject);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        st(str, jSONObject);
    }

    public static void st(@NonNull String str, @Nullable Bundle bundle, int i) {
        JSONObject jSONObject = null;
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        for (String str2 : bundle.keySet()) {
                            jSONObject2.put(str2, bundle.get(str2));
                        }
                        jSONObject = jSONObject2;
                    } catch (Throwable th) {
                        th = th;
                        jSONObject = jSONObject2;
                        m.ix(th);
                        st(str, jSONObject, i);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        st(str, jSONObject, i);
    }

    @AnyThread
    public static void st(@Nullable eb ebVar) {
        com.byazt.wax.mi.st(ebVar);
    }
}
