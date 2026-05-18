package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0003nsl.mg;
import com.igexin.push.g.q;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class hs {

    /* renamed from: a, reason: collision with root package name */
    private static volatile boolean f2734a = false;
    private static volatile boolean b = false;
    private static volatile boolean c = false;
    private static volatile boolean d = false;
    private static volatile boolean e = false;
    private static volatile boolean f = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, mg.b bVar) {
        mg.b.a aVar = bVar.g;
        if (aVar != null) {
            fz.a(context, "is_exception_log_update", aVar.f2960a);
        }
        JSONObject jSONObject = bVar.f;
        a(context, jSONObject);
        f(context, jSONObject);
        e(context, jSONObject);
        b(context, jSONObject);
        c(context, jSONObject);
        d(context, jSONObject);
        g(context, jSONObject);
        h(context, jSONObject);
        i(context, jSONObject);
        j(context, jSONObject);
        k(context, jSONObject);
        l(context, jSONObject);
        fz.a(context, "cloud_update_timestamp", System.currentTimeMillis());
    }

    private static void c(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("17K")) {
                fz.a(context, "tts_new_able", mg.a(jSONObject.getJSONObject("17K").optString("able"), true));
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadTtsNewConfig(Context context, JSONObject jsonObject)");
        }
    }

    private static void d(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("17R")) {
                fz.a(context, "eyrie_view_able", mg.a(jSONObject.getJSONObject("17R").optString("able"), true));
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadEyrieViewConfig(Context context, JSONObject jsonObject)");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(final Context context) {
        try {
            mr a2 = hx.a();
            try {
                a2.a(fz.b(context, "is_exception_log_update", true));
                nv.a(context, a2);
            } catch (me e2) {
                e2.printStackTrace();
            }
            mg.a(context, a2, "11K;14P;14Q;15F;15Q;16V;165;17K;17R;17E;185;186;18Z;1A3;1A2", new mg.a() { // from class: com.amap.api.col.3nsl.hs.2
                @Override // com.amap.api.col.3nsl.mg.a
                public final void a(mg.b bVar) {
                    hs.b(context, bVar);
                }
            });
            synchronized (hs.class) {
                try {
                    Locale locale = Locale.US;
                    if (!new SimpleDateFormat("yyyy-MM-dd", locale).format(new Date()).equals(new SimpleDateFormat("yyyy-MM-dd", locale).format(new Date(fz.a(context, "cloud_update_timestamp"))))) {
                        mg.a(context, a2, (String) null, (Map<String, String>) null);
                        fz.a(context, "cloud_update_timestamp", System.currentTimeMillis());
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadAuthConfig(Context context)");
        }
    }

    private static void g(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("17E")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("17E");
                boolean a2 = mg.a(jSONObject2.optString("able"), true);
                boolean a3 = mg.a(jSONObject2.optString("mobile"), false);
                boolean a4 = mg.a(jSONObject2.optString("debugwrite"), true);
                boolean a5 = mg.a(jSONObject2.optString("debugupload"), false);
                boolean a6 = mg.a(jSONObject2.optString("forcedUpload"), false);
                fz.a(context, "full_link_log_able", a2);
                fz.a(context, "full_link_log_mobile", a3);
                fz.a(context, "full_link_log_debug_write", a4);
                fz.a(context, "full_link_log_debug_upload", a5);
                fz.a(context, "full_link_log_forced_upload", a6);
                gn.a(a2, a3, a4, a5, a6);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadFullLinkLogConfig(Context context, JSONObject jsonObject)");
        }
    }

    private static void h(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("185")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("185");
                boolean a2 = mg.a(jSONObject2.optString("rideAble"), true);
                boolean a3 = mg.a(jSONObject2.optString("walkAble"), true);
                boolean a4 = mg.a(jSONObject2.optString("truckAble"), true);
                int optInt = jSONObject2.optInt("rideMaxLength", 1200);
                int optInt2 = jSONObject2.optInt("walkMaxLength", 100);
                int optInt3 = jSONObject2.optInt("truckMaxLength", 5000);
                fz.a(context, "route_dis_limit_ride_able", a2);
                fz.a(context, "route_dis_limit_walk_able", a3);
                fz.a(context, "route_dis_limit_truck_able", a4);
                fz.a(context, "route_dis_limit_ride_max", optInt);
                fz.a(context, "route_dis_limit_walk_max", optInt2);
                fz.a(context, "route_dis_limit_truck_max", optInt3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadFullLinkLogConfig(Context context, JSONObject jsonObject)");
        }
    }

    private static void i(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("186")) {
                fz.a(context, "request_grid_cross_able", mg.a(jSONObject.getJSONObject("186").optString("able"), true));
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadFullLinkLogConfig(Context context, JSONObject jsonObject)");
        }
    }

    private static void j(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("18Z")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("18Z");
                boolean a2 = mg.a(jSONObject2.optString("isCustomCC"), true);
                boolean a3 = mg.a(jSONObject2.optString("yawOpt"), false);
                boolean a4 = mg.a(jSONObject2.optString("routeDD"), false);
                boolean a5 = mg.a(jSONObject2.optString("networkOpt"), false);
                boolean a6 = mg.a(jSONObject2.optString("snrDDAndP"), false);
                boolean a7 = mg.a(jSONObject2.optString("beltwayDD"), false);
                boolean a8 = mg.a(jSONObject2.optString("simpleLog"), false);
                boolean a9 = mg.a(jSONObject2.optString("detailLogW"), false);
                boolean a10 = mg.a(jSONObject2.optString("detailLogU"), false);
                fz.a(context, "pos_custom_config_able", a2);
                fz.a(context, "pos_yaw_opt_able", a3);
                fz.a(context, "pos_routingtiles_download_able", a4);
                fz.a(context, "pos_network_opt_able", a5);
                fz.a(context, "pos_snr_download_able", a6);
                fz.a(context, "pos_beltway_download_able", a7);
                fz.a(context, "pos_simple_log_able", a8);
                fz.a(context, "pos_detail_log_write_able", a9);
                fz.a(context, "pos_detail_log_upload_able", a10);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadFullLinkLogConfig(Context context, JSONObject jsonObject)");
        }
    }

    private static void k(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("1A3")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("1A3");
                fz.a(context, "ucmxjaQ==", jSONObject2.optString(ms.c("ucmxjaQ==")));
                fz.a(context, "lZGVjY2k=", jSONObject2.optString(ms.c("lZGVjY2k=")));
                fz.a(context, "LZW1tY2k=", jSONObject2.optString(ms.c("LZW1tY2k=")));
                fz.a(context, "MRGFya0dyZWVu", jSONObject2.optString(ms.c("MRGFya0dyZWVu")));
                fz.a(context, "MT3ZlclNwZWVk", jSONObject2.optString(ms.c("MT3ZlclNwZWVk")));
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "LCAC");
        }
    }

    private static void l(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("1A2")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("1A2");
                fz.a(context, "request_opt_record_able", jSONObject2.optString("optrecord"));
                fz.a(context, "log_opt_record_able", jSONObject2.optString("able"));
                fz.a(context, "log_opt_record_filter", jSONObject2.optString("isFilter"));
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadTbtOptrRecordControlConfig(Context context, JSONObject jsonObject)");
        }
    }

    public static void a(final Context context) {
        qc.a().b(new qd() { // from class: com.amap.api.col.3nsl.hs.1
            @Override // com.amap.api.col.p0003nsl.qd
            public final void runTask() {
                hs.f(context);
            }
        });
    }

    private static void e(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("15Q")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("15Q");
                boolean a2 = mg.a(jSONObject2.optString("able"), true);
                boolean a3 = mg.a(jSONObject2.optString("force"), true);
                fz.a(context, "tts_custom_able", a2);
                fz.a(context, "tts_custom_forcible", a3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadCustomTtsConfig(Context context, JSONObject jsonObject)");
        }
    }

    private static void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("15F")) {
                fz.a(context, "online_car_hailing_able", mg.a(jSONObject.getJSONObject("15F").optString("able"), true));
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadOnlineCarHailingConfig(Context context, JSONObject jsonObject)");
        }
    }

    public static void c(Context context) {
        if (context == null) {
            return;
        }
        f2734a = a(context, "ucmxjaQ==");
        b = a(context, "LZW1tY2k=");
        c = a(context, "lZGVjY2k=");
        d = a(context, "MRGFya0dyZWVu");
        f = a(context, "MT3ZlclNwZWVk");
    }

    public static boolean d() {
        return d;
    }

    public static void d(Context context) {
        if (context == null) {
            return;
        }
        e = a(context, "request_opt_record_able");
    }

    private static boolean a(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return mg.a(fz.b(context, str, ""), false);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                nv.c(th, "AuthUtils", "GCAC)");
            }
        }
        return false;
    }

    public static boolean e() {
        return e;
    }

    public static boolean c() {
        return c;
    }

    public static boolean a() {
        return f2734a;
    }

    private static void b(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("165")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("165");
                boolean a2 = mg.a(jSONObject2.optString("able"), true);
                boolean a3 = mg.a(jSONObject2.optString("cache"), false);
                fz.a(context, "car_network_locate_able", a2);
                fz.a(context, "car_network_locate_cache", a3);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadCarNetworkLocateConfig(Context context, JSONObject jsonObject)");
        }
    }

    private static void f(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has("14P")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("14P");
                int optInt = jSONObject2.optInt("bc");
                boolean optBoolean = jSONObject2.optBoolean("able");
                hq.c = optInt;
                hq.e = optBoolean;
                fz.a(context, "tts_statistics_rate", optInt);
                fz.a(context, "tts_statistics_able", optBoolean);
            }
            if (jSONObject.has("14Q")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("14Q");
                String optString = jSONObject3.optString(q.e);
                String optString2 = jSONObject3.optString("ky");
                boolean optBoolean2 = jSONObject3.optBoolean("able");
                if (TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString)) {
                    return;
                }
                String b2 = ms.b(optString2);
                String b3 = ms.b(optString);
                hq.f2733a = b2;
                hq.b = b3;
                fz.a(context, "t_a_i", b2);
                fz.a(context, "t_a_s", b3);
                fz.a(context, "tts_ali_able", optBoolean2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            nv.c(th, "AuthUtils", "loadOnlineTtsConfig(Context context, JSONObject jsonObject)");
        }
    }

    public static void b(Context context) {
        nx.a(hx.a()).a(context, a(context, "log_opt_record_able"), a(context, "log_opt_record_filter"));
    }

    public static boolean b() {
        return b;
    }

    public static boolean f() {
        return f;
    }
}
