package com.getui.gtc.f;

import android.text.TextUtils;
import android.util.Base64;
import com.getui.gtc.api.OnDycEnableChangedListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.Typography;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {
    private static final b c = new b();

    /* renamed from: a, reason: collision with root package name */
    public final List<OnDycEnableChangedListener> f4740a = new ArrayList();
    public final AtomicBoolean b = new AtomicBoolean(false);

    private b() {
    }

    public static b a() {
        return c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Map<String, Boolean> b(Map<String, String> map) {
        HashMap hashMap;
        String str;
        String[] strArr;
        int i;
        int i2;
        HashMap hashMap2;
        String str2 = ":";
        HashMap hashMap3 = new HashMap();
        try {
            String str3 = map.get("sdk.gtc.dim.sys.call.enable");
            if (!TextUtils.isEmpty(str3)) {
                String[] split = str3.split(",");
                int length = split.length;
                char c2 = 0;
                int i3 = 0;
                while (i3 < length) {
                    String str4 = split[i3];
                    if (str4.contains(str2)) {
                        String[] split2 = str4.split(str2);
                        String str5 = split2[c2];
                        ArrayList arrayList = new ArrayList();
                        char c3 = 2;
                        String encodeToString = Base64.encodeToString(str5.getBytes(), 2);
                        switch (encodeToString.hashCode()) {
                            case -2095750756:
                                if (encodeToString.equals("Y2VsbF9pbmZvX25ldw==")) {
                                    c3 = '(';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -2048226647:
                                if (encodeToString.equals("bmV0d29yaw==")) {
                                    c3 = 26;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1779042063:
                                if (encodeToString.equals("b2FpZF9ob25vcg==")) {
                                    c3 = 17;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1767879989:
                                if (encodeToString.equals("bWFudWZhY3R1cmVy")) {
                                    c3 = 23;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1762514687:
                                if (encodeToString.equals("b2FpZA==")) {
                                    c3 = 16;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1659575288:
                                if (encodeToString.equals("d2lmaV9pbmZvX2d0")) {
                                    c3 = '%';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1559644363:
                                if (encodeToString.equals("Z2V0dWlfZGV2aWNlX2lk")) {
                                    c3 = '.';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1464199328:
                                if (encodeToString.equals("aWNjaWRfbWFpbg==")) {
                                    c3 = '\t';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1400038172:
                                if (encodeToString.equals("bWFjX3dsYW4w")) {
                                    c3 = '\r';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1337142239:
                                if (encodeToString.equals("aW1laQ==")) {
                                    c3 = c2;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1337139108:
                                if (encodeToString.equals("aW1laTE=")) {
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1337138984:
                                if (encodeToString.equals("aW1laTI=")) {
                                    c3 = 3;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1324212945:
                                if (encodeToString.equals("aW1zaQ==")) {
                                    c3 = 4;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1324209814:
                                if (encodeToString.equals("aW1zaTE=")) {
                                    c3 = 6;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1324209690:
                                if (encodeToString.equals("aW1zaTI=")) {
                                    c3 = 7;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1218674678:
                                if (encodeToString.equals("YWR2ZXJ0aXNpbmdfaWQ=")) {
                                    c3 = 19;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1217318981:
                                if (encodeToString.equals("d2lmaV9zY2FuX2xpc3Q=")) {
                                    c3 = '#';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1033769178:
                                if (encodeToString.equals("c2VyaWFsX251bWJlcg==")) {
                                    c3 = 15;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -997367387:
                                if (encodeToString.equals("bG9jYXRpb25fZ3Bz")) {
                                    c3 = 30;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -814408606:
                                if (encodeToString.equals("d2lmaV9pbmZv")) {
                                    c3 = '\"';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -811004243:
                                if (encodeToString.equals("d2lmaV9tYWM=")) {
                                    c3 = Typography.dollar;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -508737516:
                                if (encodeToString.equals("aWNjaWQ=")) {
                                    c3 = '\b';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -508737457:
                                if (encodeToString.equals("aWNjaWQx")) {
                                    c3 = '\n';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -508737456:
                                if (encodeToString.equals("aWNjaWQy")) {
                                    c3 = 11;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -367876355:
                                if (encodeToString.equals("bG9jYXRpb25fbmV0d29yaw==")) {
                                    c3 = 31;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -17088614:
                                if (encodeToString.equals("aXB2NA==")) {
                                    c3 = 28;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -17052096:
                                if (encodeToString.equals("aXB2Ng==")) {
                                    c3 = 29;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 2976371:
                                if (encodeToString.equals("aXA=")) {
                                    c3 = 27;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 3001790:
                                if (encodeToString.equals("c3lz")) {
                                    c3 = 24;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 3005401:
                                if (encodeToString.equals("bWFj")) {
                                    c3 = '\f';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 3055941:
                                if (encodeToString.equals("cm9t")) {
                                    c3 = 22;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 79802473:
                                if (encodeToString.equals("YXBwX2xpc3RfYnlfbG9jYWxfZGlycw==")) {
                                    c3 = '+';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 142694456:
                                if (encodeToString.equals("YXBwX2xpc3RfYnlfY29tcGxleF9wb2xpY3k=")) {
                                    c3 = '-';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 193136789:
                                if (encodeToString.equals("Y2VsbA==")) {
                                    c3 = Typography.amp;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 261839736:
                                if (encodeToString.equals("Y2VsbF9pbmZv")) {
                                    c3 = '\'';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 308427546:
                                if (encodeToString.equals("Y2Fycmllcg==")) {
                                    c3 = 25;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 372428747:
                                if (encodeToString.equals("bG9jYXRpb25fZ3BzX2d0")) {
                                    c3 = '!';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 633576810:
                                if (encodeToString.equals("bW9kZWw=")) {
                                    c3 = 21;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1148798111:
                                if (encodeToString.equals("bWFjX2FsbA==")) {
                                    c3 = 14;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1196833449:
                                if (encodeToString.equals("bG9jYXRpb25fbmV0d29ya19ndA==")) {
                                    c3 = ' ';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1321129970:
                                if (encodeToString.equals("YXBwX2xpc3RfYnlfcXVlcnlfaW50ZW50")) {
                                    c3 = ')';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1396586978:
                                if (encodeToString.equals("YXBwX2xpc3RfYnlfcG1fbGlzdA==")) {
                                    c3 = ',';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1444607276:
                                if (encodeToString.equals("YXBwX2xpc3RfYnlfaW5zdGFsbGVkX3BhY2thZ2U=")) {
                                    c3 = '*';
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1550084458:
                                if (encodeToString.equals("YnJhbmQ=")) {
                                    c3 = 20;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1550874440:
                                if (encodeToString.equals("aW1laV9tYWlu")) {
                                    c3 = 1;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1846142911:
                                if (encodeToString.equals("YW5kcm9pZF9pZA==")) {
                                    c3 = 18;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 2016315734:
                                if (encodeToString.equals("aW1zaV9tYWlu")) {
                                    c3 = 5;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            default:
                                c3 = 65535;
                                break;
                        }
                        str = str2;
                        String str6 = "dim-2-1-6-4";
                        strArr = split;
                        i = length;
                        i2 = i3;
                        HashMap hashMap4 = hashMap3;
                        switch (c3) {
                            case 0:
                                arrayList.add("dim-2-1-1-1");
                                arrayList.add("dim-2-1-1-3");
                                arrayList.add("dim-2-1-1-4");
                                break;
                            case 1:
                                arrayList.add("dim-2-1-1-1");
                                break;
                            case 2:
                                arrayList.add("dim-2-1-1-3");
                                break;
                            case 3:
                                arrayList.add("dim-2-1-1-4");
                                break;
                            case 4:
                                arrayList.add("dim-2-1-2-1");
                                arrayList.add("dim-2-1-2-3");
                                arrayList.add("dim-2-1-2-4");
                                break;
                            case 5:
                                arrayList.add("dim-2-1-2-1");
                                break;
                            case 6:
                                arrayList.add("dim-2-1-2-3");
                                break;
                            case 7:
                                arrayList.add("dim-2-1-2-4");
                                break;
                            case '\b':
                                arrayList.add("dim-2-1-6-1");
                                arrayList.add("dim-2-1-6-3");
                                arrayList.add(str6);
                                break;
                            case '\t':
                                arrayList.add("dim-2-1-6-1");
                                break;
                            case '\n':
                                arrayList.add("dim-2-1-6-3");
                                break;
                            case 11:
                                arrayList.add(str6);
                                break;
                            case '\f':
                                arrayList.add("dim-2-1-3-1");
                                arrayList.add("dim-2-1-3-2");
                                break;
                            case '\r':
                                arrayList.add("dim-2-1-3-1");
                                break;
                            case 14:
                                arrayList.add("dim-2-1-3-2");
                                break;
                            case 15:
                                str6 = "dim-2-1-4-1";
                                arrayList.add(str6);
                                break;
                            case 16:
                                str6 = "dim-2-1-5-1";
                                arrayList.add(str6);
                                break;
                            case 17:
                                str6 = "dim-2-1-5-2";
                                arrayList.add(str6);
                                break;
                            case 18:
                                str6 = "dim-2-1-7-1";
                                arrayList.add(str6);
                                break;
                            case 19:
                                str6 = "dim-2-1-8-1";
                                arrayList.add(str6);
                                break;
                            case 20:
                                str6 = "dim-2-1-9-1";
                                arrayList.add(str6);
                                break;
                            case 21:
                                str6 = "dim-2-1-10-1";
                                arrayList.add(str6);
                                break;
                            case 22:
                                str6 = "dim-2-1-11-1";
                                arrayList.add(str6);
                                break;
                            case 23:
                                str6 = "dim-2-1-12-1";
                                arrayList.add(str6);
                                break;
                            case 24:
                                str6 = "dim-2-1-13-1";
                                arrayList.add(str6);
                                break;
                            case 25:
                                str6 = "dim-2-1-14-1";
                                arrayList.add(str6);
                                break;
                            case 26:
                                str6 = "dim-2-1-15-1";
                                arrayList.add(str6);
                                break;
                            case 27:
                                arrayList.add("dim-2-1-16-1");
                                arrayList.add("dim-2-1-16-2");
                                break;
                            case 28:
                                arrayList.add("dim-2-1-16-1");
                                break;
                            case 29:
                                arrayList.add("dim-2-1-16-2");
                                break;
                            case 30:
                                str6 = "dim-2-1-17-1";
                                arrayList.add(str6);
                                break;
                            case 31:
                                str6 = "dim-2-1-17-2";
                                arrayList.add(str6);
                                break;
                            case ' ':
                                str6 = "dim-2-1-17-4";
                                arrayList.add(str6);
                                break;
                            case '!':
                                str6 = "dim-2-1-17-3";
                                arrayList.add(str6);
                                break;
                            case '\"':
                                str6 = "dim-2-1-18-1";
                                arrayList.add(str6);
                                break;
                            case '#':
                                str6 = "dim-2-1-18-2";
                                arrayList.add(str6);
                                break;
                            case '$':
                                str6 = "dim-2-1-18-3";
                                arrayList.add(str6);
                                break;
                            case '%':
                                str6 = "dim-2-1-18-4";
                                arrayList.add(str6);
                                break;
                            case '&':
                                arrayList.add("dim-2-1-19-1");
                                arrayList.add("dim-2-1-19-2");
                                break;
                            case '\'':
                                arrayList.add("dim-2-1-19-1");
                                break;
                            case '(':
                                arrayList.add("dim-2-1-19-2");
                                break;
                            case ')':
                                str6 = "dim-2-1-21-1";
                                arrayList.add(str6);
                                break;
                            case '*':
                                str6 = "dim-2-1-21-2";
                                arrayList.add(str6);
                                break;
                            case '+':
                                str6 = "dim-2-1-21-3";
                                arrayList.add(str6);
                                break;
                            case ',':
                                str6 = "dim-2-1-21-5";
                                arrayList.add(str6);
                                break;
                            case '-':
                                str6 = "dim-2-1-21-4";
                                arrayList.add(str6);
                                break;
                            case '.':
                                str6 = "dim-2-1-22-1";
                                arrayList.add(str6);
                                break;
                        }
                        try {
                            int parseInt = Integer.parseInt(split2[1]);
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                hashMap = hashMap4;
                                try {
                                    hashMap.put((String) it.next(), Boolean.valueOf(parseInt != 0));
                                    hashMap4 = hashMap;
                                } catch (Throwable th) {
                                    th = th;
                                    com.getui.gtc.i.c.a.b(th);
                                    return hashMap;
                                }
                            }
                            hashMap2 = hashMap4;
                        } catch (Throwable th2) {
                            th = th2;
                            hashMap = hashMap4;
                        }
                    } else {
                        str = str2;
                        strArr = split;
                        i = length;
                        i2 = i3;
                        hashMap2 = hashMap3;
                        hashMap2.put("dim-2-2-0-1", Boolean.valueOf(Integer.parseInt(str4) != 0));
                    }
                    hashMap3 = hashMap2;
                    split = strArr;
                    length = i;
                    c2 = 0;
                    i3 = i2 + 1;
                    str2 = str;
                }
            }
            return hashMap3;
        } catch (Throwable th3) {
            th = th3;
            hashMap = hashMap3;
        }
    }

    public static String a(Map<String, Boolean> map) {
        StringBuilder sb = new StringBuilder();
        String[] strArr = {"dim-2-1-21-5", "dim-2-1-21-3", "dim-2-1-21-1", "dim-2-1-21-2"};
        for (int i = 0; i < 4; i++) {
            Boolean bool = map.get(strArr[i]);
            sb.append((bool == null || !bool.booleanValue()) ? "0" : "1");
        }
        return sb.toString();
    }

    public final void a(OnDycEnableChangedListener onDycEnableChangedListener) {
        if (this.b.get() || onDycEnableChangedListener == null) {
            return;
        }
        synchronized (this.f4740a) {
            this.f4740a.add(onDycEnableChangedListener);
        }
    }
}
