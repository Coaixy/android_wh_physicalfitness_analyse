package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.navi.model.search.PoiItem;
import com.igexin.push.g.s;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class fv extends fr<fn, Map<String, PoiItem>> {
    public fv(Context context, fn fnVar) {
        super(context, fnVar);
    }

    private static Map<String, PoiItem> c(String str) {
        try {
            return fx.a(new JSONArray(str));
        } catch (JSONException e) {
            fw.a(e, "PoiBatchSearchIdHandler", "paseJSONJSONException");
            return null;
        } catch (Throwable th) {
            fw.a(th, "PoiBatchSearchIdHandler", "paseJSONException");
            return null;
        }
    }

    private String d(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(str);
        sb.append("&output=json");
        sb.append("&extensions=all");
        sb.append("&children=1");
        sb.append("&language=zh-CN");
        sb.append("&key=");
        sb.append(mf.f(((fr) this).c));
        String b = fr.b(sb.toString());
        String a2 = mi.a();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("/v3/place/detail?");
        sb2.append((CharSequence) sb);
        sb2.append("&ts=".concat(String.valueOf(a2)));
        sb2.append("&scode=" + mi.a(((fr) this).c, a2, b));
        return sb2.toString();
    }

    @Override // com.amap.api.col.p0003nsl.fr
    public final /* synthetic */ Map<String, PoiItem> a(String str) throws fi {
        return c(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.p0003nsl.pa
    public final byte[] getEntityBytes() {
        try {
            return a(((fn) ((fr) this).f2627a).a()).getBytes(s.b);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public final String getURL() {
        return "http://restsdk.amap.com/v3/batch?key=" + mf.f(((fr) this).c);
    }

    private String a(List<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"ops\":");
        sb.append("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append("{");
            sb.append("\"url\":\"");
            sb.append(d(list.get(i)));
            sb.append("\"}");
            if (i < list.size() - 1) {
                sb.append(",");
            }
        }
        sb.append("]}");
        return sb.toString();
    }
}
