package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.amap.api.col.p0003nsl.mg;
import com.amap.api.col.p0003nsl.v;
import com.amap.api.maps.AMapException;
import com.amap.api.maps.MapsInitializer;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.tools.GLFileUtil;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.tencent.mmkv.MMKV;
import com.umeng.analytics.pro.bm;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class u extends Thread {

    /* renamed from: a, reason: collision with root package name */
    WeakReference<IAMapDelegate> f3143a;
    private Context b;

    public u(Context context, IAMapDelegate iAMapDelegate) {
        this.f3143a = null;
        this.b = context;
        this.f3143a = new WeakReference<>(iAMapDelegate);
    }

    private void b(JSONObject jSONObject) {
        IAMapDelegate iAMapDelegate;
        if (jSONObject == null) {
            return;
        }
        try {
            y.a().a(jSONObject.optJSONObject("1A1"));
            if (y.a().a("feature_terrain") || (iAMapDelegate = this.f3143a.get()) == null) {
                return;
            }
            iAMapDelegate.setTerrainAuth(false);
            dy.a(new AMapException(AMapException.FEATURE_TERRAIN_NOT_SUPPORT));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("16G");
            boolean a2 = mg.a(optJSONObject.optString("able", ""), false);
            boolean a3 = mg.a(optJSONObject.optString("removeCache", ""), false);
            boolean a4 = mg.a(optJSONObject.optString("uploadInfo", ""), false);
            dp.a(a2);
            dp.b(a3);
            dp.c(a4);
        } catch (Throwable unused) {
        }
    }

    private void d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Cdo.a(this.b, "amap_param", "overlay_use_old_type", Boolean.valueOf(!mg.a(jSONObject.optJSONObject("17W").optString("able", ""), false)));
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Thread
    public final void interrupt() {
        super.interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        JSONObject optJSONObject;
        WeakReference<IAMapDelegate> weakReference;
        WeakReference<IAMapDelegate> weakReference2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        JSONObject optJSONObject2;
        Object obj6;
        JSONObject optJSONObject3;
        Object obj7;
        mr a2;
        Object obj8;
        JSONObject optJSONObject4;
        try {
            if (MapsInitializer.getNetWorkEnable()) {
                ml.a().a(this.b);
                StringBuilder sb = new StringBuilder();
                sb.append("14S");
                sb.append(";");
                sb.append("11K");
                sb.append(";");
                sb.append("001");
                sb.append(";");
                sb.append("14M");
                sb.append(";");
                sb.append("14L");
                sb.append(";");
                sb.append("16V");
                sb.append(";");
                sb.append("14Z");
                sb.append(";");
                sb.append("154");
                sb.append(";");
                sb.append("156");
                sb.append(";");
                sb.append("15C");
                sb.append(";");
                sb.append("16G");
                sb.append(";");
                sb.append("17W");
                sb.append(";");
                sb.append("17E");
                sb.append(";");
                sb.append("1A1");
                try {
                    WeakReference<IAMapDelegate> weakReference3 = this.f3143a;
                    if (weakReference3 != null && weakReference3.get() != null) {
                        IAMapDelegate iAMapDelegate = this.f3143a.get();
                        if (iAMapDelegate.getAMapExtraInterfaceManager() != null) {
                            String g = iAMapDelegate.getAMapExtraInterfaceManager().g();
                            if (!TextUtils.isEmpty(g)) {
                                if (g.indexOf(";") == 0) {
                                    sb.append(g);
                                } else {
                                    sb.append(";");
                                    sb.append(g);
                                }
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
                Pair<JSONObject, mg.b.a> a3 = a(sb);
                if (a3 != null && (obj8 = a3.first) != null && (optJSONObject4 = ((JSONObject) obj8).optJSONObject("154")) != null && mg.a(optJSONObject4.getString("able"), true)) {
                    String optString = optJSONObject4.optString(bm.A);
                    String optString2 = optJSONObject4.optString("si");
                    String optString3 = optJSONObject4.optString("te");
                    if (!TextUtils.isEmpty(optString)) {
                        Cdo.a(this.b, "approval_number", bm.A, (Object) optString);
                    }
                    if (!TextUtils.isEmpty(optString2)) {
                        Cdo.a(this.b, "approval_number", "si", (Object) optString2);
                    }
                    if (!TextUtils.isEmpty(optString3)) {
                        Cdo.a(this.b, "approval_number", "te", (Object) optString3);
                    }
                }
                if (a3 != null && a3.second != null && (a2 = dy.a()) != null) {
                    a2.a(((mg.b.a) a3.second).f2960a);
                }
                if (a3 != null) {
                    a((mg.b.a) a3.second);
                }
                if (a3 != null) {
                    try {
                        Object obj9 = a3.first;
                        if (obj9 != null && (optJSONObject = ((JSONObject) obj9).optJSONObject("14M")) != null && optJSONObject.has("able") && mg.a(optJSONObject.getString("able"), true)) {
                            if (System.currentTimeMillis() - Cdo.a(this.b, "Map3DCache", CrashHianalyticsData.TIME, (Long) 0L).longValue() > (optJSONObject.has(CrashHianalyticsData.TIME) ? Math.max(60, optJSONObject.getInt(CrashHianalyticsData.TIME)) : MMKV.ExpireInMonth) * 1000 && (weakReference = this.f3143a) != null && weakReference.get() != null) {
                                this.f3143a.get().clearTileCache();
                            }
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                if (a3 != null && (obj7 = a3.first) != null) {
                    try {
                        JSONObject optJSONObject5 = ((JSONObject) obj7).optJSONObject("14L");
                        if (optJSONObject5 != null && optJSONObject5.has("able")) {
                            boolean a4 = mg.a(optJSONObject5.getString("able"), false);
                            WeakReference<IAMapDelegate> weakReference4 = this.f3143a;
                            if (weakReference4 != null && weakReference4.get() != null) {
                                this.f3143a.get().setHideLogoEnble(!a4);
                            }
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                if (a3 != null && (obj6 = a3.first) != null && (optJSONObject3 = ((JSONObject) obj6).optJSONObject("156")) != null) {
                    dm.a(mg.a(optJSONObject3.optString("able"), false));
                }
                if (a3 != null && a3.first != null) {
                    a(this.b, dy.a(), (JSONObject) a3.first);
                }
                if (a3 != null && (obj5 = a3.first) != null && (optJSONObject2 = ((JSONObject) obj5).optJSONObject("15C")) != null) {
                    final boolean a5 = mg.a(optJSONObject2.optString("able"), false);
                    final String optString4 = optJSONObject2.optString("logo_day_url");
                    final String optString5 = optJSONObject2.optString("logo_day_md5");
                    final String optString6 = optJSONObject2.optString("logo_night_url");
                    final String optString7 = optJSONObject2.optString("logo_night_md5");
                    final String optString8 = optJSONObject2.optString("logo_day_ipv6_url");
                    final String optString9 = optJSONObject2.optString("logo_night_ipv6_url");
                    dw.a().a(new qd() { // from class: com.amap.api.col.3nsl.u.1
                        @Override // com.amap.api.col.p0003nsl.qd
                        public final void runTask() {
                            if (!TextUtils.isEmpty(optString5) && !TextUtils.isEmpty(optString4)) {
                                boolean z = a5;
                                String str = AMapEngineUtils.LOGO_CUSTOM_ICON_DAY_NAME;
                                String str2 = optString4;
                                String str3 = optString5;
                                String str4 = optString8;
                                if (z) {
                                    v.d dVar = new v.d(str2, str3, str4, str);
                                    dVar.a("amap_web_logo", "md5_day");
                                    Context context = u.this.b;
                                    dy.a();
                                    new v(context, dVar).a();
                                }
                                WeakReference<IAMapDelegate> weakReference5 = u.this.f3143a;
                                if (weakReference5 != null && weakReference5.get() != null) {
                                    u.this.f3143a.get().changeLogoIconStyle(str, z, 0);
                                }
                            }
                            if (TextUtils.isEmpty(optString7) || TextUtils.isEmpty(optString6)) {
                                return;
                            }
                            boolean z2 = a5;
                            String str5 = AMapEngineUtils.LOGO_CUSTOM_ICON_NIGHT_NAME;
                            String str6 = optString6;
                            String str7 = optString7;
                            String str8 = optString9;
                            if (z2) {
                                v.d dVar2 = new v.d(str6, str7, str8, str5);
                                dVar2.a("amap_web_logo", "md5_night");
                                Context context2 = u.this.b;
                                dy.a();
                                new v(context2, dVar2).a();
                            }
                            WeakReference<IAMapDelegate> weakReference6 = u.this.f3143a;
                            if (weakReference6 == null || weakReference6.get() == null) {
                                return;
                            }
                            u.this.f3143a.get().changeLogoIconStyle(str5, z2, 1);
                        }
                    });
                }
                if (a3 != null) {
                    try {
                        if (a3.first != null && (weakReference2 = this.f3143a) != null && weakReference2.get() != null) {
                            IAMapDelegate iAMapDelegate2 = this.f3143a.get();
                            if (iAMapDelegate2.getAMapExtraInterfaceManager() != null) {
                                iAMapDelegate2.getAMapExtraInterfaceManager().h();
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                }
                if (a3 != null && (obj4 = a3.first) != null) {
                    c((JSONObject) obj4);
                }
                if (a3 != null && (obj3 = a3.first) != null) {
                    d((JSONObject) obj3);
                }
                if (a3 != null && (obj2 = a3.first) != null) {
                    a((JSONObject) obj2);
                }
                if (a3 != null && (obj = a3.first) != null) {
                    b((JSONObject) obj);
                }
                nv.a(this.b, dy.a());
                interrupt();
                WeakReference<IAMapDelegate> weakReference5 = this.f3143a;
                if (weakReference5 == null || weakReference5.get() == null) {
                    return;
                }
                this.f3143a.get().setRunLowFrame(false);
            }
        } catch (Throwable th3) {
            interrupt();
            nv.c(th3, "AMapDelegateImpGLSurfaceView", "mVerfy");
            th3.printStackTrace();
            ea.b(dz.e, "auth exception " + th3.getMessage());
        }
    }

    private static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            ea.a(jSONObject.optJSONObject("17E"));
        } catch (Throwable unused) {
        }
    }

    private static void a(Context context, mr mrVar, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("16V");
            boolean a2 = mg.a(optJSONObject.optString("di", ""), false);
            String optString = optJSONObject.optString("dis", "");
            boolean a3 = mg.a(optJSONObject.optString("able", ""), false);
            boolean a4 = mg.a(optJSONObject.optString("isFilter", ""), true);
            if (!a2 || ms.e(optString)) {
                nx.a(mrVar).a(context, a3, a4);
            }
        } catch (Throwable unused) {
        }
    }

    private void a(mg.b.a aVar) {
        if (aVar != null) {
            try {
                du.a(this.b, "maploc", "ue", Boolean.valueOf(aVar.f2960a));
                JSONObject jSONObject = aVar.c;
                int optInt = jSONObject.optInt("fn", 1000);
                int optInt2 = jSONObject.optInt("mpn", 0);
                if (optInt2 > 500) {
                    optInt2 = 500;
                }
                if (optInt2 < 30) {
                    optInt2 = 30;
                }
                pi.a(optInt, mg.a(jSONObject.optString("igu"), false));
                du.a(this.b, "maploc", "opn", Integer.valueOf(optInt2));
            } catch (Throwable th) {
                nv.c(th, "AuthUtil", "loadConfigDataUploadException");
            }
        }
    }

    private Pair<JSONObject, mg.b.a> a(StringBuilder sb) {
        String str;
        JSONObject jSONObject;
        mg.b.a aVar;
        WeakReference<IAMapDelegate> weakReference;
        try {
            long longValue = Cdo.a(this.b, "cloud_config_pull", "cloud_config_pull_timestamp", (Long) 0L).longValue();
            long currentTimeMillis = System.currentTimeMillis();
            if (Math.abs(currentTimeMillis - longValue) >= 86400000) {
                str = sb.toString();
                str.replaceAll(";;", ";");
                Cdo.a(this.b, "cloud_config_pull", "cloud_config_pull_timestamp", (Object) new Long(currentTimeMillis));
            } else {
                str = "";
            }
            mg.b a2 = mg.a(this.b, dy.a(), str, (Map<String, String>) null);
            if (mg.f2957a != 1 && str != "" && a2 != null && (weakReference = this.f3143a) != null && weakReference.get() != null) {
                Message obtainMessage = this.f3143a.get().getMainHandler().obtainMessage();
                obtainMessage.what = 2;
                String str2 = a2.c;
                if (str2 != null) {
                    obtainMessage.obj = str2;
                }
                this.f3143a.get().getMainHandler().sendMessage(obtainMessage);
            }
            String str3 = GLFileUtil.getCacheDir(this.b).getAbsolutePath() + "/authCustomConfigName";
            if (!TextUtils.isEmpty(str) && a2 != null && (jSONObject = a2.f) != null) {
                GLFileUtil.writeDatasToFile(str3, jSONObject.toString().getBytes());
            } else {
                jSONObject = new JSONObject(new String(GLFileUtil.readFileContents(str3)));
            }
            String str4 = GLFileUtil.getCacheDir(this.b).getAbsolutePath() + "/authLogConfigName";
            if (!TextUtils.isEmpty(str) && a2 != null && a2.g != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("IsExceptionUpdate", a2.g.f2960a);
                jSONObject2.put("mOfflineLoc", a2.g.c);
                GLFileUtil.writeDatasToFile(str4, jSONObject2.toString().getBytes());
                aVar = a2.g;
            } else {
                byte[] readFileContents = GLFileUtil.readFileContents(str4);
                mg.b.a aVar2 = new mg.b.a();
                JSONObject jSONObject3 = new JSONObject(new String(readFileContents));
                aVar2.f2960a = jSONObject3.getBoolean("IsExceptionUpdate");
                if (jSONObject3.has("mOfflineLoc")) {
                    aVar2.c = jSONObject3.getJSONObject("mOfflineLoc");
                }
                aVar = aVar2;
            }
            return new Pair<>(jSONObject, aVar);
        } catch (Throwable unused) {
            return null;
        }
    }
}
