package com.byazt.br;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.exoplayer2.ExoPlayer;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.ba;
import com.igexin.push.core.b;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_MAX_JITTER_BUFFER_DELAY, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static boolean ix = false;
    public static long k = 0;
    public static Map<Integer, String> l = null;
    public static String st = "SettingRitRepertoryImpl";

    public static void delete(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.ma.st.delete(jf.getContext(), "setting_rit", "rit=?", new String[]{str});
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0026 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean eb(java.lang.String r8) {
        /*
            android.content.Context r0 = com.byazt.hv.jf.getContext()
            java.lang.String[] r4 = new java.lang.String[]{r8}
            r6 = 0
            r7 = 0
            java.lang.String r1 = "setting_rit"
            r2 = 0
            java.lang.String r3 = "rit=?"
            r5 = 0
            android.database.Cursor r8 = com.byazt.ma.st.query(r0, r1, r2, r3, r4, r5, r6, r7)
            if (r8 == 0) goto L23
            int r0 = r8.getCount()     // Catch: java.lang.Throwable -> L1e
            if (r0 <= 0) goto L23
            r0 = 1
            goto L24
        L1e:
            r0 = move-exception
            r8.close()
            throw r0
        L23:
            r0 = 0
        L24:
            if (r8 == 0) goto L29
            r8.close()
        L29:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.br.l.eb(java.lang.String):boolean");
    }

    public static void ix() {
        ix = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0054, code lost:
    
        if (0 != 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.Map<java.lang.Integer, java.lang.String> k() {
        /*
            java.lang.String r0 = "value"
            java.lang.String r1 = "_id"
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r3 = 0
            android.content.Context r4 = com.byazt.hv.jf.getContext()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L54
            java.lang.String r5 = "setting_global_info"
            java.lang.String[] r6 = new java.lang.String[]{r1, r0}     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L54
            r10 = 0
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            android.database.Cursor r3 = com.byazt.ma.st.query(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L54
            if (r3 != 0) goto L25
            if (r3 == 0) goto L24
            r3.close()
        L24:
            return r2
        L25:
            boolean r4 = r3.moveToNext()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L54
            if (r4 == 0) goto L4a
            int r4 = r3.getColumnIndex(r1)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L44
            int r4 = r3.getInt(r4)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L44
            int r5 = r3.getColumnIndex(r0)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L44
            java.lang.String r5 = r3.getString(r5)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L44
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L44
            if (r5 != 0) goto L46
            java.lang.String r5 = ""
            goto L46
        L44:
            r0 = move-exception
            goto L4e
        L46:
            r2.put(r4, r5)     // Catch: java.lang.Exception -> L25 java.lang.Throwable -> L44
            goto L25
        L4a:
            r3.close()
            goto L57
        L4e:
            if (r3 == 0) goto L53
            r3.close()
        L53:
            throw r0
        L54:
            if (r3 == 0) goto L57
            goto L4a
        L57:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.br.l.k():java.util.Map");
    }

    public static String l() {
        return "CREATE TABLE IF NOT EXISTS setting_rit (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT UNIQUE,value TEXT,slot TEXT,config TEXT,preview_ads TEXT)";
    }

    public static boolean st() {
        return ix;
    }

    public static JSONObject ix(String str) throws JSONException {
        int columnIndex;
        if (!st()) {
            return null;
        }
        Cursor query = com.byazt.ma.st.query(jf.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        if (query == null || query.getCount() <= 0) {
            if (query != null) {
                query.close();
            }
            return null;
        }
        try {
            String string = (!query.moveToNext() || (columnIndex = query.getColumnIndex(b.X)) < 0) ? "" : query.getString(columnIndex);
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(com.byazt.hd.st.l(string));
            }
        } finally {
            try {
                query.close();
                return null;
            } finally {
                try {
                    query.close();
                } catch (Throwable unused) {
                }
            }
        }
        try {
            query.close();
        } catch (Throwable unused2) {
        }
        return null;
    }

    public static JSONObject l(String str) throws JSONException {
        int columnIndex;
        if (!st()) {
            return null;
        }
        Cursor query = com.byazt.ma.st.query(jf.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        if (query == null || query.getCount() <= 0) {
            if (query != null) {
                query.close();
            }
            return null;
        }
        try {
            String string = (!query.moveToNext() || (columnIndex = query.getColumnIndex("preview_ads")) < 0) ? "" : query.getString(columnIndex);
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(com.byazt.hd.st.l(string));
            }
        } finally {
            try {
                query.close();
                return null;
            } finally {
                try {
                    query.close();
                } catch (Throwable unused) {
                }
            }
        }
        try {
            query.close();
        } catch (Throwable unused2) {
        }
        return null;
    }

    public static String st(int i, String str) {
        if (l == null || System.currentTimeMillis() - k > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            k = System.currentTimeMillis();
            l = k();
        }
        Map<Integer, String> map = l;
        if (map != null && !map.containsKey(Integer.valueOf(i))) {
            return str;
        }
        try {
            String l2 = com.byazt.hd.st.l(map.get(Integer.valueOf(i)));
            return b.m.equals(l2) ? "" : l2;
        } catch (Exception unused) {
            return str;
        }
    }

    public static Map<String, String> st(String str) throws JSONException {
        JSONObject ix2 = ix(str);
        HashMap hashMap = null;
        if (ix2 == null) {
            return null;
        }
        String optString = ix2.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        try {
            HashMap hashMap2 = new HashMap();
            try {
                JSONObject optJSONObject = new JSONObject(optString).optJSONObject("headers");
                if (optJSONObject == null) {
                    return null;
                }
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    hashMap2.put(next, optJSONObject.optString(next));
                }
                return hashMap2;
            } catch (Exception unused) {
                hashMap = hashMap2;
                return hashMap;
            }
        } catch (Exception unused2) {
        }
    }

    public static void k(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("preview_ads", "");
            com.byazt.ma.st.update(jf.getContext(), "setting_rit", contentValues, "rit=?", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    public static void ix(JSONObject jSONObject, String str) throws JSONException {
        JSONObject l2;
        if ((jSONObject == null && TextUtils.isEmpty(str)) || (l2 = l(str)) == null) {
            return;
        }
        if (l2.has("preview_ads_save_time") && System.currentTimeMillis() - l2.optLong("preview_ads_save_time") > 3600000) {
            k(str);
            return;
        }
        if (l2.has("image_mode")) {
            jSONObject.put("image_mode", l2.optString("image_mode"));
        }
        if (l2.has("preview_extra")) {
            jSONObject.put("preview_extra", l2.optString("preview_extra"));
        }
        if (l2.has("preview_ads")) {
            jSONObject.put("preview_ads", l2.optJSONObject("preview_ads"));
        }
    }

    public static void l(int i, String str) {
        if (st()) {
            if (TextUtils.isEmpty(str)) {
                str = b.m;
            }
            Cursor query = com.byazt.ma.st.query(jf.getContext(), "setting_global_info", null, "_id=?", new String[]{String.valueOf(i)}, null, null, null);
            boolean z = query != null && query.getCount() > 0;
            if (query != null) {
                try {
                    query.close();
                } catch (Exception unused) {
                }
            }
            String ix2 = com.byazt.hd.st.ix(str);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_id", Integer.valueOf(i));
            contentValues.put("value", ix2);
            if (z) {
                com.byazt.ma.st.update(jf.getContext(), "setting_global_info", contentValues, "_id=?", new String[]{String.valueOf(i)});
            } else {
                com.byazt.ma.st.insert(jf.getContext(), "setting_global_info", contentValues);
            }
        }
    }

    public static void st(JSONObject jSONObject, String str) throws JSONException {
        JSONObject ix2 = ix(str);
        if (ix2 == null) {
            return;
        }
        String optString = ix2.optString("aid");
        String optString2 = ix2.optString(ba.D);
        String optString3 = ix2.optString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND);
        if (!TextUtils.isEmpty(optString)) {
            jSONObject.put("ad_id", optString);
        }
        if (!TextUtils.isEmpty(optString2)) {
            jSONObject.put("creative_id", optString2);
        }
        if (TextUtils.isEmpty(optString3)) {
            return;
        }
        jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, optString3);
    }

    public static void ix(int i, String str) {
        if (st()) {
            if (TextUtils.isEmpty(str)) {
                str = b.m;
            }
            try {
                com.byazt.ma.st.st(jf.getContext(), "INSERT OR REPLACE INTO setting_base_info (_id, value) VALUES (" + i + ", '" + com.byazt.hd.st.ix(str) + "')", "setting_base_info");
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    public static void st(String str, JSONObject jSONObject) {
        if (!st() || TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        Cursor query = com.byazt.ma.st.query(jf.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        boolean z = query != null && query.getCount() > 0;
        if (query != null) {
            try {
                query.close();
            } catch (Throwable unused) {
            }
        }
        JSONObject st2 = com.byazt.hd.st.st(jSONObject);
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", str);
        contentValues.put("value", st2.toString());
        if (z) {
            com.byazt.ma.st.update(jf.getContext(), "setting_rit", contentValues, "rit=?", new String[]{str});
        } else {
            com.byazt.ma.st.insert(jf.getContext(), "setting_rit", contentValues);
        }
    }

    public static void st(com.byazt.cy.ix ixVar) {
        if (st()) {
            String k2 = ixVar.k();
            if (eb(k2)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("img_width", ixVar.re());
                    jSONObject.put("img_height", ixVar.mi());
                    jSONObject.put("express_width", ixVar.dm());
                    jSONObject.put("express_height", ixVar.lg());
                    jSONObject.put(a.O, ixVar.sl());
                } catch (JSONException e) {
                    ax.st(e);
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("rit", k2);
                contentValues.put("slot", com.byazt.hd.st.ix(jSONObject.toString()));
                com.byazt.ma.st.update(jf.getContext(), "setting_rit", contentValues, "rit=?", new String[]{k2});
            }
        }
    }
}
