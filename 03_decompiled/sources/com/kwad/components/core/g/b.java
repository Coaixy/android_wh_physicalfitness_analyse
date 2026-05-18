package com.kwad.components.core.g;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.d.c;
import com.kwad.sdk.k.a.d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.SystemUtil;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.be;
import com.kwad.sdk.utils.bf;
import com.kwad.sdk.utils.bt;
import com.kwad.sdk.utils.s;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b extends com.kwad.sdk.commercial.c.a {
    public int RA;
    public int RB;
    public int RC;
    public int RD;
    public int Rn;
    public boolean Ro;
    public boolean Rp;
    public boolean Rr;
    public String Rs;
    public boolean Rt;
    public long Rv;
    public double Rw;
    public boolean Rx;
    public List<String> Ry;
    public double Rz;
    public int defaultType;
    public int Rq = -1;
    public int Ru = -1;
    private boolean RE = false;
    private boolean RF = false;
    private boolean RG = false;
    private Context mContext = ServiceProvider.TU();

    private b() {
    }

    private static void a(b bVar) {
        try {
            String KJ = e.KJ();
            if (TextUtils.isEmpty(KJ)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(KJ);
            if (jSONObject.optBoolean("enableSlidingTrajectory", false)) {
                Pair<List<String>, Double> IF = com.kwad.sdk.core.e.IF();
                bVar.Ry = (List) IF.first;
                bVar.Rz = ((Double) IF.second).doubleValue();
                bVar.RE = true;
            }
            if (jSONObject.optBoolean("enableAccessibility", false)) {
                bVar.Ro = ((Boolean) bt.eE(bVar.mContext).first).booleanValue();
                bVar.Rp = ((Boolean) bt.eE(bVar.mContext).second).booleanValue();
                bVar.RF = true;
            }
            if (jSONObject.optBoolean("enableKeyguardSecure", false)) {
                bVar.Rx = ar(bVar.mContext);
                bVar.RG = true;
            }
        } catch (Throwable th) {
            c.printStackTrace(th);
        }
    }

    private static String ap(Context context) {
        int e = aq.e(context, bf.dS(context), be.useNetworkStateDisable());
        return e != 1 ? e != 2 ? e != 3 ? "unknown" : "CUCC" : "CTCC" : "CMCC";
    }

    private static int aq(Context context) {
        if (context == null) {
            return -1;
        }
        return context.getResources().getDisplayMetrics().densityDpi;
    }

    private static boolean ar(Context context) {
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (keyguardManager != null) {
                return keyguardManager.isKeyguardSecure();
            }
            return false;
        } catch (Throwable th) {
            c.printStackTrace(th);
            return false;
        }
    }

    private static int as(@NonNull Context context) {
        if (e.al(512L)) {
            return -1;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        try {
            Intent registerReceiver = context.registerReceiver(null, intentFilter);
            if (registerReceiver == null) {
                return -1;
            }
            int intExtra = registerReceiver.getIntExtra("plugged", -1);
            int i = 2;
            if (intExtra != 2) {
                i = 1;
                if (intExtra != 1) {
                    i = 4;
                    if (intExtra != 4) {
                        return intExtra == 0 ? 0 : -1;
                    }
                }
            }
            return i;
        } catch (Exception e) {
            c.printStackTrace(e);
            return -1;
        }
    }

    private static JSONObject b(b bVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            ac.putValue(jSONObject, "c_batterylevel", bVar.Rn);
            ac.putValue(jSONObject, "c_charging", bVar.Rq);
            ac.putValue(jSONObject, "is_cheat_user", bVar.Rr);
            ac.putValue(jSONObject, "c_operator", bVar.Rs);
            ac.putValue(jSONObject, "t_root", bVar.Rt);
            ac.putValue(jSONObject, "c_screenlight", bVar.Ru);
            ac.putValue(jSONObject, "c_total_memory", bVar.Rv);
            ac.putValue(jSONObject, "c_volume", bVar.Rw);
            ac.putValue(jSONObject, "c_screen_height", bVar.RB);
            ac.putValue(jSONObject, "c_screen_width", bVar.RC);
            ac.putValue(jSONObject, "density_dpi", bVar.RD);
            ac.putValue(jSONObject, "default_type", bVar.defaultType);
            if (bVar.RE) {
                if (!bVar.Ry.isEmpty()) {
                    ac.putValue(jSONObject, "s_origin_points", bVar.Ry);
                }
                double d = bVar.Rz;
                if (d != 0.0d) {
                    ac.putValue(jSONObject, "s_swipe_max_curvature", d);
                }
            }
            if (bVar.RF) {
                ac.putValue(jSONObject, "t_accessibility_enabled", bVar.Ro);
                ac.putValue(jSONObject, "t_accessibility_service_existed", bVar.Rp);
            }
            if (bVar.RG) {
                ac.putValue(jSONObject, "t_is_keyguard_secure", bVar.Rx);
            }
        } catch (Throwable th) {
            c.printStackTrace(th);
        }
        return jSONObject;
    }

    private static int getScreenHeight(Context context) {
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    private static int getScreenWidth(Context context) {
        if (context == null) {
            return 0;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static b qH() {
        b bVar = new b();
        bVar.Rn = bt.er(bVar.mContext);
        bVar.Rs = ap(bVar.mContext);
        bVar.Rq = as(bVar.mContext);
        bVar.Rt = qI();
        bVar.Ru = SystemUtil.eq(bVar.mContext);
        bVar.Rv = bt.es(bVar.mContext);
        bVar.Rw = SystemUtil.ep(bVar.mContext);
        bVar.RD = aq(bVar.mContext);
        bVar.RB = getScreenHeight(bVar.mContext);
        bVar.RC = getScreenWidth(bVar.mContext);
        a(bVar);
        bVar.defaultType = 1;
        return bVar;
    }

    private static boolean qI() {
        d Uv = s.Uv();
        return Uv != null && Uv.bly == 1;
    }

    public final b aI(boolean z) {
        this.Rr = z;
        return this;
    }

    public final b aK(int i) {
        this.RA = i;
        return this;
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final void parseJson(@Nullable JSONObject jSONObject) {
        a(this, jSONObject);
    }

    @Override // com.kwad.sdk.core.response.a.a, com.kwad.sdk.core.b
    public final JSONObject toJson() {
        return b(this);
    }

    private static void a(b bVar, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                bVar.Rn = jSONObject.optInt("c_batterylevel");
                bVar.Ro = jSONObject.optBoolean("t_accessibility_enabled");
                bVar.Rp = jSONObject.optBoolean("t_accessibility_service_existed");
                bVar.Rq = jSONObject.optInt("c_charging");
                bVar.Rr = jSONObject.optBoolean("is_cheat_user");
                bVar.Rs = jSONObject.optString("c_operator");
                bVar.Rt = jSONObject.optBoolean("t_root");
                bVar.Ru = jSONObject.optInt("c_screenlight");
                bVar.Rv = jSONObject.optLong("c_total_memory");
                bVar.Rw = jSONObject.optDouble("c_volume");
                bVar.Rx = jSONObject.optBoolean("t_is_keyguard_secure");
                bVar.Ry = ac.h(jSONObject.optJSONArray("s_origin_points"));
                bVar.Rz = jSONObject.optDouble("s_swipe_max_curvature");
                bVar.RD = jSONObject.optInt("density_dpi");
                bVar.RB = jSONObject.optInt("c_screen_height");
                bVar.RC = jSONObject.optInt("c_screen_width");
                bVar.defaultType = jSONObject.optInt("default_type");
            } catch (Throwable th) {
                c.printStackTrace(th);
            }
        }
    }
}
