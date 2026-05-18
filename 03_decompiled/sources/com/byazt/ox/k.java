package com.byazt.ox;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 768, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k implements Comparable<k> {
    public long ax;
    public int eb;
    public final String ix;
    public int l;
    public int mi;
    public final ArrayList<Long> st = new ArrayList<>();
    public final ArrayList<Long> k = new ArrayList<>();
    public final ArrayList<Long> re = new ArrayList<>();
    public final ArrayList<Long> dm = new ArrayList<>();
    public final HashMap<String, eb> lg = new HashMap<>();
    public int m = 0;
    public int v = 0;
    public final HashMap<String, eb> sl = new HashMap<>();
    public int t = 0;

    public k(String str) {
        this.ix = str;
    }

    private void ix(@NonNull JSONArray jSONArray) throws JSONException {
        Iterator<String> it;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        List<Integer> ik = jf.ix().ik();
        long j = 60000;
        if (ik != null) {
            int i = 0;
            while (i < ik.size()) {
                int intValue = ik.get(i).intValue();
                long j2 = elapsedRealtime - (intValue * j);
                Iterator<String> it2 = this.sl.keySet().iterator();
                long j3 = 0;
                while (it2.hasNext()) {
                    Iterator<String> it3 = it2;
                    HashSet hashSet3 = hashSet2;
                    eb ebVar = this.sl.get(it2.next());
                    if (ebVar != null) {
                        j3 += ebVar.st(j2, elapsedRealtime);
                    }
                    hashSet2 = hashSet3;
                    it2 = it3;
                }
                HashSet hashSet4 = hashSet2;
                if (j3 != 0) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("t", "lpstay_".concat(String.valueOf(intValue)));
                    jSONObject.put("v", j3);
                    jSONArray.put(jSONObject);
                }
                i++;
                hashSet2 = hashSet4;
                j = 60000;
            }
        }
        HashSet hashSet5 = hashSet2;
        if (ik != null) {
            int i2 = 0;
            while (i2 < ik.size()) {
                int intValue2 = ik.get(i2).intValue();
                long j4 = elapsedRealtime - (intValue2 * 60000);
                Iterator<String> it4 = this.lg.keySet().iterator();
                long j5 = 0;
                while (it4.hasNext()) {
                    List<Integer> list = ik;
                    eb ebVar2 = this.lg.get(it4.next());
                    if (ebVar2 != null) {
                        it = it4;
                        ax.st("FeatureCalc", "startTime is " + j4 + " currentTime is " + elapsedRealtime);
                        long st = ebVar2.st(j4, elapsedRealtime);
                        ax.st("FeatureCalc", "duration is ".concat(String.valueOf(st)));
                        j5 += st;
                    } else {
                        it = it4;
                    }
                    ik = list;
                    it4 = it;
                }
                List<Integer> list2 = ik;
                if (j5 != 0) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("t", "vstay_".concat(String.valueOf(intValue2)));
                    jSONObject2.put("v", j5);
                    jSONArray.put(jSONObject2);
                }
                Iterator it5 = hashSet.iterator();
                while (it5.hasNext()) {
                    this.sl.remove((String) it5.next());
                }
                Iterator it6 = hashSet5.iterator();
                while (it6.hasNext()) {
                    this.lg.remove((String) it6.next());
                }
                i2++;
                ik = list2;
            }
        }
        if (jf.ix().oe() && this.m != 0) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("t", "vstay_0");
            jSONObject3.put("v", this.m);
            jSONArray.put(jSONObject3);
        }
        if (jf.ix().oe() && this.t != 0) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("t", "lpstay_0");
            jSONObject4.put("v", this.t);
            jSONArray.put(jSONObject4);
        }
        if (this.v != 0) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("t", "v30p");
            jSONObject5.put("v", this.v);
            jSONArray.put(jSONObject5);
        }
    }

    public void st(@NonNull String str, @Nullable String str2) {
        eb ebVar;
        eb ebVar2;
        eb ebVar3;
        eb ebVar4;
        eb ebVar5;
        eb ebVar6;
        str.hashCode();
        switch (str) {
            case "landingContinue":
                if (!TextUtils.isEmpty(str2) && (ebVar = this.sl.get(str2)) != null) {
                    ebVar.k(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingPause":
                if (!TextUtils.isEmpty(str2) && (ebVar2 = this.sl.get(str2)) != null) {
                    ebVar2.l(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingStart":
                if (!TextUtils.isEmpty(str2)) {
                    eb ebVar7 = this.sl.get(str2);
                    if (ebVar7 == null) {
                        ebVar7 = new eb();
                        this.sl.put(str2, ebVar7);
                    }
                    ebVar7.st(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_over":
            case "feed_break":
                if (!TextUtils.isEmpty(str2) && (ebVar3 = this.lg.get(str2)) != null && ebVar3.st() != eb.eb) {
                    ebVar3.ix(SystemClock.elapsedRealtime());
                    if (jf.ix().oe()) {
                        this.m = (int) (this.m + ebVar3.st(this.ax, SystemClock.elapsedRealtime()));
                        break;
                    }
                }
                break;
            case "show":
                this.st.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (jf.ix().oe()) {
                    this.l++;
                    break;
                }
                break;
            case "click":
                this.k.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (jf.ix().oe()) {
                    this.eb++;
                    break;
                }
                break;
            case "feed_continue":
                if (!TextUtils.isEmpty(str2) && (ebVar4 = this.lg.get(str2)) != null) {
                    ebVar4.k(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "feed_pause":
                if (!TextUtils.isEmpty(str2) && (ebVar5 = this.lg.get(str2)) != null) {
                    ebVar5.l(SystemClock.elapsedRealtime());
                    break;
                }
                break;
            case "landingFinish":
                if (!TextUtils.isEmpty(str2) && (ebVar6 = this.sl.get(str2)) != null && ebVar6.st() != eb.eb) {
                    ebVar6.ix(SystemClock.elapsedRealtime());
                    if (jf.ix().oe()) {
                        this.t = (int) (this.t + ebVar6.st(this.ax, SystemClock.elapsedRealtime()));
                        break;
                    }
                }
                break;
            case "videoPercent30":
                if (jf.ix().oe()) {
                    this.v++;
                    break;
                }
                break;
            case "dislike":
                this.dm.add(Long.valueOf(SystemClock.elapsedRealtime()));
                break;
            case "play_start":
                this.re.add(Long.valueOf(SystemClock.elapsedRealtime()));
                if (jf.ix().oe()) {
                    this.mi++;
                }
                if (!TextUtils.isEmpty(str2)) {
                    eb ebVar8 = this.lg.get(str2);
                    if (ebVar8 == null) {
                        ebVar8 = new eb();
                        this.lg.put(str2, ebVar8);
                    }
                    ebVar8.st(SystemClock.elapsedRealtime());
                    break;
                }
                break;
        }
    }

    public JSONArray st() {
        JSONArray jSONArray = new JSONArray();
        try {
            st(jSONArray);
            ix(jSONArray);
        } catch (Throwable th) {
            ax.l(th.getMessage());
        }
        return jSONArray;
    }

    public void ix() {
        this.ax = SystemClock.elapsedRealtime();
        this.v = 0;
        this.eb = 0;
        this.l = 0;
        this.t = 0;
        this.m = 0;
        this.mi = 0;
    }

    private void st(String str, JSONArray jSONArray, ArrayList<Long> arrayList, List<Integer> list, long j) throws JSONException {
        int size = arrayList.size() - 1;
        Iterator<Integer> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int intValue = it.next().intValue();
            long j2 = j - (intValue * 60000);
            while (size >= 0 && arrayList.get(size).longValue() >= j2) {
                i++;
                size--;
            }
            if (i != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("t", str + intValue);
                jSONObject.put("v", i);
                jSONArray.put(jSONObject);
            }
        }
        while (size >= 0) {
            arrayList.remove(0);
            size--;
        }
    }

    private void st(@NonNull JSONArray jSONArray) throws JSONException {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        st("show_", jSONArray, this.st, jf.ix().ik(), elapsedRealtime);
        st("click_", jSONArray, this.k, jf.ix().ik(), elapsedRealtime);
        st("play_", jSONArray, this.re, jf.ix().ik(), elapsedRealtime);
        st("dis_", jSONArray, this.dm, jf.ix().ik(), elapsedRealtime);
        if (jf.ix().oe() && this.l != 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("t", "show_0");
            jSONObject.put("v", this.l);
            jSONArray.put(jSONObject);
        }
        if (jf.ix().oe() && this.eb != 0) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("t", "click_0");
            jSONObject2.put("v", this.eb);
            jSONArray.put(jSONObject2);
        }
        if (!jf.ix().oe() || this.mi == 0) {
            return;
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("t", "play_0");
        jSONObject3.put("v", this.mi);
        jSONArray.put(jSONObject3);
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(k kVar) {
        return kVar.l - this.l;
    }
}
