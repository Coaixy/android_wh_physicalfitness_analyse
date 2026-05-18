package com.getui.gtc.i.d;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.getui.gtc.a.a.e;
import com.getui.gtc.a.a.f;
import com.getui.gtc.api.OnDycEnableChangedListener;
import com.getui.gtc.base.GtcProvider;
import com.getui.gtc.base.util.CommonUtil;
import com.getui.gtc.base.util.ScheduleQueue;
import com.getui.gtc.dim.AllowSysCall;
import com.getui.gtc.dim.DimManager;
import com.getui.gtc.f.c;
import com.igexin.push.g.s;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f4768a;

    public static class a extends f {
        public a(e eVar) {
            this.e = eVar;
        }

        @Override // com.getui.gtc.a.a.f
        public final void a() {
            e eVar = this.e;
            if (eVar != null) {
                try {
                    eVar.a(null);
                } catch (Throwable th) {
                    com.getui.gtc.i.c.a.c(th);
                }
            }
        }

        @Override // com.getui.gtc.a.a.f
        public final void a(int i) {
            e eVar = this.e;
            if (eVar != null) {
                try {
                    eVar.a(null);
                } catch (Throwable th) {
                    com.getui.gtc.i.c.a.c(th);
                }
            }
        }

        @Override // com.getui.gtc.a.a.f
        public final void a(Map<String, List<String>> map, byte[] bArr) {
            try {
                if (this.e != null) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("header", map);
                    hashMap.put("data", new String(bArr, s.b));
                    this.e.a(hashMap);
                }
            } catch (Throwable th) {
                com.getui.gtc.i.c.a.c(th);
            }
        }
    }

    /* renamed from: com.getui.gtc.i.d.b$b, reason: collision with other inner class name */
    public static class C0409b {

        /* renamed from: a, reason: collision with root package name */
        private static final b f4772a = new b(0);
    }

    private b() {
        this.f4768a = new AtomicBoolean(false);
        final Map<String, String> a2 = c.a(com.heytap.mcssdk.constant.a.g, new com.getui.gtc.f.e() { // from class: com.getui.gtc.i.d.b.1
            @Override // com.getui.gtc.f.e
            public final void a(String str) {
            }

            @Override // com.getui.gtc.f.e
            public final void a(Map<String, String> map, Map<String, String> map2) {
                OnDycEnableChangedListener[] onDycEnableChangedListenerArr;
                String str;
                Boolean bool;
                char c;
                AllowSysCall allowSysCall;
                b.this.a(map2);
                com.getui.gtc.f.b a3 = com.getui.gtc.f.b.a();
                if (map2 != null) {
                    if (a3.b.compareAndSet(false, true)) {
                        try {
                            synchronized (a3.b) {
                                onDycEnableChangedListenerArr = (OnDycEnableChangedListener[]) a3.f4740a.toArray(new OnDycEnableChangedListener[0]);
                                a3.f4740a.clear();
                            }
                            com.getui.gtc.i.c.a.a("dycEnable changed start check");
                            HashMap hashMap = new HashMap();
                            String[] strArr = {"dim-2-1-1-1", "dim-2-1-1-3", "dim-2-1-1-4", "dim-2-1-2-1", "dim-2-1-2-3", "dim-2-1-2-4", "dim-2-1-3-1", "dim-2-1-3-2", "dim-2-1-4-1", "dim-2-1-5-1", "dim-2-1-5-2", "dim-2-1-6-1", "dim-2-1-6-3", "dim-2-1-6-4", "dim-2-1-7-1", "dim-2-1-8-1", "dim-2-1-9-1", "dim-2-1-10-1", "dim-2-1-11-1", "dim-2-1-12-1", "dim-2-1-13-1", "dim-2-1-14-1", "dim-2-1-15-1", "dim-2-1-16-1", "dim-2-1-16-2", "dim-2-1-17-1", "dim-2-1-17-2", "dim-2-1-17-3", "dim-2-1-17-4", "dim-2-1-18-1", "dim-2-1-18-2", "dim-2-1-18-3", "dim-2-1-18-4", "dim-2-1-19-1", "dim-2-1-19-2", "dim-2-1-21-1", "dim-2-1-21-2", "dim-2-1-21-3", "dim-2-1-21-5"};
                            for (int i = 0; i < 39; i++) {
                                String str2 = strArr[i];
                                switch (str2.hashCode()) {
                                    case 320892099:
                                        if (str2.equals("dim-2-1-14-1")) {
                                            c = 30;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320894021:
                                        if (str2.equals("dim-2-1-16-1")) {
                                            c = 28;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320894022:
                                        if (str2.equals("dim-2-1-16-2")) {
                                            c = 29;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320894982:
                                        if (str2.equals("dim-2-1-17-1")) {
                                            c = 4;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320894983:
                                        if (str2.equals("dim-2-1-17-2")) {
                                            c = 5;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320894984:
                                        if (str2.equals("dim-2-1-17-3")) {
                                            c = 6;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320894985:
                                        if (str2.equals("dim-2-1-17-4")) {
                                            c = 7;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320895943:
                                        if (str2.equals("dim-2-1-18-1")) {
                                            c = '\b';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320895944:
                                        if (str2.equals("dim-2-1-18-2")) {
                                            c = '\n';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320895945:
                                        if (str2.equals("dim-2-1-18-3")) {
                                            c = '\t';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320895946:
                                        if (str2.equals("dim-2-1-18-4")) {
                                            c = 11;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320896904:
                                        if (str2.equals("dim-2-1-19-1")) {
                                            c = '\f';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320896905:
                                        if (str2.equals("dim-2-1-19-2")) {
                                            c = '\r';
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320919007:
                                        if (str2.equals("dim-2-1-21-1")) {
                                            c = 1;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320919008:
                                        if (str2.equals("dim-2-1-21-2")) {
                                            c = 0;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320919009:
                                        if (str2.equals("dim-2-1-21-3")) {
                                            c = 2;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 320919011:
                                        if (str2.equals("dim-2-1-21-5")) {
                                            c = 3;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672919129:
                                        if (str2.equals("dim-2-1-1-1")) {
                                            c = 14;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672919131:
                                        if (str2.equals("dim-2-1-1-3")) {
                                            c = 15;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672919132:
                                        if (str2.equals("dim-2-1-1-4")) {
                                            c = 16;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672920090:
                                        if (str2.equals("dim-2-1-2-1")) {
                                            c = 17;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672920092:
                                        if (str2.equals("dim-2-1-2-3")) {
                                            c = 18;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672920093:
                                        if (str2.equals("dim-2-1-2-4")) {
                                            c = 19;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672921051:
                                        if (str2.equals("dim-2-1-3-1")) {
                                            c = 25;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672921052:
                                        if (str2.equals("dim-2-1-3-2")) {
                                            c = 26;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672922012:
                                        if (str2.equals("dim-2-1-4-1")) {
                                            c = 23;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672923934:
                                        if (str2.equals("dim-2-1-6-1")) {
                                            c = 20;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672923936:
                                        if (str2.equals("dim-2-1-6-3")) {
                                            c = 21;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672923937:
                                        if (str2.equals("dim-2-1-6-4")) {
                                            c = 22;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672924895:
                                        if (str2.equals("dim-2-1-7-1")) {
                                            c = 27;
                                            break;
                                        }
                                        c = 65535;
                                        break;
                                    case 1672925856:
                                        if (str2.equals("dim-2-1-8-1")) {
                                            c = 24;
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
                                    case 30:
                                        allowSysCall = AllowSysCall.NOT_ALLOW;
                                        break;
                                    default:
                                        allowSysCall = AllowSysCall.ALL_ALLOW;
                                        break;
                                }
                                hashMap.put(str2, Boolean.valueOf(allowSysCall != AllowSysCall.NOT_ALLOW));
                            }
                            HashMap hashMap2 = new HashMap(hashMap);
                            if (map == null) {
                                com.getui.gtc.i.c.a.a("dycEnable this new user");
                            } else {
                                Map<String, Boolean> b = com.getui.gtc.f.b.b(map);
                                Boolean bool2 = b.get("dim-2-2-0-1");
                                for (int i2 = 0; i2 < 39; i2++) {
                                    String str3 = strArr[i2];
                                    Boolean bool3 = b.get(str3);
                                    if (bool3 != null) {
                                        hashMap2.put(str3, bool3);
                                    } else if (bool2 != null) {
                                        hashMap2.put(str3, bool2);
                                    }
                                }
                            }
                            HashMap hashMap3 = new HashMap(hashMap);
                            Map<String, Boolean> b2 = com.getui.gtc.f.b.b(map2);
                            Boolean bool4 = b2.get("dim-2-2-0-1");
                            for (int i3 = 0; i3 < 39; i3++) {
                                String str4 = strArr[i3];
                                Boolean bool5 = b2.get(str4);
                                if (bool5 != null) {
                                    hashMap3.put(str4, bool5);
                                } else if (bool4 != null) {
                                    hashMap3.put(str4, bool4);
                                }
                            }
                            HashMap hashMap4 = new HashMap();
                            for (int i4 = 0; i4 < 39; i4++) {
                                String str5 = strArr[i4];
                                Boolean bool6 = (Boolean) hashMap2.get(str5);
                                Boolean bool7 = (Boolean) hashMap3.get(str5);
                                if (bool6 != null && bool7 != null && !bool6.equals(bool7)) {
                                    hashMap4.put(str5, bool7);
                                }
                            }
                            String a4 = com.getui.gtc.f.b.a(hashMap2);
                            String a5 = com.getui.gtc.f.b.a(hashMap3);
                            if (!a4.equals(a5)) {
                                if (a5.contains("1")) {
                                    str = "dim-2-1-21-4";
                                    bool = Boolean.TRUE;
                                } else {
                                    str = "dim-2-1-21-4";
                                    bool = Boolean.FALSE;
                                }
                                hashMap4.put(str, bool);
                            }
                            if (hashMap4.isEmpty()) {
                                com.getui.gtc.i.c.a.a("dycEnable not changed");
                            } else {
                                com.getui.gtc.i.c.a.a("dycEnable changed listener size: " + onDycEnableChangedListenerArr.length + ", result: " + hashMap4);
                                for (OnDycEnableChangedListener onDycEnableChangedListener : onDycEnableChangedListenerArr) {
                                    onDycEnableChangedListener.onDycEnableChanged(hashMap4);
                                }
                            }
                        } catch (Throwable th) {
                            com.getui.gtc.i.c.a.c(th);
                        }
                    } else {
                        com.getui.gtc.i.c.a.a("dycEnable listener only once");
                    }
                }
                com.getui.gtc.i.c.b.a(map2);
            }
        });
        a(a2);
        ScheduleQueue.getInstance().addSchedule(new Runnable() { // from class: com.getui.gtc.i.d.b.2
            @Override // java.lang.Runnable
            public final void run() {
                com.getui.gtc.i.c.b.a((Map<String, String>) a2);
            }
        });
    }

    private void a() {
        if (this.f4768a.getAndSet(true) || a(GtcProvider.context())) {
            return;
        }
        a aVar = new a(new e() { // from class: com.getui.gtc.i.d.b.3
            @Override // com.getui.gtc.a.a.e
            public final void a(Object obj) throws Throwable {
                Map map;
                List<String> list;
                if (obj instanceof HashMap) {
                    HashMap hashMap = (HashMap) obj;
                    if (hashMap.size() <= 0 || (map = (Map) hashMap.get("header")) == null || map.size() <= 0 || (list = (List) map.get("Date")) == null) {
                        return;
                    }
                    for (String str : list) {
                        if (str.contains(":") && str.contains("GMT")) {
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy hh:mm:ss z", Locale.ENGLISH);
                            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                            Date parse = simpleDateFormat.parse(str);
                            long time = parse.getTime();
                            long currentTimeMillis = System.currentTimeMillis();
                            if (currentTimeMillis != time) {
                                long j = time - currentTimeMillis;
                                com.getui.gtc.i.c.a.a("serverDate:" + parse + ", localTimeByServerTimeDiff:" + j);
                                DimManager.getInstance().set("dim-2-2-4-1", "dim-2-2-4-1", String.valueOf(j));
                            }
                        }
                    }
                }
            }
        });
        aVar.f4627a = "https://sdk-open-phone.getui.com/";
        ScheduleQueue.getInstance().addSchedule(new com.getui.gtc.a.a.b(aVar));
    }

    public /* synthetic */ b(byte b) {
        this();
    }

    public final void a(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            DimManager.getInstance().set("dim-2-2-1-1", "dim-2-2-1-1", new JSONObject(map).toString());
            String str = map.get("sdk.gtc.dim.halfclosed.enable");
            if (TextUtils.isEmpty(str) || "none".equals(str)) {
                return;
            }
            a();
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.b(th);
        }
    }

    private static boolean a(Context context) {
        return CommonUtil.isAppForeground() && Settings.System.getInt(context.getContentResolver(), "auto_time", 1) == 1;
    }
}
