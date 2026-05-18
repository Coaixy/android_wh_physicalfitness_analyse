package com.byazt.lv;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byakv.z.SoftDecTool;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 982, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static volatile ix st;
    public LinkedList<JSONObject> eb;
    public SharedPreferences ix;
    public LinkedList<JSONObject> k;
    public LinkedList<JSONObject> l;
    public long re;

    public ix() {
        this.ix = null;
        this.l = null;
        this.k = null;
        this.eb = null;
        this.re = 0L;
        this.ix = SoftDecTool.getSharedPreferences("pithar");
        this.l = l("sp_angle");
        this.k = l("sp_screen");
        this.eb = l("sp_net");
        this.re = eb.st().l() / eb.st().k();
    }

    private LinkedList<JSONObject> l(String str) {
        LinkedList<JSONObject> linkedList = new LinkedList<>();
        SharedPreferences sharedPreferences = this.ix;
        if (sharedPreferences == null) {
            return linkedList;
        }
        String string = sharedPreferences.getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            for (String str2 : string.split("\\|")) {
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        linkedList.add(new JSONObject(str2));
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return linkedList;
    }

    public static ix st() {
        if (st == null) {
            synchronized (ix.class) {
                try {
                    if (st == null) {
                        st = new ix();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public synchronized void ix(String str) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            if ("android.intent.action.SCREEN_OFF".equals(str)) {
                LinkedList<JSONObject> st2 = st("sp_screen");
                int i = 1;
                if (st2 != null && !st2.isEmpty()) {
                    JSONObject jSONObject = st2.get(st2.size() - 1);
                    if (jSONObject.optLong("t", 0L) / 3600000 == currentTimeMillis / 3600000) {
                        int optInt = jSONObject.optInt("val", 0) + 1;
                        st2.remove(st2.size() - 1);
                        i = optInt;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("t", currentTimeMillis);
                    jSONObject2.put("val", i);
                    st(jSONObject2, "sp_screen");
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public LinkedList<JSONObject> st(String str) {
        if ("sp_angle".equals(str)) {
            return this.l;
        }
        if ("sp_screen".equals(str)) {
            return this.k;
        }
        if ("sp_net".equals(str)) {
            return this.eb;
        }
        return null;
    }

    public void st(JSONObject jSONObject, String str) {
        LinkedList<JSONObject> st2 = st(str);
        if (st2 == null) {
            return;
        }
        st2.add(jSONObject);
        if (st2.size() > this.re) {
            st2.remove(0);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long l = currentTimeMillis - eb.st().l();
        Iterator<JSONObject> it = st2.iterator();
        JSONObject jSONObject2 = null;
        while (it.hasNext()) {
            JSONObject next = it.next();
            long optLong = next.optLong("t", 0L);
            if (optLong < l) {
                it.remove();
                jSONObject2 = next;
            } else if (optLong > currentTimeMillis) {
                it.remove();
            }
        }
        if (jSONObject2 != null && st2.size() < 2) {
            st2.add(0, jSONObject2);
        }
        st(str, st2);
    }

    public synchronized void st(int i) {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            int i2 = i == 4 ? 1 : i > 0 ? 2 : 0;
            LinkedList<JSONObject> st2 = st("sp_net");
            if (st2 != null && !st2.isEmpty()) {
                JSONObject jSONObject = st2.get(st2.size() - 1);
                if (jSONObject.optLong("t", 0L) / 3600000 == currentTimeMillis / 3600000) {
                    i2 |= jSONObject.optInt("val", 0);
                    st2.remove(st2.size() - 1);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("t", currentTimeMillis);
                jSONObject2.put("val", i2);
                st(jSONObject2, "sp_net");
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void st(String str, LinkedList<JSONObject> linkedList) {
        if (linkedList == null || this.ix == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<JSONObject> it = linkedList.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append("\\|");
        }
        SharedPreferences.Editor edit = this.ix.edit();
        edit.putString(str, sb.toString());
        edit.apply();
    }

    public LinkedList<JSONObject> st(long j) {
        if (j == 0) {
            return this.l;
        }
        LinkedList<JSONObject> linkedList = new LinkedList<>();
        long currentTimeMillis = System.currentTimeMillis();
        Iterator<JSONObject> it = this.l.iterator();
        JSONObject jSONObject = null;
        while (it.hasNext()) {
            JSONObject next = it.next();
            if (currentTimeMillis - next.optLong("t", 0L) < j) {
                linkedList.add(next);
            } else {
                jSONObject = next;
            }
        }
        if (jSONObject != null && linkedList.size() < 2) {
            linkedList.add(0, jSONObject);
        }
        return linkedList;
    }
}
