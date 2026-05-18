package com.getui.gtc.dim;

import android.text.TextUtils;
import com.getui.gtc.dim.DimRequest;
import com.getui.gtc.dim.b.b;
import com.getui.gtc.dim.b.c;
import com.getui.gtc.dim.b.d;
import com.getui.gtc.dim.b.e;
import com.getui.gtc.dim.b.g;
import com.getui.gtc.dim.b.h;
import com.getui.gtc.dim.e.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final c f4682a;
    private final d b;
    private final g c;
    private final Map<String, Object> d;
    private final Map<String, List<String>> e;
    private final Map<String, Boolean> f;
    private final Map<String, Boolean> g;

    /* renamed from: com.getui.gtc.dim.a$a, reason: collision with other inner class name */
    public static class C0399a {

        /* renamed from: a, reason: collision with root package name */
        private static final a f4683a = new a(0);
    }

    private a() {
        this.d = new ConcurrentHashMap();
        HashMap hashMap = new HashMap();
        this.e = hashMap;
        this.f = new HashMap();
        this.g = new HashMap();
        this.f4682a = c.a();
        this.b = d.a.f4690a;
        this.c = g.d();
        hashMap.put("dim-2-1-21-4", Arrays.asList("dim-2-1-21-5", "dim-2-1-21-3", "dim-2-1-21-1", "dim-2-1-21-2"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x03e0, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.List<java.lang.String> c(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 1282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.dim.a.c(java.lang.String):java.util.List");
    }

    public final Object a(DimRequest dimRequest, boolean z) {
        if (dimRequest == null || TextUtils.isEmpty(dimRequest.getKey())) {
            return null;
        }
        b.a(dimRequest.toString());
        String key = dimRequest.getKey();
        boolean z2 = false;
        if (z && this.e.containsKey(key)) {
            List<String> list = this.e.get(dimRequest.getKey());
            if (list == null || list.size() <= 0) {
                b.b("dim not found subKeys for " + dimRequest.getKey());
            } else {
                for (String str : list) {
                    DimRequest build = new DimRequest.Builder(dimRequest).build();
                    build.setKey(str);
                    Object a2 = a(build, false);
                    if (com.getui.gtc.dim.e.c.a(a2)) {
                        return a2;
                    }
                }
            }
            return null;
        }
        synchronized (this.d) {
            try {
                if (this.d.get(key) == null) {
                    this.d.put(key, new Object());
                }
            } finally {
            }
        }
        synchronized (this.d.get(key)) {
            try {
                if (dimRequest.isSkipCache()) {
                    Boolean bool = this.g.get(key);
                    if (bool == null) {
                        bool = this.g.get("dim-2-2-0-1");
                    }
                    boolean booleanValue = bool != null ? bool.booleanValue() : false;
                    b.a("dim skip cache enable check for " + key + ", dycValue = " + bool + ", localValue = false, use " + booleanValue);
                    if (booleanValue) {
                        e a3 = this.c.a(dimRequest);
                        b.a(key + " skip cache call dim from " + a3.f4691a);
                        if (!com.getui.gtc.dim.e.c.a(a3.b)) {
                            h a4 = this.f4682a.a(key);
                            if (a4 == null) {
                                a4 = d.a(key);
                            }
                            if (a4 != null && com.getui.gtc.dim.e.c.a(a4.f4698a) && (a(key) || !this.b.a(a4, key))) {
                                this.f4682a.a(key, a4.f4698a, -1L);
                                d.a(key, a4.f4698a);
                                b.a(key + " update dim ram and storage result = " + a4.f4698a);
                                z2 = true;
                            }
                        }
                        String str2 = a3.f4691a;
                        if (!"none".equals(str2)) {
                            if (!z2) {
                                this.f4682a.a(key, a3.b, -1L);
                                d.a(key, a3.b);
                            }
                            b.a(key + " use dim " + str2 + " result = " + a3.b);
                        }
                        return a3.b;
                    }
                }
                h a5 = this.f4682a.a(key);
                if (a5 != null && !this.b.a(a5, key)) {
                    b.a(key + " use dim ram result = " + a5.f4698a);
                    return a5.f4698a;
                }
                h a6 = d.a(key);
                if (a6 != null && !this.b.a(a6, key)) {
                    this.f4682a.a(key, a6.f4698a, a6.b);
                    b.a(key + " use dim storage result = " + a6.f4698a);
                    return a6.f4698a;
                }
                e a7 = this.c.a(dimRequest);
                b.a(key + " call dim from " + a7.f4691a);
                if (!com.getui.gtc.dim.e.c.a(a7.b) && a(key)) {
                    if (a5 != null && com.getui.gtc.dim.e.c.a(a5.f4698a)) {
                        this.f4682a.a(key, a5.f4698a, -1L);
                        d.a(key, a5.f4698a);
                        b.a(key + " use dim ram result for reserve = " + a5.f4698a);
                        return a5.f4698a;
                    }
                    if (a6 != null && com.getui.gtc.dim.e.c.a(a6.f4698a)) {
                        this.f4682a.a(key, a6.f4698a, -1L);
                        d.a(key, a6.f4698a);
                        b.a(key + " use dim storage result for reserve = " + a6.f4698a);
                        return a6.f4698a;
                    }
                }
                String str3 = a7.f4691a;
                if (!"none".equals(str3)) {
                    this.f4682a.a(key, a7.b, -1L);
                    d.a(key, a7.b);
                    b.a(key + " use dim " + str3 + " result = " + a7.b);
                }
                return a7.b;
            } finally {
            }
        }
    }

    public final Serializable b(String str, String str2) {
        char c;
        try {
            switch (str.hashCode()) {
                case 378146557:
                    if (str.equals("dim-2-3-10-1")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 378146558:
                    if (str.equals("dim-2-3-10-2")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 378147518:
                    if (str.equals("dim-2-3-11-1")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 378147519:
                    if (str.equals("dim-2-3-11-2")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 378148479:
                    if (str.equals("dim-2-3-12-1")) {
                        c = 30;
                        break;
                    }
                    c = 65535;
                    break;
                case 378149440:
                    if (str.equals("dim-2-3-13-1")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 378149441:
                    if (str.equals("dim-2-3-13-2")) {
                        c = 26;
                        break;
                    }
                    c = 65535;
                    break;
                case 378150401:
                    if (str.equals("dim-2-3-14-1")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 378150402:
                    if (str.equals("dim-2-3-14-2")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 378151362:
                    if (str.equals("dim-2-3-15-1")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 378151363:
                    if (str.equals("dim-2-3-15-2")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case 378152323:
                    if (str.equals("dim-2-3-16-1")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case 378152324:
                    if (str.equals("dim-2-3-16-2")) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674766171:
                    if (str.equals("dim-2-3-1-1")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674766172:
                    if (str.equals("dim-2-3-1-2")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674767132:
                    if (str.equals("dim-2-3-2-1")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674767133:
                    if (str.equals("dim-2-3-2-2")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674768093:
                    if (str.equals("dim-2-3-3-1")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674768094:
                    if (str.equals("dim-2-3-3-2")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674769054:
                    if (str.equals("dim-2-3-4-1")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674769055:
                    if (str.equals("dim-2-3-4-2")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674770015:
                    if (str.equals("dim-2-3-5-1")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674770016:
                    if (str.equals("dim-2-3-5-2")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674770976:
                    if (str.equals("dim-2-3-6-1")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674770977:
                    if (str.equals("dim-2-3-6-2")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674771937:
                    if (str.equals("dim-2-3-7-1")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674771938:
                    if (str.equals("dim-2-3-7-2")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674772898:
                    if (str.equals("dim-2-3-8-1")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674772899:
                    if (str.equals("dim-2-3-8-2")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674773859:
                    if (str.equals("dim-2-3-9-1")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1674773860:
                    if (str.equals("dim-2-3-9-2")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case '\b':
                case '\t':
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                    return this.c.b(str, str2);
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                    return this.b.a(str, str2);
                case 30:
                    return Boolean.valueOf(this.c.a(str, str2));
                default:
                    return null;
            }
        } catch (Throwable th) {
            b.b(th);
            return null;
        }
    }

    public /* synthetic */ a(byte b) {
        this();
    }

    private void a(String str, int i) {
        this.f.put(str, Boolean.valueOf(i != 0));
        b.a("dim use expired enable set: " + str + " : " + i);
    }

    private void b(String str, int i) {
        this.g.put(str, Boolean.valueOf(i != 0));
        b.a("dim skip cache enable set: " + str + " : " + i);
    }

    private void c(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.e.put(str, arrayList);
        for (String str3 : str2.split(",")) {
            arrayList.add(str3.trim().toLowerCase());
        }
        b.a("dim complex policy set: " + str + " : " + str2);
    }

    private static boolean b(String str) {
        str.hashCode();
        switch (str) {
            case "dim-2-1-1-1":
            case "dim-2-1-1-3":
            case "dim-2-1-1-4":
            case "dim-2-1-2-1":
            case "dim-2-1-2-3":
            case "dim-2-1-2-4":
            case "dim-2-1-3-1":
            case "dim-2-1-3-2":
            case "dim-2-1-4-1":
            case "dim-2-1-5-1":
            case "dim-2-1-6-1":
            case "dim-2-1-6-3":
            case "dim-2-1-6-4":
            case "dim-2-1-7-1":
            case "dim-2-1-8-1":
                return true;
            default:
                return false;
        }
    }

    public final void a(String str, String str2) {
        char c;
        try {
            char c2 = 0;
            char c3 = 1;
            switch (str.hashCode()) {
                case 1673842650:
                    if (str.equals("dim-2-2-1-1")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1673843611:
                    if (str.equals("dim-2-2-2-1")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1673844572:
                    if (str.equals("dim-2-2-3-1")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1673845533:
                    if (str.equals("dim-2-2-4-1")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c != 0) {
                if (c == 1) {
                    this.c.f(str2);
                    return;
                } else if (c == 2) {
                    this.c.a(Caller.valueOf(str2));
                    return;
                } else {
                    if (c != 3) {
                        return;
                    }
                    com.getui.gtc.dim.b.b.a().a(Long.parseLong(str2));
                    return;
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(str2);
                this.c.c(str2);
                try {
                    String optString = jSONObject.optString("sdk.gtc.dim.pm.use_uid.policy");
                    if (!TextUtils.isEmpty(optString) && !"none".equals(optString)) {
                        for (String str3 : optString.split(",")) {
                            if (str3.contains(":")) {
                                String[] split = str3.split(":");
                                int parseInt = Integer.parseInt(split[1]);
                                if ("*".equals(split[0])) {
                                    this.c.a("dim-2-2-0-1", parseInt);
                                } else {
                                    this.c.a(split[0], parseInt);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    b.a(th);
                }
                try {
                    String optString2 = jSONObject.optString("sdk.gtc.dim.storage.valid.time");
                    if (!TextUtils.isEmpty(optString2)) {
                        String[] split2 = optString2.split(",");
                        int length = split2.length;
                        int i = 0;
                        while (i < length) {
                            String str4 = split2[i];
                            if (str4.contains(":")) {
                                String[] split3 = str4.split(":");
                                List<String> c4 = c(split3[c2]);
                                long parseLong = Long.parseLong(split3[c3]) * 1000;
                                Iterator<String> it = c4.iterator();
                                while (it.hasNext()) {
                                    this.b.a(it.next(), parseLong);
                                }
                            } else {
                                this.b.a("dim-2-2-0-1", Long.parseLong(str4) * 1000);
                            }
                            i++;
                            c2 = 0;
                            c3 = 1;
                        }
                    }
                } catch (Throwable th2) {
                    b.a(th2);
                }
                try {
                    String optString3 = jSONObject.optString("sdk.gtc.dim.rom.map.extension");
                    if (!TextUtils.isEmpty(optString3) && !optString3.equals("none")) {
                        for (String str5 : optString3.toLowerCase().split(",")) {
                            String[] split4 = str5.trim().split(":");
                            if (split4.length >= 2) {
                                com.getui.gtc.dim.c.a.f4699a.put(split4[0].trim(), split4[1].trim());
                                b.a("dim sys rom map set: " + split4[0].trim() + ":" + split4[1].trim());
                            }
                        }
                    }
                } catch (Throwable th3) {
                    b.a(th3);
                }
                try {
                    String optString4 = jSONObject.optString("sdk.gtc.dim.sys.call.black.version");
                    if (!TextUtils.isEmpty(optString4) && !"none".equals(optString4)) {
                        for (String str6 : optString4.split(",")) {
                            if (str6.contains(":")) {
                                String[] split5 = str6.split(":");
                                if ("*".equals(split5[0])) {
                                    this.c.e("dim-2-2-0-1", split5[1]);
                                } else {
                                    Iterator<String> it2 = c(split5[0]).iterator();
                                    while (it2.hasNext()) {
                                        this.c.e(it2.next(), split5[1]);
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th4) {
                    b.a(th4);
                }
                try {
                    String optString5 = jSONObject.optString("sdk.gtc.dim.sys.call.black.model");
                    if (!TextUtils.isEmpty(optString5) && !"none".equals(optString5)) {
                        for (String str7 : optString5.split(",")) {
                            if (str7.contains(":")) {
                                String[] split6 = str7.split(":");
                                Iterator<String> it3 = c(split6[0]).iterator();
                                while (it3.hasNext()) {
                                    this.c.g(it3.next(), split6[1]);
                                }
                            }
                        }
                    }
                } catch (Throwable th5) {
                    b.a(th5);
                }
                try {
                    String optString6 = jSONObject.optString("sdk.gtc.dim.sys.call.black.rom");
                    if (!TextUtils.isEmpty(optString6) && !"none".equals(optString6)) {
                        String[] split7 = optString6.split(",");
                        int length2 = split7.length;
                        int i2 = 0;
                        while (i2 < length2) {
                            String str8 = split7[i2];
                            if (str8.contains(":")) {
                                String[] split8 = str8.split(":");
                                List<String> c5 = c(split8[0]);
                                for (int i3 = 1; i3 < split8.length; i3++) {
                                    Iterator<String> it4 = c5.iterator();
                                    while (it4.hasNext()) {
                                        String[] strArr = split7;
                                        int i4 = length2;
                                        this.c.f(it4.next(), split8[i3]);
                                        split7 = strArr;
                                        length2 = i4;
                                    }
                                }
                            }
                            i2++;
                            split7 = split7;
                            length2 = length2;
                        }
                    }
                } catch (Throwable th6) {
                    b.a(th6);
                }
                try {
                    String optString7 = jSONObject.optString("sdk.gtc.dim.sys.call.enable");
                    if (!TextUtils.isEmpty(optString7)) {
                        for (String str9 : optString7.split(",")) {
                            if (str9.contains(":")) {
                                String[] split9 = str9.split(":");
                                List<String> c6 = c(split9[0]);
                                int parseInt2 = Integer.parseInt(split9[1]);
                                Iterator<String> it5 = c6.iterator();
                                while (it5.hasNext()) {
                                    this.c.b(it5.next(), parseInt2);
                                }
                            } else {
                                this.c.b("dim-2-2-0-1", Integer.parseInt(str9));
                            }
                        }
                    }
                } catch (Throwable th7) {
                    b.a(th7);
                }
                try {
                    String optString8 = jSONObject.optString("sdk.gtc.dim.sys.hw.oaid.enable");
                    if (!TextUtils.isEmpty(optString8) && !"none".equals(optString8)) {
                        this.c.c(Integer.parseInt(optString8));
                    }
                } catch (Throwable th8) {
                    b.a(th8);
                }
                try {
                    String optString9 = jSONObject.optString("sdk.gtc.dim.halfclosed.policy");
                    if (!TextUtils.isEmpty(optString9) && !"none".equals(optString9)) {
                        com.getui.gtc.dim.b.b.a().a(optString9);
                    }
                } catch (Throwable th9) {
                    b.a(th9);
                }
                try {
                    String optString10 = jSONObject.optString("sdk.gtc.dim.halfclosed.enable");
                    if (!TextUtils.isEmpty(optString10) && !"none".equals(optString10)) {
                        for (b.a aVar : com.getui.gtc.dim.b.b.d(optString10)) {
                            if ("all".equals(aVar.f4686a)) {
                                com.getui.gtc.dim.b.b.a().a("dim-2-2-0-1", aVar);
                            } else {
                                Iterator<String> it6 = c(aVar.f4686a).iterator();
                                while (it6.hasNext()) {
                                    com.getui.gtc.dim.b.b.a().a(it6.next(), aVar);
                                }
                            }
                        }
                    }
                } catch (Throwable th10) {
                    com.getui.gtc.dim.e.b.a(th10);
                }
                try {
                    String optString11 = jSONObject.optString("sdk.gtc.dim.sys.call.policy");
                    if (!TextUtils.isEmpty(optString11)) {
                        for (String str10 : optString11.split(",")) {
                            if (str10.contains(":")) {
                                String[] split10 = str10.split(":");
                                List<String> c7 = c(split10[0]);
                                int parseInt3 = Integer.parseInt(split10[1]);
                                Iterator<String> it7 = c7.iterator();
                                while (it7.hasNext()) {
                                    this.c.c(it7.next(), parseInt3);
                                }
                            } else {
                                this.c.c("dim-2-2-0-1", Integer.parseInt(str10));
                            }
                        }
                    }
                } catch (Throwable th11) {
                    com.getui.gtc.dim.e.b.a(th11);
                }
                try {
                    String optString12 = jSONObject.optString("sdk.gtc.dim.use.expired.enable");
                    if (!TextUtils.isEmpty(optString12)) {
                        for (String str11 : optString12.split(",")) {
                            if (str11.contains(":")) {
                                String[] split11 = str11.split(":");
                                List<String> c8 = c(split11[0]);
                                int parseInt4 = Integer.parseInt(split11[1]);
                                Iterator<String> it8 = c8.iterator();
                                while (it8.hasNext()) {
                                    a(it8.next(), parseInt4);
                                }
                            } else {
                                a("dim-2-2-0-1", Integer.parseInt(str11));
                            }
                        }
                    }
                } catch (Throwable th12) {
                    com.getui.gtc.dim.e.b.a(th12);
                }
                try {
                    String optString13 = jSONObject.optString("sdk.gtc.dim.skip.cache.enable");
                    if (!TextUtils.isEmpty(optString13)) {
                        for (String str12 : optString13.split(",")) {
                            if (str12.contains(":")) {
                                String[] split12 = str12.split(":");
                                List<String> c9 = c(split12[0]);
                                int parseInt5 = Integer.parseInt(split12[1]);
                                Iterator<String> it9 = c9.iterator();
                                while (it9.hasNext()) {
                                    b(it9.next(), parseInt5);
                                }
                            } else {
                                b("dim-2-2-0-1", Integer.parseInt(str12));
                            }
                        }
                    }
                } catch (Throwable th13) {
                    com.getui.gtc.dim.e.b.a(th13);
                }
                try {
                    String optString14 = jSONObject.optString("sdk.gtc.dim.sys.call.disallow");
                    if (!TextUtils.isEmpty(optString14) && !"*".equals(optString14)) {
                        for (String str13 : optString14.split(",")) {
                            if (str13.contains(":")) {
                                String[] split13 = str13.split(":");
                                Iterator<String> it10 = c(split13[0]).iterator();
                                while (it10.hasNext()) {
                                    this.c.c(it10.next(), split13[1]);
                                }
                            }
                        }
                    }
                } catch (Throwable th14) {
                    com.getui.gtc.dim.e.b.a(th14);
                }
                try {
                    String optString15 = jSONObject.optString("sdk.gtc.dim.sys.trace.enable");
                    if (!TextUtils.isEmpty(optString15) && !"none".equals(optString15)) {
                        this.c.b(Integer.parseInt(optString15));
                    }
                } catch (Throwable th15) {
                    com.getui.gtc.dim.e.b.a(th15);
                }
                try {
                    String optString16 = jSONObject.optString("sdk.gtc.dim.sys.trace.order");
                    if (!TextUtils.isEmpty(optString16)) {
                        for (String str14 : optString16.split(",")) {
                            if (str14.contains(":")) {
                                String[] split14 = str14.split(":");
                                Iterator<String> it11 = c(split14[0]).iterator();
                                while (it11.hasNext()) {
                                    this.c.d(it11.next(), split14[1]);
                                }
                            } else {
                                this.c.d("dim-2-2-0-1", str14);
                            }
                        }
                    }
                } catch (Throwable th16) {
                    com.getui.gtc.dim.e.b.a(th16);
                }
                try {
                    String optString17 = jSONObject.optString("sdk.gtc.dim.busi.enable");
                    if (!TextUtils.isEmpty(optString17) && !"none".equals(optString17)) {
                        this.c.a(Integer.parseInt(optString17));
                    }
                } catch (Throwable th17) {
                    com.getui.gtc.dim.e.b.a(th17);
                }
                try {
                    String optString18 = jSONObject.optString("sdk.gtc.dim.al.tech_policy");
                    if (!TextUtils.isEmpty(optString18)) {
                        for (String str15 : optString18.split(",")) {
                            String[] split15 = str15.trim().split("#");
                            if (split15.length >= 2) {
                                com.getui.gtc.dim.c.a.b.put(split15[0].trim().toLowerCase(), split15[1].trim());
                                com.getui.gtc.dim.e.b.a("dim sys permission map set: " + split15[0].trim() + "#" + split15[1].trim());
                            }
                        }
                    }
                } catch (Throwable th18) {
                    com.getui.gtc.dim.e.b.a(th18);
                }
                try {
                    String optString19 = jSONObject.optString("sdk.gtc.dim.complex.policy");
                    if (TextUtils.isEmpty(optString19) || optString19.equals("none")) {
                        return;
                    }
                    for (String str16 : optString19.split(",")) {
                        String[] split16 = str16.split("#");
                        List<String> c10 = c(split16[0]);
                        String[] split17 = split16[1].split(":");
                        StringBuilder sb = new StringBuilder();
                        for (String str17 : split17) {
                            Iterator<String> it12 = c(str17).iterator();
                            while (it12.hasNext()) {
                                sb.append(it12.next());
                                sb.append(",");
                            }
                        }
                        Iterator<String> it13 = c10.iterator();
                        while (it13.hasNext()) {
                            c(it13.next(), sb.toString());
                        }
                    }
                } catch (Throwable th19) {
                    com.getui.gtc.dim.e.b.a(th19);
                }
            } catch (Throwable th20) {
                com.getui.gtc.dim.e.b.a(th20);
            }
        } catch (Throwable th21) {
            com.getui.gtc.dim.e.b.b(th21);
        }
    }

    private boolean a(String str) {
        Boolean bool = this.f.get(str);
        if (bool == null) {
            bool = this.f.get("dim-2-2-0-1");
        }
        boolean b = b(str);
        boolean booleanValue = bool != null ? bool.booleanValue() : b;
        com.getui.gtc.dim.e.b.a("dim use expired enable check for " + str + ", dycValue = " + bool + ", localValue = " + b + ", use " + booleanValue);
        return booleanValue;
    }

    public final boolean a(String str, String str2, String str3) {
        char c;
        try {
            switch (str.hashCode()) {
                case 378146557:
                    if (str.equals("dim-2-3-10-1")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 378146558:
                    if (str.equals("dim-2-3-10-2")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 378147518:
                    if (str.equals("dim-2-3-11-1")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 378147519:
                    if (str.equals("dim-2-3-11-2")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 378148479:
                    if (str.equals("dim-2-3-12-1")) {
                        c = 30;
                        break;
                    }
                    c = 65535;
                    break;
                case 378149440:
                    if (str.equals("dim-2-3-13-1")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case 378149441:
                    if (str.equals("dim-2-3-13-2")) {
                        c = 26;
                        break;
                    }
                    c = 65535;
                    break;
                case 378150401:
                    if (str.equals("dim-2-3-14-1")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 378150402:
                    if (str.equals("dim-2-3-14-2")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 378151362:
                    if (str.equals("dim-2-3-15-1")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 378151363:
                    if (str.equals("dim-2-3-15-2")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case 378152323:
                    if (str.equals("dim-2-3-16-1")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case 378152324:
                    if (str.equals("dim-2-3-16-2")) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674766171:
                    if (str.equals("dim-2-3-1-1")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674766172:
                    if (str.equals("dim-2-3-1-2")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674767132:
                    if (str.equals("dim-2-3-2-1")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674767133:
                    if (str.equals("dim-2-3-2-2")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674768093:
                    if (str.equals("dim-2-3-3-1")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674768094:
                    if (str.equals("dim-2-3-3-2")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674769054:
                    if (str.equals("dim-2-3-4-1")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674769055:
                    if (str.equals("dim-2-3-4-2")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674770015:
                    if (str.equals("dim-2-3-5-1")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674770016:
                    if (str.equals("dim-2-3-5-2")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674770976:
                    if (str.equals("dim-2-3-6-1")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674770977:
                    if (str.equals("dim-2-3-6-2")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674771937:
                    if (str.equals("dim-2-3-7-1")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674771938:
                    if (str.equals("dim-2-3-7-2")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674772898:
                    if (str.equals("dim-2-3-8-1")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674772899:
                    if (str.equals("dim-2-3-8-2")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case 1674773859:
                    if (str.equals("dim-2-3-9-1")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1674773860:
                    if (str.equals("dim-2-3-9-2")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
        } catch (Throwable th) {
            com.getui.gtc.dim.e.b.b(th);
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case '\r':
            case 14:
                return this.c.a(str, Caller.valueOf(str2), Boolean.parseBoolean(str3));
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
                d dVar = this.b;
                Caller valueOf = Caller.valueOf(str2);
                long parseLong = Long.parseLong(str3);
                com.getui.gtc.dim.e.b.a("dim storage caller interval set: " + str + " : " + valueOf + " : " + parseLong);
                com.getui.gtc.dim.b.a a2 = com.getui.gtc.dim.b.a.a(str);
                if (a2 == null || parseLong < a2.c || parseLong > a2.d) {
                    return false;
                }
                dVar.f4689a.put(str + ":" + valueOf.name(), Long.valueOf(parseLong));
                d.a(str + ":" + valueOf.name(), Long.valueOf(parseLong));
                return true;
            case 30:
                return this.c.b(str, Caller.valueOf(str2), Boolean.parseBoolean(str3));
            default:
                return false;
        }
    }
}
