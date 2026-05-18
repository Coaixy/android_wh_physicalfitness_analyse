package cn.fly.commons.cc;

import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public a f1224a;

    public interface a {
        Object a(String str, ArrayList<Object> arrayList);
    }

    public l(a aVar) {
        this.f1224a = aVar;
    }

    public Object a(String str, ArrayList<Object> arrayList) {
        a aVar = this.f1224a;
        if (aVar == null) {
            return null;
        }
        return aVar.a(str, arrayList);
    }
}
