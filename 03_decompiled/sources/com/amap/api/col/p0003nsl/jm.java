package com.amap.api.col.p0003nsl;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.hihonor.adsdk.base.c;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class jm extends jk<CloudSearch.Query, CloudResult> {
    private int g;

    public jm(Context context, CloudSearch.Query query) {
        super(context, query);
        this.g = 0;
    }

    private static String b(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(entry.getKey());
            sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            sb.append(entry.getValue());
        }
        return sb.toString();
    }

    private ArrayList<CloudItem> d(JSONObject jSONObject) throws JSONException {
        ArrayList<CloudItem> arrayList = new ArrayList<>();
        JSONArray a2 = jk.a(jSONObject);
        if (a2 == null) {
            return arrayList;
        }
        this.g = jk.b(jSONObject);
        for (int i = 0; i < a2.length(); i++) {
            JSONObject optJSONObject = a2.optJSONObject(i);
            CloudItemDetail c = jk.c(optJSONObject);
            jk.a(c, optJSONObject);
            arrayList.add(c);
        }
        return arrayList;
    }

    private static String e(String str) {
        return str != null ? str.replace("%26%26", "&&") : str;
    }

    private static String f(String str) {
        try {
        } catch (Throwable th) {
            ns.a(th, "ut", "sPa");
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        str = d(str);
        String[] split = str.split("&");
        Arrays.sort(split);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : split) {
            stringBuffer.append(str2);
            stringBuffer.append("&");
        }
        String e = e(stringBuffer.toString());
        if (e.length() > 1) {
            return (String) e.subSequence(0, e.length() - 1);
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String g() {
        StringBuffer stringBuffer = new StringBuffer();
        String filterString = ((CloudSearch.Query) ((jf) this).b).getFilterString();
        String filterNumString = ((CloudSearch.Query) ((jf) this).b).getFilterNumString();
        stringBuffer.append(filterString);
        if (!jo.a(filterString) && !jo.a(filterNumString)) {
            stringBuffer.append("&&");
        }
        stringBuffer.append(filterNumString);
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    public final String c() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf, com.amap.api.col.p0003nsl.pa
    public final Map<String, String> getParams() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", mf.f(((jf) this).e));
        hashtable.put("output", "json");
        if (((CloudSearch.Query) ((jf) this).b).getBound() != null) {
            if (((CloudSearch.Query) ((jf) this).b).getBound().getShape().equals("Bound")) {
                hashtable.put("center", jo.a(((CloudSearch.Query) ((jf) this).b).getBound().getCenter().getLongitude()) + "," + jo.a(((CloudSearch.Query) ((jf) this).b).getBound().getCenter().getLatitude()));
                StringBuilder sb = new StringBuilder();
                sb.append(((CloudSearch.Query) ((jf) this).b).getBound().getRange());
                hashtable.put("radius", sb.toString());
            } else if (((CloudSearch.Query) ((jf) this).b).getBound().getShape().equals("Rectangle")) {
                LatLonPoint lowerLeft = ((CloudSearch.Query) ((jf) this).b).getBound().getLowerLeft();
                LatLonPoint upperRight = ((CloudSearch.Query) ((jf) this).b).getBound().getUpperRight();
                double a2 = jo.a(lowerLeft.getLatitude());
                double a3 = jo.a(lowerLeft.getLongitude());
                double a4 = jo.a(upperRight.getLatitude());
                hashtable.put("polygon", a3 + "," + a2 + ";" + jo.a(upperRight.getLongitude()) + "," + a4);
            } else if (((CloudSearch.Query) ((jf) this).b).getBound().getShape().equals("Polygon")) {
                List<LatLonPoint> polyGonList = ((CloudSearch.Query) ((jf) this).b).getBound().getPolyGonList();
                if (polyGonList != null && polyGonList.size() > 0) {
                    hashtable.put("polygon", jo.a(polyGonList, ";"));
                }
            } else if (((CloudSearch.Query) ((jf) this).b).getBound().getShape().equals(CloudSearch.SearchBound.LOCAL_SHAPE)) {
                hashtable.put("city", ((CloudSearch.Query) ((jf) this).b).getBound().getCity());
            }
        }
        hashtable.put("layerId", ((CloudSearch.Query) ((jf) this).b).getTableID());
        if (!jo.a(f())) {
            hashtable.put("sortrule", f());
        }
        String g = g();
        if (!jo.a(g)) {
            hashtable.put("filter", g);
        }
        String queryString = ((CloudSearch.Query) ((jf) this).b).getQueryString();
        if (queryString == null || "".equals(queryString)) {
            hashtable.put(c.y.hnadsa, "");
        } else {
            hashtable.put(c.y.hnadsa, queryString);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((CloudSearch.Query) ((jf) this).b).getPageSize());
        hashtable.put("pageSize", sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((CloudSearch.Query) ((jf) this).b).getPageNum());
        hashtable.put("pageNum", sb3.toString());
        String a5 = mi.a();
        String a6 = mi.a(((jf) this).e, a5, a(hashtable));
        hashtable.put("ts", a5);
        hashtable.put("scode", a6);
        return hashtable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        String str = jn.e() + "/datasearch";
        String shape = ((CloudSearch.Query) ((jf) this).b).getBound().getShape();
        if (shape.equals("Bound")) {
            return str + "/around";
        }
        if (shape.equals("Polygon") || shape.equals("Rectangle")) {
            return str + "/polygon";
        }
        if (!shape.equals(CloudSearch.SearchBound.LOCAL_SHAPE)) {
            return str;
        }
        return str + "/local";
    }

    private static String a(Map<String, String> map) {
        return f(b(map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.jg, com.amap.api.col.p0003nsl.jf
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public CloudResult a(String str) throws AMapException {
        ArrayList<CloudItem> arrayList = null;
        if (str == null || str.equals("")) {
            T t = ((jf) this).b;
            return CloudResult.createPagedResult((CloudSearch.Query) t, this.g, ((CloudSearch.Query) t).getBound(), ((CloudSearch.Query) ((jf) this).b).getPageSize(), null);
        }
        try {
            arrayList = d(new JSONObject(str));
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        T t2 = ((jf) this).b;
        return CloudResult.createPagedResult((CloudSearch.Query) t2, this.g, ((CloudSearch.Query) t2).getBound(), ((CloudSearch.Query) ((jf) this).b).getPageSize(), arrayList);
    }

    private static String d(String str) {
        return str != null ? str.replace("&&", "%26%26") : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String f() {
        if (((CloudSearch.Query) ((jf) this).b).getSortingrules() != null) {
            return ((CloudSearch.Query) ((jf) this).b).getSortingrules().toString();
        }
        return "";
    }
}
