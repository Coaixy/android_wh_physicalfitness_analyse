package com.kwad.library.b;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import com.kwad.library.b.a.b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.h;
import com.kwad.sdk.utils.y;
import dalvik.system.BaseDexClassLoader;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a extends h {
    private b aDb;
    private Resources aDc;

    public a(String str) {
        super(str);
    }

    private b a(File file, File file2) {
        com.kwad.library.b.a.a aVar = new com.kwad.library.b.a.a((BaseDexClassLoader) a.class.getClassLoader());
        String absolutePath = file2.getAbsolutePath();
        String absolutePath2 = this.aDZ.getAbsolutePath();
        com.kwad.library.solder.lib.c.b bVar = this.aEf;
        return new b(aVar, absolutePath, file, absolutePath2, bVar.aEU, bVar.aET);
    }

    private File d(File file) {
        File file2 = new File(file.getParentFile(), this.aDE.Em());
        y.aa(file2);
        return file2;
    }

    public final b DF() {
        return this.aDb;
    }

    public final Resources getResources() {
        return this.aDc;
    }

    @Override // com.kwad.library.solder.lib.h, com.kwad.library.solder.lib.g, com.kwad.library.solder.lib.a.a
    public final void l(Context context, String str) {
        super.l(context, str);
        File file = new File(str);
        try {
            File d = d(file);
            try {
                if (Build.VERSION.SDK_INT >= 34 && context != null && context.getApplicationInfo().targetSdkVersion >= 34) {
                    file.setReadOnly();
                    d.setReadOnly();
                }
            } catch (Throwable unused) {
            }
            this.aDb = a(d, file);
            try {
                this.aDc = com.kwad.library.b.b.b.a(context, context.getResources(), str);
                Objects.toString(this.aDb);
                Objects.toString(this.aDc);
            } catch (Exception e) {
                Log.getStackTraceString(e);
                throw new PluginError.LoadError(e, 4006);
            }
        } catch (IOException e2) {
            throw new PluginError.LoadError(e2, 4002);
        }
    }
}
