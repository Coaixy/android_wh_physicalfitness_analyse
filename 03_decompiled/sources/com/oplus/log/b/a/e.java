package com.oplus.log.b.a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.log.d.f;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private com.oplus.log.f.d f7126a;

    public e(com.oplus.log.f.d dVar) {
        this.f7126a = dVar;
    }

    public final void a(Context context) {
        HashMap hashMap = new HashMap();
        hashMap.put(ExifInterface.TAG_MODEL, Build.PRODUCT);
        hashMap.put("BrandOS_version", f.a());
        hashMap.put("SDK_version", Build.VERSION.RELEASE);
        hashMap.put("ROM_version", Build.DISPLAY);
        hashMap.put("RAMSize", String.valueOf(com.oplus.log.d.e.a().get("MemTotal:")));
        hashMap.put("InternalFreeSpace", String.valueOf(com.oplus.log.d.c.a(Environment.getDataDirectory()) / 1024));
        hashMap.put("App_version", com.oplus.log.d.b.c(context));
        hashMap.put("App_versioncode", String.valueOf(com.oplus.log.d.b.d(context)));
        if (this.f7126a != null) {
            this.f7126a.a(new com.oplus.log.b.b("BASE_INFO", "record_base_info", (byte) 4, null, hashMap));
        }
    }
}
