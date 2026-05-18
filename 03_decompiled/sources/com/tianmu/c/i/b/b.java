package com.tianmu.c.i.b;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.tianmu.TianmuSDK;
import com.tianmu.biz.utils.g;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private com.tianmu.c.i.a.c f10650a;
    private boolean b = false;

    public b(com.tianmu.c.i.a.c cVar) {
        this.f10650a = cVar;
    }

    private String b() {
        String str;
        File file;
        PackageInfo packageArchiveInfo;
        try {
            file = new File(a.a(this.f10650a.d(), TianmuSDK.getInstance().getContext()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (file.exists() && (packageArchiveInfo = TianmuSDK.getInstance().getContext().getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) != null && !TextUtils.isEmpty(packageArchiveInfo.packageName)) {
            str = packageArchiveInfo.packageName;
            if (this.f10650a != null && TextUtils.isEmpty(str)) {
                str = this.f10650a.a();
            }
            TextUtils.isEmpty(str);
            return str;
        }
        str = null;
        if (this.f10650a != null) {
            str = this.f10650a.a();
        }
        TextUtils.isEmpty(str);
        return str;
    }

    public void a() {
        if (this.b || this.f10650a == null) {
            return;
        }
        this.b = true;
        String b = b();
        com.tianmu.c.i.a.c cVar = this.f10650a;
        if (cVar != null) {
            cVar.b(b);
        }
        com.tianmu.c.i.a.c cVar2 = this.f10650a;
        if (cVar2 != null) {
            cVar2.m();
            g.a(this.f10650a.d(), false);
        }
    }

    public void a(String str) {
        if (this.f10650a.i() == 0) {
            this.f10650a.j();
        }
    }

    public void a(String str, long j) {
        d.a().a(new com.tianmu.c.i.a.d(this.f10650a, this, j));
    }
}
