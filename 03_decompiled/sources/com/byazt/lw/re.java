package com.byazt.lw;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.iv.vr;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {
    public static volatile re st;
    public int eb;
    public final com.byazt.yk.l ix;
    public boolean l;
    public boolean mi;
    public final Set<String> k = new CopyOnWriteArraySet();
    public final Map<String, Long> re = new ConcurrentHashMap();

    private re() {
        com.byazt.yk.l st2 = vr.st("req_exemption_error_code");
        this.ix = st2;
        Map all = st2.getAll();
        if (all != null) {
            for (Map.Entry entry : all.entrySet()) {
                if (entry != null) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if ((key instanceof String) && (value instanceof Long)) {
                        this.re.put((String) key, (Long) value);
                    }
                }
            }
        }
    }

    private void l() {
        if (this.mi) {
            return;
        }
        this.mi = true;
        jf.ix().t();
    }

    public static re st() {
        if (st == null) {
            synchronized (re.class) {
                try {
                    if (st == null) {
                        st = new re();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public boolean ix(String str) {
        if (!ix() || TextUtils.isEmpty(str)) {
            return false;
        }
        Long l = this.re.get(str);
        if (l == null) {
            return true;
        }
        if (System.currentTimeMillis() - l.longValue() <= this.eb) {
            return false;
        }
        this.re.remove(str);
        this.ix.remove(str);
        return true;
    }

    public void st(String str, int i, int i2) {
        String str2;
        if (!ix() || TextUtils.isEmpty(str) || i == 0) {
            return;
        }
        String valueOf = String.valueOf(i);
        if (i2 != 0) {
            str2 = (valueOf + BundleUtil.UNDERLINE_TAG) + String.valueOf(i2);
        } else {
            str2 = valueOf;
        }
        if (this.k.contains(valueOf) || this.k.contains(str2)) {
            long currentTimeMillis = System.currentTimeMillis();
            this.ix.put(str, currentTimeMillis);
            this.re.put(str, Long.valueOf(currentTimeMillis));
        }
    }

    public boolean ix() {
        l();
        return this.l;
    }

    public void st(String str) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException e) {
                ax.st(e);
            }
            st(jSONObject);
        }
        jSONObject = null;
        st(jSONObject);
    }

    public void st(JSONObject jSONObject) {
        this.k.clear();
        if (jSONObject != null) {
            this.l = jSONObject.optBoolean("enable", false);
            int optInt = jSONObject.optInt("duration", 0) * 1000;
            this.eb = optInt;
            if (optInt <= 0) {
                this.l = false;
                return;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("error_codes");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String optString = optJSONArray.optString(i);
                    if (!TextUtils.isEmpty(optString)) {
                        this.k.add(optString);
                    }
                }
            }
            if (this.k.isEmpty()) {
                this.l = false;
                return;
            }
            return;
        }
        this.l = false;
    }
}
