package cn.fly.commons.cc;

import cn.fly.FlySDK;
import cn.fly.tools.utils.SharePrefrenceHelper;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final SharePrefrenceHelper f1221a;

    public f(String str, int i) {
        SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(FlySDK.getContext());
        this.f1221a = sharePrefrenceHelper;
        sharePrefrenceHelper.open(str, i);
    }

    public void a(String str, long j) {
        this.f1221a.putLong(str, Long.valueOf(j));
    }

    public long b(String str, long j) {
        return this.f1221a.getLong(str, j);
    }

    public void a(String str, int i) {
        this.f1221a.putInt(str, Integer.valueOf(i));
    }

    public int b(String str, int i) {
        return this.f1221a.getInt(str, i);
    }

    public void a(String str, boolean z) {
        this.f1221a.putBoolean(str, Boolean.valueOf(z));
    }

    public boolean b(String str, boolean z) {
        return this.f1221a.getBoolean(str, z);
    }

    public void a(String str, String str2) {
        if (str2 == null) {
            this.f1221a.remove(str);
        } else {
            this.f1221a.putString(str, str2);
        }
    }

    public String b(String str, String str2) {
        return this.f1221a.getString(str, str2);
    }

    public void a(String str, Object obj) {
        this.f1221a.put(str, obj);
    }

    public Object a(String str) {
        return this.f1221a.get(str);
    }

    public void a() {
        this.f1221a.clear();
    }
}
