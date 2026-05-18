package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import com.efs.sdk.base.core.util.NetworkUtil;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public final class n1 {

    public static class pgla implements Comparator<Object> {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int abs = Math.abs(((ScanResult) obj).level);
            int abs2 = Math.abs(((ScanResult) obj2).level);
            if (abs > abs2) {
                return 1;
            }
            return abs == abs2 ? 0 : -1;
        }
    }

    public static String st(Context context) {
        List list;
        JSONArray jSONArray = new JSONArray();
        if (context == null) {
            return jSONArray.toString();
        }
        String str = null;
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService(NetworkUtil.NETWORK_TYPE_WIFI);
            Method declaredMethod = wifiManager.getClass().getDeclaredMethod(new String(pblr.st("6765745363616e526573756c7473")), null);
            list = declaredMethod != null ? (List) declaredMethod.invoke(wifiManager, null) : null;
        } catch (Throwable unused) {
        }
        if (list == null || list.size() <= 0) {
            return jSONArray.toString();
        }
        Collections.sort(list, new pgla());
        for (int i = 0; i < list.size() && i < 10; i++) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ss", v1.st(((ScanResult) list.get(i)).SSID));
                jSONObject.put("bs", v1.st(((ScanResult) list.get(i)).BSSID));
                jSONArray.put(jSONObject);
            } catch (JSONException unused2) {
            }
        }
        str = jSONArray.toString();
        return str == null ? HttpUrl.PATH_SEGMENT_ENCODE_SET_URI : str.trim();
    }
}
