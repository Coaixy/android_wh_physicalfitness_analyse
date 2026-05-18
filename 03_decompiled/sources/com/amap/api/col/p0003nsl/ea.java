package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.util.Log;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.PolygonOptions;
import com.amap.api.maps.model.PolylineOptions;
import com.baidu.mobads.sdk.api.PrerollVideoResponse;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ea {

    /* renamed from: a, reason: collision with root package name */
    private static Map<String, eb> f2553a = new ConcurrentHashMap();
    private static String b = "";

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        try {
            b();
            nc.a(dy.a()).a(context.getApplicationContext());
        } catch (Throwable unused) {
        }
    }

    private static void b() {
        try {
            f2553a.put("overlay", new ed());
            f2553a.put(PrerollVideoResponse.NORMAL, new ec());
        } catch (Throwable unused) {
        }
    }

    public static void c(String str, String str2) {
        a(0, "overlay", b, str, str2);
    }

    private static void d(String str, String str2) {
        a(1, "overlay", b, str, str2);
    }

    public static void a(String str, String str2) {
        a(0, PrerollVideoResponse.NORMAL, b, str, str2);
    }

    public static void b(String str, String str2) {
        a(1, PrerollVideoResponse.NORMAL, b, str, str2);
    }

    private static void a(int i, String str, String str2, String str3, String str4) {
        Map<String, eb> map;
        eb ebVar;
        try {
            String str5 = str3 + str4;
            if (dz.b) {
                a(i, str2, str5);
            }
            if (!dz.f2549a || (map = f2553a) == null || (ebVar = map.get(str)) == null) {
                return;
            }
            ebVar.a(i, str2, str5);
        } catch (Throwable unused) {
        }
    }

    public static void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean a2 = mg.a(jSONObject.optString("able", ""), false);
            boolean a3 = mg.a(jSONObject.optString("mobile", ""), false);
            boolean a4 = mg.a(jSONObject.optString("debugupload", ""), false);
            boolean a5 = mg.a(jSONObject.optString("debugwrite", ""), false);
            boolean a6 = mg.a(jSONObject.optString("forcedUpload", ""), false);
            dz.f2549a = a2;
            boolean a7 = mg.a(jSONObject.optString("di", ""), false);
            String optString = jSONObject.optString("dis", "");
            if (!a7 || ms.e(optString)) {
                nc.a(dy.a()).a(a2, a3, a5, a4, Arrays.asList(jSONObject.optString("filter", "").split("&")));
                if (a6) {
                    nc.a(dy.a()).a(a6);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void a() {
        try {
            if (dz.f2549a) {
                Iterator<Map.Entry<String, eb>> it = f2553a.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().a();
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static void a(int i, String str, String str2) {
        if (i == 0) {
            return;
        }
        Log.e("linklog", str + PPSLabelView.Code + str2);
    }

    public static void a(String str, String str2, MarkerOptions markerOptions) {
        if (markerOptions != null) {
            d(str, str2 + PPSLabelView.Code + markerOptions.getPosition() + PPSLabelView.Code + markerOptions.getIcons());
            return;
        }
        d(str, str2);
    }

    public static void a(String str, String str2, List<MarkerOptions> list) {
        if (list != null) {
            Iterator<MarkerOptions> it = list.iterator();
            while (it.hasNext()) {
                a(str, str2, it.next());
            }
        }
    }

    public static void a(String str, String str2, PolylineOptions polylineOptions) {
        if (polylineOptions != null) {
            StringBuilder sb = new StringBuilder();
            List<LatLng> points = polylineOptions.getPoints();
            if (points != null) {
                sb.append("points size =");
                sb.append(points.size());
            }
            sb.append(";width=");
            sb.append(polylineOptions.getWidth());
            sb.append(";color=");
            sb.append(polylineOptions.getColor());
            sb.append(";visible=");
            sb.append(polylineOptions.isVisible());
            d(str, str2 + PPSLabelView.Code + sb.toString());
            return;
        }
        d(str, str2);
    }

    public static void a(String str, String str2, PolygonOptions polygonOptions) {
        if (polygonOptions != null) {
            StringBuilder sb = new StringBuilder();
            List<LatLng> points = polygonOptions.getPoints();
            if (points != null) {
                sb.append("points size =");
                sb.append(points.size());
            }
            sb.append(";width=");
            sb.append(polygonOptions.getStrokeWidth());
            sb.append(";fillColor=");
            sb.append(polygonOptions.getFillColor());
            sb.append(";strokeColor=");
            sb.append(polygonOptions.getStrokeColor());
            sb.append(";visible=");
            sb.append(polygonOptions.isVisible());
            d(str, str2 + PPSLabelView.Code + sb.toString());
            return;
        }
        d(str, str2);
    }
}
