package com.byazt.iv;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class re {

    @com.byazt.od.st(st = {0, 1, 111, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_STATS_REPORT_INTERVAL})
    public static class st implements Comparable<st> {
        public String ix;
        public long st;

        public st(String str, long j) {
            this.ix = str;
            this.st = j;
        }

        @Override // java.lang.Comparable
        /* renamed from: st, reason: merged with bridge method [inline-methods] */
        public int compareTo(st stVar) {
            if (stVar == null) {
                return 1;
            }
            long j = this.st;
            long j2 = stVar.st;
            if (j > j2) {
                return 1;
            }
            return j == j2 ? 0 : -1;
        }
    }

    private static void delete(int i, int i2, com.byazt.yk.l lVar, int i3) {
        if (lVar == null) {
            return;
        }
        try {
            Map all = lVar.getAll();
            if (all != null && all.size() != 0) {
                int size = all.size();
                if (st(i)) {
                    if (size > 1) {
                        lVar.clear();
                        return;
                    }
                    return;
                }
                if (i3 >= i2) {
                    lVar.clear();
                    return;
                }
                int i4 = size + i3;
                if (i4 > i2) {
                    PriorityQueue priorityQueue = new PriorityQueue();
                    for (Map.Entry entry : all.entrySet()) {
                        String st2 = st((String) entry.getValue());
                        JSONObject jSONObject = (st2 == null || !st2.contains("pre_fetch_time")) ? null : new JSONObject(st2);
                        if (jSONObject != null) {
                            priorityQueue.add(new st((String) entry.getKey(), jSONObject.optLong("pre_fetch_time")));
                        }
                    }
                    int size2 = priorityQueue.size();
                    int i5 = i4 - i2;
                    if (size2 == 0 || size2 < i5) {
                        lVar.clear();
                        return;
                    }
                    for (int i6 = 0; i6 < i5; i6++) {
                        st stVar = (st) priorityQueue.poll();
                        if (stVar != null) {
                            lVar.remove(stVar.ix);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean st(int i) {
        return i == 3 || i == 7 || i == 8;
    }

    public static void st(com.byazt.tmb.st stVar, int i, int i2) {
        if (stVar == null || stVar.ix() == null || i2 <= 0) {
            return;
        }
        List<com.byazt.tmb.zw> ix = stVar.ix();
        int size = ix.size();
        try {
            com.byazt.yk.l st2 = vr.st(i + "_prefetch_new");
            delete(i, i2, st2, size);
            for (com.byazt.tmb.zw zwVar : ix) {
                String by = zwVar.by();
                String ix2 = com.byazt.hd.st.ix(zwVar.cb().toString());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pre_fetch_time", System.currentTimeMillis());
                jSONObject.put("message", ix2);
                com.byazt.kb.k.st(by, jSONObject.toString(), st2);
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }

    private static String st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String optString = new JSONObject(str).optString("data");
            if (TextUtils.isEmpty(optString)) {
                return null;
            }
            return optString;
        } catch (Exception unused) {
            return null;
        }
    }

    public static com.byazt.tmb.zw st(String str, int i) {
        if (com.byazt.hv.jf.ix().tp() <= 0) {
            return null;
        }
        com.byazt.yk.l st2 = vr.st(i + "_prefetch_new");
        String st3 = com.byazt.kb.k.st(str, st2);
        if (!TextUtils.isEmpty(st3)) {
            try {
                if (st3.contains("pre_fetch_time")) {
                    st3 = new JSONObject(st3).optString("message");
                }
                com.byazt.tmb.zw st4 = com.byazt.hv.st.st(new JSONObject(com.byazt.hd.st.l(st3)));
                com.byazt.kb.k.delete(str, st2, false);
                return st4;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
