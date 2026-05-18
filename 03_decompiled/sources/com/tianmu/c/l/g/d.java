package com.tianmu.c.l.g;

import android.text.TextUtils;
import com.tianmu.c.p.o;
import com.tianmu.config.ErrorConfig;
import com.tianmu.http.listener.SimpleHttpListener;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class d extends SimpleHttpListener {

    /* renamed from: a, reason: collision with root package name */
    private String f10700a;

    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final String f10701a;
        final Map b;
        final d c;

        public a(d dVar, String str, Map map) {
            this.c = dVar;
            this.f10701a = str;
            this.b = map;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(this.f10701a)) {
                this.c.onRequestFailed(ErrorConfig.RESULT_IS_NULL, ErrorConfig.MSG_RESULT_IS_NULL);
                return;
            }
            if (this.f10701a.contains("code")) {
                try {
                    if (new JSONObject(this.f10701a).optInt("code") == -1003) {
                        o.h().a(this.c.a(this.b));
                        this.c.onRequestFailed(-1003, ErrorConfig.MSG_AD_REQUEST_EXPIRED);
                        return;
                    }
                } catch (Exception unused) {
                }
            }
            List list = (List) this.b.get("x-tm-content-encrypt");
            if (list == null || list.isEmpty() || list.get(0) == null || !"true".equals((String) list.get(0))) {
                this.c.a(this.f10701a, null, this.b);
                return;
            }
            String b = d.b(this.c.f10700a, this.f10701a);
            d dVar = this.c;
            dVar.a(b, dVar.f10700a, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                return com.tianmu.c.e.a.a(str2, str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public long a(Map<String, List<String>> map) {
        List<String> list = map.get("Date");
        if (list == null || list.isEmpty() || list.get(0) == null) {
            return 0L;
        }
        String str = list.get(0);
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss z", Locale.ENGLISH);
        TimeZone.setDefault(TimeZone.getTimeZone("GMT+8"));
        try {
            return simpleDateFormat.parse(str).getTime();
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    public abstract void a(String str, String str2, Map<String, List<String>> map);

    @Override // com.tianmu.http.listener.SimpleHttpListener, com.tianmu.http.listener.HttpListener
    public void onRequestSuccess(String str, Map<String, List<String>> map, String str2) {
        if (str == null || map == null) {
            onRequestFailed(ErrorConfig.INIT_RESULT_EMPTY, ErrorConfig.MSG_INIT_RESULT_EMPTY);
        } else {
            this.f10700a = str2;
            a(str, map);
        }
    }

    public void a(String str, Map<String, List<String>> map) {
        com.tianmu.c.l.f.e().b().execute(new a(this, str, map));
    }
}
