package com.xiaomi.push;

import android.net.NetworkInfo;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class aw {

    /* renamed from: a, reason: collision with root package name */
    private final NetworkInfo f12062a;

    /* renamed from: a, reason: collision with other field name */
    private final ConcurrentHashMap<String, Object> f171a = new ConcurrentHashMap<>();

    public aw(NetworkInfo networkInfo) {
        this.f12062a = networkInfo;
    }

    public int a() {
        return ((Integer) a("getType")).intValue();
    }

    public int b() {
        return ((Integer) a("getSubtype")).intValue();
    }

    /* renamed from: a, reason: collision with other method in class */
    public NetworkInfo.DetailedState m235a() {
        return (NetworkInfo.DetailedState) a("getDetailedState");
    }

    /* renamed from: b, reason: collision with other method in class */
    public String m239b() {
        return (String) a("getSubtypeName");
    }

    /* renamed from: a, reason: collision with other method in class */
    public NetworkInfo.State m236a() {
        return (NetworkInfo.State) a("getState");
    }

    private <T> T a(String str) {
        char c;
        int type;
        Object typeName;
        if (!this.f171a.containsKey(str)) {
            synchronized (str) {
                try {
                    if (!this.f171a.contains(str)) {
                        switch (str.hashCode()) {
                            case -830707388:
                                if (str.equals("getSubtype")) {
                                    c = 2;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -75106384:
                                if (str.equals("getType")) {
                                    c = 0;
                                    break;
                                }
                                c = 65535;
                                break;
                            case -66906641:
                                if (str.equals("getSubtypeName")) {
                                    c = 3;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 599209215:
                                if (str.equals("isConnected")) {
                                    c = 4;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 711698955:
                                if (str.equals("getDetailedState")) {
                                    c = 6;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1401392731:
                                if (str.equals("getTypeName")) {
                                    c = 1;
                                    break;
                                }
                                c = 65535;
                                break;
                            case 1965583067:
                                if (str.equals("getState")) {
                                    c = 5;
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
                                type = this.f12062a.getType();
                                typeName = Integer.valueOf(type);
                                break;
                            case 1:
                                typeName = this.f12062a.getTypeName();
                                break;
                            case 2:
                                type = this.f12062a.getSubtype();
                                typeName = Integer.valueOf(type);
                                break;
                            case 3:
                                typeName = this.f12062a.getSubtypeName();
                                break;
                            case 4:
                                typeName = Boolean.valueOf(this.f12062a.isConnected());
                                break;
                            case 5:
                                typeName = this.f12062a.getState();
                                break;
                            case 6:
                                typeName = this.f12062a.getDetailedState();
                                break;
                            default:
                                typeName = null;
                                break;
                        }
                        if (typeName != null) {
                            this.f171a.put(str, typeName);
                        }
                    }
                } finally {
                }
            }
        }
        return (T) this.f171a.get(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m237a() {
        return (String) a("getTypeName");
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m238a() {
        return ((Boolean) a("isConnected")).booleanValue();
    }
}
