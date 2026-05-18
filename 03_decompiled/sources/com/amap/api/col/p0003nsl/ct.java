package com.amap.api.col.p0003nsl;

import android.content.Context;
import com.amap.api.col.p0003nsl.cs;
import com.amap.api.maps.MapsInitializer;
import com.autonavi.base.amap.api.mapcore.IAMapDelegate;
import com.autonavi.base.amap.mapcore.FileUtil;
import java.io.File;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class ct extends qd {

    /* renamed from: a, reason: collision with root package name */
    private Context f2516a;
    private IAMapDelegate b;
    private cs c;
    private String d;
    private String e;
    private String g;
    private a h;
    private int i;

    public interface a {
        void a(byte[] bArr, int i);

        void b(byte[] bArr, int i);
    }

    public ct(Context context, a aVar, int i, String str) {
        this.d = null;
        this.e = null;
        this.g = null;
        this.f2516a = context;
        this.h = aVar;
        this.i = i;
        if (this.c == null) {
            this.c = new cs(context, "", i != 0);
        }
        this.c.b(str);
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(str == null ? "" : str);
        sb.append(".amapstyle");
        this.d = sb.toString();
        this.e = context.getCacheDir().getPath();
    }

    private byte[] b(String str) {
        if (str == null || this.e == null) {
            return null;
        }
        return FileUtil.readFileContents(this.e + File.separator + str);
    }

    private String c(String str) {
        if (str == null) {
            return null;
        }
        Object b = du.b(this.f2516a, "amap_style_config", "lastModified".concat(str), "");
        if (!(b instanceof String) || b == "") {
            return null;
        }
        return (String) b;
    }

    public final void a(String str) {
        cs csVar = this.c;
        if (csVar != null) {
            csVar.c(str);
        }
        this.g = str;
    }

    @Override // com.amap.api.col.p0003nsl.qd
    public final void runTask() {
        byte[] bArr;
        JSONObject jSONObject;
        try {
            if (MapsInitializer.getNetWorkEnable()) {
                if (this.c != null) {
                    String str = this.g + this.d;
                    String c = c(str);
                    if (c != null) {
                        this.c.d(c);
                    }
                    byte[] b = b(str);
                    a aVar = this.h;
                    if (aVar != null && b != null) {
                        aVar.a(b, this.i);
                    }
                    cs.a d = this.c.d();
                    if (d != null && (bArr = d.f2515a) != null) {
                        try {
                            jSONObject = new JSONObject(new String(bArr));
                        } catch (JSONException unused) {
                            jSONObject = null;
                        }
                        if (jSONObject == null) {
                            if (this.h == null) {
                                IAMapDelegate iAMapDelegate = this.b;
                                if (iAMapDelegate != null) {
                                    iAMapDelegate.setCustomMapStyle(iAMapDelegate.getMapConfig().isCustomStyleEnable(), d.f2515a);
                                }
                            } else if (!Arrays.equals(d.f2515a, b)) {
                                this.h.b(d.f2515a, this.i);
                            }
                            a(str, d.f2515a);
                            a(str, d.c);
                        }
                    }
                }
                nv.a(this.f2516a, dy.a());
                IAMapDelegate iAMapDelegate2 = this.b;
                if (iAMapDelegate2 != null) {
                    iAMapDelegate2.setRunLowFrame(false);
                }
            }
        } catch (Throwable th) {
            nv.c(th, "CustomStyleTask", "download customStyle");
            th.printStackTrace();
        }
    }

    public final void b() {
        dw.a().a(this);
    }

    private void a(String str, byte[] bArr) {
        if (str == null || bArr == null || this.e == null) {
            return;
        }
        FileUtil.saveFileContents(this.e + File.separator + str, bArr);
    }

    private void a(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        du.a(this.f2516a, "amap_style_config", "lastModified".concat(str), str2);
    }

    public final void a() {
        this.f2516a = null;
        if (this.c != null) {
            this.c = null;
        }
    }

    public ct(Context context, IAMapDelegate iAMapDelegate) {
        this.d = null;
        this.e = null;
        this.g = null;
        this.i = 0;
        this.f2516a = context;
        this.b = iAMapDelegate;
        if (this.c == null) {
            this.c = new cs(context, "");
        }
    }
}
