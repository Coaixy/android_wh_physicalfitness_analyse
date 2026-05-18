package cn.fly.verify;

import android.text.TextUtils;
import com.cdo.oaps.ad.wrapper.BaseWrapper;
import java.util.HashMap;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class s {
    private static String[] d = {"112", "0", BaseWrapper.ENTER_ID_OAPS_ROAMING, "1", "110", "2", "6"};
    private static boolean e = false;
    private static boolean f = false;

    /* renamed from: a, reason: collision with root package name */
    private int f1643a;
    private n b;
    private HashMap<String, Object> c;
    private int g;
    private boolean h;
    private d i;

    private HashMap<String, Object> b(String str) {
        Long valueOf;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("phonescrip");
            String optString2 = jSONObject.optString("securityphone");
            String optString3 = jSONObject.optString("scripExpiresIn");
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("optoken", optString);
            hashMap.put("phone", optString2);
            if (cn.fly.verify.util.h.b().equals("CMCC")) {
                valueOf = Long.valueOf(c(optString3));
            } else {
                long currentTimeMillis = System.currentTimeMillis() + 600000;
                if (optString3 != null) {
                    try {
                        currentTimeMillis = (Integer.parseInt(optString3) * 1000) + System.currentTimeMillis();
                    } catch (Throwable unused) {
                    }
                }
                valueOf = Long.valueOf(currentTimeMillis);
            }
            hashMap.put("expired", valueOf);
            return hashMap;
        } catch (JSONException e2) {
            e.a().a(e2);
            HashMap<String, Object> hashMap2 = new HashMap<>();
            hashMap2.put("error", cn.fly.verify.util.h.b(e2));
            return hashMap2;
        }
    }

    private long c(String str) {
        long currentTimeMillis = System.currentTimeMillis() + 3600000;
        if (ah.a().z() != 0) {
            return (System.currentTimeMillis() + ((r2 * 60) * 1000)) - 10000;
        }
        try {
            return (System.currentTimeMillis() + (Integer.parseInt(str) * 1000)) - 10000;
        } catch (Throwable unused) {
            return currentTimeMillis;
        }
    }

    private HashMap<String, Object> d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("securityphone");
            String optString2 = jSONObject.optString("token");
            int optInt = jSONObject.optInt("tokenExpiresIn");
            if (cn.fly.verify.util.h.b().equals("CMCC")) {
                String optString3 = jSONObject.optString("phonescrip");
                long c = c(jSONObject.optString("scripExpiresIn"));
                HashMap<String, Object> hashMap = new HashMap<>();
                this.c = hashMap;
                hashMap.put("optoken", optString3);
                this.c.put("phone", optString);
                this.c.put("expired", Long.valueOf(c));
            }
            HashMap<String, Object> hashMap2 = new HashMap<>();
            hashMap2.put("optoken", optString2);
            hashMap2.put("phone", optString);
            hashMap2.put("expired", Long.valueOf(System.currentTimeMillis() + (optInt * 1000)));
            return hashMap2;
        } catch (JSONException e2) {
            e.a().a(e2);
            HashMap<String, Object> hashMap3 = new HashMap<>();
            hashMap3.put("error", cn.fly.verify.util.h.b(e2));
            return hashMap3;
        }
    }

    private HashMap<String, Object> e(String str) {
        return null;
    }

    public HashMap<String, Object> a() {
        return this.c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x021e, code lost:
    
        if (r12 != 302) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0131, code lost:
    
        if (cn.fly.verify.s.f == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0133, code lost:
    
        if (r17 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013b, code lost:
    
        throw new java.net.UnknownHostException();
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01dc A[EDGE_INSN: B:104:0x01dc->B:105:0x01dc BREAK  A[LOOP:1: B:76:0x01d3->B:80:0x033d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0209 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0284 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02a2 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0222 A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00f5 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bf A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0120 A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013e A[Catch: all -> 0x0038, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015e A[Catch: all -> 0x0038, TRY_ENTER, TryCatch #2 {all -> 0x0038, blocks: (B:3:0x0014, B:7:0x002e, B:9:0x0032, B:10:0x003e, B:11:0x0047, B:13:0x0063, B:14:0x006b, B:15:0x0073, B:29:0x0099, B:30:0x00a1, B:32:0x00a7, B:35:0x00bf, B:36:0x00cb, B:38:0x00cf, B:42:0x00d7, B:43:0x0100, B:45:0x0120, B:49:0x0127, B:50:0x012c, B:53:0x012f, B:57:0x0136, B:58:0x013b, B:60:0x013e, B:63:0x0145, B:64:0x0149, B:65:0x014d, B:67:0x0151, B:68:0x0156, B:71:0x015e, B:73:0x0166, B:74:0x01bb, B:75:0x01c0, B:76:0x01d3, B:105:0x01dc, B:107:0x0209, B:108:0x020c, B:115:0x02ee, B:119:0x027a, B:121:0x0284, B:123:0x028c, B:125:0x0292, B:126:0x029c, B:128:0x02a2, B:130:0x02aa, B:133:0x02bc, B:135:0x02c2, B:136:0x02b0, B:137:0x02cc, B:144:0x02e1, B:149:0x0222, B:151:0x0228, B:154:0x0232, B:155:0x0236, B:156:0x0242, B:160:0x023d, B:161:0x0259, B:167:0x0275, B:173:0x0174, B:176:0x0183, B:179:0x0192, B:182:0x01a1, B:185:0x01b0, B:187:0x00f5, B:189:0x0089, B:190:0x008e, B:191:0x0093, B:192:0x006e), top: B:2:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0321 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.HashMap<java.lang.String, java.lang.Object> a(cn.fly.verify.q r25) {
        /*
            Method dump skipped, instructions count: 977
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.s.a(cn.fly.verify.q):java.util.HashMap");
    }

    public HashMap<String, Object> a(q qVar, int i) {
        this.f1643a = i;
        return a(qVar);
    }

    public HashMap<String, Object> a(q qVar, String str, JSONObject jSONObject) {
        String str2;
        if ("103000".equals(str)) {
            String optString = jSONObject.optString("resultdata");
            if (TextUtils.isEmpty(optString)) {
                str2 = jSONObject.toString();
            } else if (qVar != null) {
                str2 = p.b(qVar.m(), optString, qVar.n());
            } else {
                str2 = null;
                str = "200025";
            }
            e.a().a("CMCCSDK resultData " + str2);
            int i = this.f1643a;
            if (i == 0 || i == 2) {
                return b(str2);
            }
            if (i == 1 || i == 3) {
                return d(str2);
            }
            if (i == 4) {
                return e(str2);
            }
            if (i == 5) {
                return a(str2);
            }
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("error", jSONObject != null ? jSONObject.toString() : "");
        try {
            hashMap.put("code", Integer.valueOf(Integer.parseInt(str)));
        } catch (Throwable unused) {
        }
        return hashMap;
    }

    private HashMap<String, Object> a(String str) {
        return null;
    }

    public synchronized SSLSocketFactory a(int i) {
        n nVar;
        try {
            if (i == 0) {
                nVar = new n(HttpsURLConnection.getDefaultSSLSocketFactory());
                if (this.b == null) {
                    this.b = nVar;
                }
            } else {
                if (this.b == null) {
                    this.b = new n(HttpsURLConnection.getDefaultSSLSocketFactory());
                }
                nVar = this.b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return nVar;
    }

    public void a(d dVar) {
        this.i = dVar;
    }

    public void a(boolean z) {
        this.h = z;
    }
}
