package com.byazt.ak;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hd.lg;
import com.byazt.hd.re;
import com.byazt.hv.jf;
import com.byazt.iv.uh;
import com.byazt.tmb.zw;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1136, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public eb dm;
    public String mi;
    public final int sl;
    public final AtomicBoolean eb = new AtomicBoolean(false);
    public final AtomicBoolean re = new AtomicBoolean(false);
    public List<zw> st = new ArrayList();
    public List<zw> ix = new ArrayList();
    public List<zw> l = new ArrayList();
    public List<String> k = new ArrayList();
    public long lg = -1;
    public long m = -1;
    public long v = -1;
    public final Runnable t = new Runnable() { // from class: com.byazt.ak.st.1
        @Override // java.lang.Runnable
        public void run() {
            if (st.this.re.get()) {
                return;
            }
            st.this.eb.set(true);
            Iterator<zw> it = st.this.l.iterator();
            while (it.hasNext()) {
                it.next().lg(100003L);
            }
            st stVar = st.this;
            stVar.ix(stVar.st);
        }
    };

    public st(int i) {
        this.sl = i;
    }

    private void k(List<zw> list) {
        list.size();
        Iterator<zw> it = list.iterator();
        while (it.hasNext()) {
            ix(it.next());
        }
        eb ebVar = this.dm;
        if (ebVar != null) {
            ebVar.ix(list);
        }
        st();
    }

    private void l(long j) {
        this.v = j;
    }

    private void l(List<zw> list) {
        list.size();
        Iterator<zw> it = list.iterator();
        while (it.hasNext()) {
            ix(it.next());
        }
        eb ebVar = this.dm;
        if (ebVar != null) {
            ebVar.st(list);
        }
        st();
    }

    public void ix(long j) {
        this.m = j;
    }

    private JSONObject ix(int i, List<zw> list) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<zw> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(st(it.next()));
            }
            jSONObject.put("ads", jSONArray);
            jSONObject.put("check_type", i);
        } catch (JSONException e) {
            e.getMessage();
        }
        return jSONObject;
    }

    public void st() {
        this.dm = null;
        lg.l().removeCallbacks(this.t);
    }

    public void st(long j) {
        this.lg = j;
    }

    public void st(List<zw> list, eb ebVar) {
        this.dm = ebVar;
        st(list);
    }

    private void st(List<zw> list) {
        boolean z;
        this.st = list;
        this.ix.clear();
        this.l.clear();
        int i = 0;
        boolean z2 = false;
        boolean z3 = false;
        for (zw zwVar : list) {
            this.k.add(zwVar.nr());
            JSONObject xr = zwVar.xr();
            if (xr == null) {
                zwVar.dm(-1L);
                this.ix.add(zwVar);
            } else {
                int optInt = xr.optInt("cache_correct_type", i);
                int optInt2 = xr.optInt("is_need_cache_correct", i);
                int optInt3 = xr.optInt("is_need_cache_check", i);
                int i2 = optInt == 1 ? 1 : i;
                int i3 = optInt2 == 1 ? 1 : i;
                int i4 = optInt3 == 1 ? 1 : i;
                if (i2 == 0) {
                    this.ix.add(zwVar);
                    zwVar.dm(0L);
                } else if (i3 == 0 && i4 == 0) {
                    this.ix.add(zwVar);
                    zwVar.dm(2L);
                    zwVar.lg(100002L);
                } else if (i3 == 0) {
                    this.l.add(zwVar);
                    zwVar.dm(3L);
                    z2 = true;
                } else {
                    long optLong = xr.optLong("creative_check_duration", 0L);
                    if (optLong > 0) {
                        z = z2;
                        if (Math.abs((System.currentTimeMillis() / 1000) - uh.ek(zwVar)) <= optLong) {
                            if (i4 == 0) {
                                this.ix.add(zwVar);
                                zwVar.dm(4L);
                                zwVar.lg(100002L);
                                z2 = z;
                                i = 0;
                            } else {
                                this.l.add(zwVar);
                                zwVar.dm(6L);
                                z2 = true;
                                i = 0;
                            }
                        }
                    } else {
                        z = z2;
                    }
                    if (i4 == 0) {
                        this.l.add(zwVar);
                        zwVar.dm(5L);
                        z3 = true;
                        z2 = z;
                        i = 0;
                    } else {
                        this.l.add(zwVar);
                        zwVar.dm(7L);
                        z2 = true;
                        z3 = true;
                        i = 0;
                    }
                }
            }
            z = z2;
            z2 = z;
            i = 0;
        }
        boolean z4 = z2;
        if (!this.l.isEmpty() && (z4 || z3)) {
            st((z4 && z3) ? 3 : z4 ? 1 : z3 ? 2 : 0, this.l);
        } else {
            l(this.ix);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(List<zw> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : this.k) {
            for (zw zwVar : list) {
                if (str.equals(zwVar.nr())) {
                    arrayList.add(zwVar);
                }
            }
        }
        k(arrayList);
    }

    private void ix(zw zwVar) {
        l(System.currentTimeMillis());
        if (zwVar.aq() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String ix = uh.ix(this.sl);
            long j = this.m;
            long j2 = this.lg;
            jSONObject.put("cache_get_duration", j - j2 < 0 ? -1L : j - j2);
            long j3 = this.v;
            long j4 = this.m;
            jSONObject.put("network_check_duration", j3 - j4 < 0 ? -1L : j3 - j4);
            long j5 = this.v;
            long j6 = this.lg;
            jSONObject.put("cache_total_duration", j5 - j6 < 0 ? -1L : j5 - j6);
            jSONObject.put("cache_loss_reason", this.mi);
            jSONObject.put("correct_action_code", zwVar.aq());
            jSONObject.put("correct_result_code", zwVar.mr());
            jSONObject.put("creative_check_duration", zwVar.xr() != null ? zwVar.xr().optLong("creative_check_duration", 0L) : -1L);
            com.byazt.zc.k.l(zwVar, ix, jSONObject);
        } catch (Exception unused) {
        }
    }

    private void st(final int i, final List<zw> list) {
        Iterator<zw> it = list.iterator();
        long j = 2147483647L;
        while (it.hasNext()) {
            JSONObject xr = it.next().xr();
            long optLong = xr == null ? 0L : xr.optLong("correct_interface_timeout", 0L);
            if (optLong > 0) {
                j = Math.min(j, optLong);
            }
        }
        if (j == 2147483647L) {
            j = 0;
        }
        if (j > 0) {
            lg.l().postDelayed(this.t, j);
        }
        jf.st().st(ix(i, list), new ix<k>() { // from class: com.byazt.ak.st.2
            @Override // com.byazt.ak.ix
            public void st(k kVar, long j2, long j3) {
                try {
                    st.this.st(i, list, kVar, j2);
                } catch (Exception e) {
                    ax.st(e);
                    e.getMessage();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, List<zw> list, k kVar, long j) throws JSONException {
        if (this.eb.get()) {
            return;
        }
        this.re.set(true);
        if (kVar == null || kVar.st()) {
            k(Collections.emptyList());
            return;
        }
        if (j != SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US) {
            Iterator<zw> it = list.iterator();
            while (it.hasNext()) {
                it.next().lg(100001L);
            }
            ix(this.st);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Map<String, JSONObject> map = kVar.ix;
        for (zw zwVar : list) {
            String st = k.st(zwVar.yj(), zwVar.kr());
            JSONObject jSONObject = TextUtils.isEmpty(st) ? null : map.get(st);
            if (jSONObject == null) {
                zwVar.lg(100004L);
                arrayList.add(zwVar);
            } else {
                if (jSONObject.has("is_valid")) {
                    if (jSONObject.optBoolean("is_valid")) {
                        if (i == 2 || i == 3) {
                            String optString = jSONObject.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
                            String optString2 = jSONObject.optString("media_ext");
                            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                                zwVar.p(optString);
                                zwVar.st(st(new JSONObject(optString2), zwVar.hn()));
                            } else {
                                zwVar.lg(100006L);
                                arrayList.add(zwVar);
                            }
                        }
                        zwVar.lg(100000L);
                        arrayList.add(zwVar);
                    } else {
                        arrayList2.add(zwVar);
                        this.mi = jSONObject.optString("reason");
                        zwVar.lg(100007L);
                    }
                } else {
                    zwVar.lg(100005L);
                    arrayList.add(zwVar);
                }
                arrayList.addAll(this.ix);
                ix(arrayList);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ix((zw) it2.next());
                }
                eb ebVar = this.dm;
                if (ebVar != null) {
                    ebVar.l(arrayList2);
                }
            }
        }
    }

    public static Map<String, Object> st(JSONObject jSONObject, Map<String, Object> map) {
        if (jSONObject == null) {
            return map;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    private JSONObject st(zw zwVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            String yj = zwVar.yj();
            String oe = zwVar.oe();
            Map<String, Object> hn = zwVar.hn();
            String str = "";
            if (hn != null) {
                JSONObject jSONObject2 = new JSONObject();
                Set<Map.Entry<String, Object>> entrySet = hn.entrySet();
                if (!entrySet.isEmpty()) {
                    for (Map.Entry<String, Object> entry : entrySet) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                }
                if (jSONObject2.length() > 0) {
                    str = jSONObject2.toString();
                }
            }
            st(yj, oe, str, zwVar.kr(), jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void st(String str, String str2, String str3, String str4, JSONObject jSONObject) throws JSONException {
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        String upperCase = re.ix("id=" + str + "&timestamp=" + currentTimeMillis + "&ext=" + str2 + "&media_ext=" + str3 + "&req_id=" + str4).toUpperCase();
        jSONObject.put("id", str);
        jSONObject.put("timestamp", currentTimeMillis);
        jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, str2);
        jSONObject.put("media_ext", str3);
        jSONObject.put("req_id", str4);
        jSONObject.put("sign", upperCase);
    }
}
