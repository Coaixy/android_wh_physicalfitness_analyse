package com.baidu.oauth.sdkbqt.a;

import com.tianmu.http.constant.HttpConstant;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public static final int f3656a = 1;
    public static final int b = 2;
    public static final int c = 3;
    private static final String d = "aHR0cHM6Ly9wYXNzcG9ydC5iYWlkdS5jb20=";
    private static final String e = "aHR0cHM6Ly93YXBwYXNzLmJhaWR1LmNvbQ==";
    private static final String f = "aHR0cHM6Ly9vcGVuYXBpLmJhaWR1LmNvbQ==";
    private static final String g = "aHR0cHM6Ly9jcTAxLXBhc3Nwb3J0LW1pczAwLmNxMDEuYmFpZHUuY29tOjg1ODM=";
    private static final String h = "aHR0cHM6Ly9jcTAxLXBhc3Nwb3J0LW1pczAwLmNxMDEuYmFpZHUuY29tOjg1ODM=";
    private static final String i = "aHR0cHM6Ly9uc2NsaWNrLmJhaWR1LmNvbS92LmdpZg==";
    private static final String j = "aHR0cHM6Ly93d3cuYmFpZHUuY29t";
    private static int k = 1;

    public static String a(String str) {
        int i2 = k;
        String str2 = f;
        if (i2 != 1 && (i2 == 2 || i2 == 3)) {
            str2 = "aHR0cHM6Ly9jcTAxLXBhc3Nwb3J0LW1pczAwLmNxMDEuYmFpZHUuY29tOjg1ODM=";
        }
        return b(str2) + b(str);
    }

    public static String b() {
        return b(e);
    }

    public static String c() {
        return b(i);
    }

    public static ArrayList<String> d() {
        ArrayList<String> arrayList = new ArrayList<>(3);
        arrayList.add(b(d).replace(HttpConstant.HTTPS, ""));
        arrayList.add(b(e).replace(HttpConstant.HTTPS, ""));
        arrayList.add(b(i).replace(HttpConstant.HTTPS, ""));
        return arrayList;
    }

    public static ArrayList<String> e() {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(b(d).replace(HttpConstant.HTTPS, ""));
        arrayList.add(b(e).replace(HttpConstant.HTTPS, ""));
        return arrayList;
    }

    public static ArrayList<String> f() {
        ArrayList<String> arrayList = new ArrayList<>(3);
        arrayList.add(b("YmFpZHUuY29t"));
        arrayList.add(b("aGFvMTIzLmNvbQ=="));
        arrayList.add(b("bnVvbWkuY29t"));
        arrayList.add(b("YmFpZnViYW8uY29t"));
        return arrayList;
    }

    public static String g() {
        return b(j);
    }

    private static String b(String str) {
        return h.b(str);
    }

    public static String a() {
        return b(d);
    }

    public static void a(int i2) {
        k = i2;
    }
}
