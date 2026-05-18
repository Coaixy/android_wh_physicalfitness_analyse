package cn.fly.commons.cc;

import android.database.ContentObserver;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class j extends ContentObserver implements s<j> {

    /* renamed from: a, reason: collision with root package name */
    private l f1223a;

    public j() {
        super(null);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        if (this.f1223a != null) {
            ArrayList<Object> arrayList = new ArrayList<>(1);
            arrayList.add(Boolean.valueOf(z));
            this.f1223a.a("onChange", arrayList);
        }
    }

    public void a(l lVar) {
        this.f1223a = lVar;
    }

    @Override // cn.fly.commons.cc.s
    public boolean a(j jVar, Class<j> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        Object obj;
        if (!"setHandler".equals(str) || objArr.length != 1 || (obj = objArr[0]) == null || !(obj instanceof l)) {
            return false;
        }
        jVar.a((l) obj);
        return true;
    }
}
