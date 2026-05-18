package com.huawei.hms.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class fk extends ff {
    private static final String I = "HiAdLog";
    private static final int V = 60;
    private final Executor B = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new com.huawei.openalliance.ad.utils.j("FileLog"));
    private final fm Z;

    public fk(fm fmVar) {
        this.Z = fmVar;
    }

    @Override // com.huawei.hms.ads.fm
    public fm Code(final String str, final String str2) {
        this.B.execute(new Runnable() { // from class: com.huawei.hms.ads.fk.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    fk.this.Z.Code(str, str2);
                } catch (Throwable th) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("init err: ");
                    sb.append(th.getClass().getSimpleName());
                }
            }
        });
        fm fmVar = this.Code;
        if (fmVar != null) {
            fmVar.Code(str, str2);
        }
        return this;
    }

    @Override // com.huawei.hms.ads.fm
    public void Code(final fo foVar, final int i, final String str) {
        this.B.execute(new Runnable() { // from class: com.huawei.hms.ads.fk.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    fk.this.Z.Code(foVar, i, str);
                } catch (Throwable th) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("log err: ");
                    sb.append(th.getClass().getSimpleName());
                }
            }
        });
        fm fmVar = this.Code;
        if (fmVar != null) {
            fmVar.Code(foVar, i, str);
        }
    }
}
