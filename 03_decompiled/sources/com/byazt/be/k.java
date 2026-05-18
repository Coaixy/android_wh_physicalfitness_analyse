package com.byazt.be;

import android.text.TextUtils;
import com.byazt.be.mi;
import com.byazt.iv.vr;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1429, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k implements ix {
    public static final com.byazt.yk.l st = vr.st("open_ad_sdk_union_meta_cache_kv");

    private String l(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        return "sp_reward_video_cache_".concat(String.valueOf(str));
    }

    @Override // com.byazt.be.ix
    public void ix(String str) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(st.get(l(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            st st2 = st.st((String) it.next());
            st2.l = false;
            copyOnWriteArraySet2.add(st2.toString());
        }
        st.put(l(str), copyOnWriteArraySet2);
    }

    @Override // com.byazt.be.ix
    public void st(String str, mi.ix ixVar, re reVar, mi.st stVar, com.byazt.be.st stVar2) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(st.get(l(str), copyOnWriteArraySet));
        if (stVar.k() <= 0) {
            return;
        }
        if (stVar.k() > 0 && copyOnWriteArraySet.size() >= stVar.k()) {
            Iterator it = copyOnWriteArraySet.iterator();
            st stVar3 = null;
            long j = 0;
            String str2 = null;
            while (it.hasNext()) {
                String str3 = (String) it.next();
                st st2 = st.st(str3);
                if (str2 == null || j < st2.st) {
                    j = st2.st;
                    str2 = str3;
                    stVar3 = st2;
                }
            }
            if (stVar3 != null) {
                stVar2.st(new mi.ix(stVar3.k, stVar3.st, stVar3.ix, stVar3.re));
            }
            copyOnWriteArraySet.remove(str2);
        }
        copyOnWriteArraySet.add(new st(ixVar.l, ixVar.st, ixVar.ix, reVar.st, ixVar.eb, reVar.ix, reVar.l).toString());
        st.put(l(str), copyOnWriteArraySet);
    }

    @com.byazt.od.st(st = {0, 1, 1429, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public int dm;
        public int eb;
        public long ix;
        public String k;
        public boolean l;
        public long mi;
        public String re;
        public long st;

        public st(String str, long j, long j2, boolean z, String str2, long j3, int i, int i2) {
            this.st = j;
            this.ix = j2;
            this.l = z;
            this.k = str;
            this.re = str2;
            this.mi = j3;
            this.dm = i;
            this.eb = i2;
        }

        public static st st(String str) {
            long j;
            long j2;
            boolean z;
            int i;
            String str2;
            long j3;
            String str3;
            String str4;
            long j4;
            int i2;
            boolean z2;
            long j5;
            long j6;
            String optString;
            String str5 = "";
            long j7 = 0;
            boolean z3 = true;
            try {
                JSONObject jSONObject = new JSONObject(str);
                j = jSONObject.optLong("create_time", 0L);
                try {
                    j2 = jSONObject.optLong(PushConstants.REGISTER_STATUS_EXPIRE_TIME, 0L);
                    try {
                        z3 = jSONObject.optBoolean("is_using", false);
                        optString = jSONObject.optString("material_data", "");
                        try {
                            i = jSONObject.optInt("save_version", 0);
                        } catch (JSONException unused) {
                            z = z3;
                            i = 0;
                        }
                    } catch (JSONException unused2) {
                        z = z3;
                        i = 0;
                        j3 = 0;
                        str2 = "";
                    }
                } catch (JSONException unused3) {
                    j2 = 0;
                    z = true;
                    i = 0;
                    str2 = "";
                    j3 = j2;
                    str3 = str5;
                    str4 = str2;
                    j4 = j3;
                    i2 = 0;
                    z2 = z;
                    j5 = j;
                    j6 = j2;
                    return new st(str3, j5, j6, z2, str4, j4, i2, i);
                }
                try {
                    str5 = jSONObject.optString(Constant.MAP_KEY_UUID, "");
                    j7 = jSONObject.optLong(RemoteMessageConst.Notification.PRIORITY, 0L);
                    str4 = str5;
                    j4 = j7;
                    z2 = z3;
                    i2 = jSONObject.optInt("index", 0);
                    j5 = j;
                    j6 = j2;
                    str3 = optString;
                } catch (JSONException unused4) {
                    z = z3;
                    j3 = j7;
                    str2 = str5;
                    str5 = optString;
                    str3 = str5;
                    str4 = str2;
                    j4 = j3;
                    i2 = 0;
                    z2 = z;
                    j5 = j;
                    j6 = j2;
                    return new st(str3, j5, j6, z2, str4, j4, i2, i);
                }
            } catch (JSONException unused5) {
                j = 0;
                j2 = 0;
            }
            return new st(str3, j5, j6, z2, str4, j4, i2, i);
        }

        public boolean ix(mi.st stVar) {
            if (System.currentTimeMillis() <= this.ix && !TextUtils.isEmpty(this.k)) {
                return stVar.l() && 7421 != this.eb;
            }
            return true;
        }

        public String toString() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("create_time", this.st);
                jSONObject.put(PushConstants.REGISTER_STATUS_EXPIRE_TIME, this.ix);
                jSONObject.put("is_using", this.l);
                jSONObject.put("material_data", this.k);
                jSONObject.put("save_version", this.eb);
                jSONObject.put(Constant.MAP_KEY_UUID, this.re);
                jSONObject.put(RemoteMessageConst.Notification.PRIORITY, this.mi);
                jSONObject.put("index", this.dm);
            } catch (JSONException unused) {
            }
            return jSONObject.toString();
        }

        public st(String str, long j, long j2, boolean z, String str2, long j3, int i) {
            this(str, j, j2, z, str2, j3, i, 7421);
        }

        public boolean st(mi.st stVar) {
            return (ix(stVar) || this.l) ? false : true;
        }
    }

    @Override // com.byazt.be.ix
    public mi.ix st(String str, mi.st stVar, long j, List<String> list) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet<>();
        copyOnWriteArraySet.addAll(st.get(l(str), copyOnWriteArraySet));
        return st(copyOnWriteArraySet, stVar, j, list);
    }

    private mi.ix st(CopyOnWriteArraySet<String> copyOnWriteArraySet, mi.st stVar, long j, List<String> list) {
        Iterator<String> it = copyOnWriteArraySet.iterator();
        st stVar2 = null;
        while (it.hasNext()) {
            st st2 = st.st(it.next());
            if (st2.st(stVar)) {
                String str = st2.re;
                if (list == null || str == null || !list.contains(str)) {
                    if (j <= 0 || st2.st >= j) {
                        int eb = stVar.eb();
                        if (eb == 1) {
                            if (stVar2 != null && stVar2.st >= st2.st) {
                            }
                            stVar2 = st2;
                        } else if (eb == 2) {
                            if (stVar2 != null && stVar2.mi >= st2.mi) {
                            }
                            stVar2 = st2;
                        } else {
                            if (eb != 3) {
                                return new mi.ix(st2.k, st2.st, st2.ix, st2.re);
                            }
                            if (stVar2 != null) {
                                int i = stVar2.dm;
                                int i2 = st2.dm;
                                if (i <= i2) {
                                    if (i == i2 && stVar2.st < st2.st) {
                                    }
                                }
                            }
                            stVar2 = st2;
                        }
                    }
                }
            }
        }
        if (stVar2 != null) {
            return new mi.ix(stVar2.k, stVar2.st, stVar2.ix, stVar2.re);
        }
        return null;
    }

    @Override // com.byazt.be.ix
    public void st(String str) {
        st.remove(l(str));
    }

    @Override // com.byazt.be.ix
    public void st(mi.st stVar) {
        st.clear();
    }

    @Override // com.byazt.be.ix
    public void st(String str, mi.st stVar, com.byazt.be.st stVar2) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(st.get(l(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            st st2 = st.st((String) it.next());
            if (!st2.ix(stVar)) {
                copyOnWriteArraySet2.add(st2.toString());
            } else if (stVar2 != null) {
                stVar2.st(new mi.ix(st2.k, st2.st, st2.ix, st2.re));
            }
        }
        st.put(l(str), copyOnWriteArraySet2);
    }

    @Override // com.byazt.be.ix
    public void st(String str, String str2) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(st.get(l(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (!TextUtils.equals(st.st(str3).re, str2)) {
                copyOnWriteArraySet2.add(str3);
            }
        }
        st.put(l(str), copyOnWriteArraySet2);
    }

    @Override // com.byazt.be.ix
    public void st(String str, String str2, boolean z) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        copyOnWriteArraySet.addAll(st.get(l(str), copyOnWriteArraySet));
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            st st2 = st.st(str3);
            if (TextUtils.equals(st2.re, str2)) {
                st2.l = z;
                copyOnWriteArraySet2.add(st2.toString());
            } else {
                copyOnWriteArraySet2.add(str3);
            }
        }
        st.put(l(str), copyOnWriteArraySet2);
    }
}
