package com.byazt.ve;

import android.content.ContentValues;
import android.database.Cursor;
import android.util.LruCache;
import com.byazt.hv.jf;
import com.byazt.id.lg;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.tmb.dm;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static final LruCache<String, Integer> st = new LruCache<>(20);
    public static final Map<Integer, ix> ix = new ConcurrentHashMap();

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, 877})
    public static class ix {
        public JSONObject ix;
        public long st;

        private boolean ix(int i) {
            return System.currentTimeMillis() - this.st <= ((long) (Math.max(0, dm.st(i).ek()) * 60000)) && this.ix != null;
        }

        public JSONObject st(int i) {
            if (!ix(i)) {
                this.ix = l.l(i);
                this.st = System.currentTimeMillis();
            }
            return this.ix;
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public int eb = 0;
        public String ix;
        public int k;
        public long l;
        public int st;

        public st(int i, String str, int i2, long j) {
            this.st = i;
            this.ix = str;
            this.k = i2;
            this.l = j;
        }

        public void st(int i) {
            this.eb = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject l(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int ax = dm.st(i).ax();
        if (ax <= 0) {
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis() - (ax * 60000);
        Cursor query = com.byazt.ma.st.query(jf.getContext(), "meta_req_record", null, "slot_type = ? and create_time >= ? and event_type = 1", new String[]{String.valueOf(i), String.valueOf(currentTimeMillis)}, null, null, null);
        if (query == null || !query.moveToFirst()) {
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        } else {
            int i9 = 0;
            int i10 = 0;
            i4 = 0;
            int i11 = 0;
            i5 = 0;
            do {
                int i12 = query.getInt(query.getColumnIndex("status"));
                if (i12 == 1) {
                    i9 += query.getInt(query.getColumnIndex("request_count"));
                } else if (i12 == 2) {
                    i10 += query.getInt(query.getColumnIndex("request_count"));
                    i4 += query.getInt(query.getColumnIndex("response_count"));
                } else if (i12 == 3) {
                    i11 += query.getInt(query.getColumnIndex("request_count"));
                    i5 += query.getInt(query.getColumnIndex("response_count"));
                }
            } while (query.moveToNext());
            i3 = i9 + i10 + i11;
            i2 = i4 + i5;
        }
        Cursor query2 = com.byazt.ma.st.query(jf.getContext(), "meta_req_record", null, "slot_type = ? and create_time >= ? and event_type = 2", new String[]{String.valueOf(i), String.valueOf(currentTimeMillis)}, null, null, null);
        if (query2 == null || !query2.moveToFirst()) {
            i6 = 0;
            i7 = 0;
            i8 = 0;
        } else {
            int i13 = 0;
            int i14 = 0;
            do {
                int parseInt = Integer.parseInt(query2.getString(query2.getColumnIndex("status")));
                if (parseInt == 1) {
                    i13++;
                } else if (parseInt == 2) {
                    i14++;
                }
            } while (query2.moveToNext());
            i7 = i13;
            i8 = i13 + i14;
            i6 = i14;
        }
        if (query != null) {
            query.close();
        }
        if (query2 != null) {
            query2.close();
        }
        int i15 = i3 <= 0 ? -1 : (int) ((i2 * 100.0f) / i3);
        int i16 = i2 <= 0 ? -1 : (int) ((i4 * 100.0f) / i2);
        int i17 = i2 <= 0 ? -1 : (int) ((i5 * 100.0f) / i2);
        int i18 = (i8 <= 0 || i2 <= 0) ? -1 : (int) ((i8 * 100.0f) / i2);
        int i19 = i8 <= 0 ? -1 : (int) ((i6 * 100.0f) / i8);
        int i20 = i8 > 0 ? (int) ((i7 * 100.0f) / i8) : -1;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("send_request_sum", i3);
            jSONObject.put("send_response_sum", i2);
            jSONObject.put("send_fill_rate", i15);
            jSONObject.put("send_net_rate", i16);
            jSONObject.put("send_cache_rate", i17);
            jSONObject.put("show_sum", i8);
            jSONObject.put("show_rate", i18);
            jSONObject.put("show_cache_rate", i19);
            jSONObject.put("show_net_rate", i20);
            jSONObject.put("interval_minute", ax);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static JSONObject st(int i) {
        Map<Integer, ix> map = ix;
        if (map.get(Integer.valueOf(i)) == null) {
            map.put(Integer.valueOf(i), new ix());
        }
        ix ixVar = map.get(Integer.valueOf(i));
        if (ixVar != null) {
            return ixVar.st(i);
        }
        return null;
    }

    public static void st(final st stVar, final int i) {
        if (stVar != null && dm.st(stVar.st).ax() > 0) {
            mi.st(new lg("cacheDataCenter-recordSend") { // from class: com.byazt.ve.l.1
                @Override // java.lang.Runnable
                public void run() {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("rit", stVar.ix);
                    contentValues.put("slot_type", Integer.valueOf(stVar.st));
                    contentValues.put("create_time", Long.valueOf(stVar.l));
                    contentValues.put("status", Integer.valueOf(i));
                    contentValues.put("request_count", Integer.valueOf(stVar.k));
                    contentValues.put("response_count", Integer.valueOf(stVar.eb));
                    contentValues.put("event_type", (Integer) 1);
                    com.byazt.ma.st.insert(jf.getContext(), "meta_req_record", contentValues);
                }
            });
        }
    }

    public static void st(final zw zwVar) {
        LruCache<String, Integer> lruCache = st;
        if (lruCache.get(zwVar.nr()) != null) {
            return;
        }
        lruCache.put(zwVar.nr(), 1);
        final int v = uh.v(zwVar);
        if (dm.st(v).ax() <= 0) {
            return;
        }
        mi.st(new lg("cacheDataCenter-recordShow") { // from class: com.byazt.ve.l.2
            @Override // java.lang.Runnable
            public void run() {
                String st2 = uh.st(zwVar, "");
                ContentValues contentValues = new ContentValues();
                contentValues.put("rit", st2);
                contentValues.put("slot_type", Integer.valueOf(v));
                contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("status", Integer.valueOf(zwVar.pg() ? 2 : 1));
                contentValues.put("event_type", (Integer) 2);
                com.byazt.ma.st.insert(jf.getContext(), "meta_req_record", contentValues);
            }
        });
    }

    public static void st() {
        mi.st(new lg("cacheDataCenter-clearOldData") { // from class: com.byazt.ve.l.3
            @Override // java.lang.Runnable
            public void run() {
                com.byazt.ma.st.delete(jf.getContext(), "meta_req_record", "create_time < ?", new String[]{String.valueOf(System.currentTimeMillis() - 86400000)});
            }
        });
    }
}
