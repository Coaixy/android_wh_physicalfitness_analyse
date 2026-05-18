package com.hihonor.hianalytics.hnha;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.ExoPlayer;
import com.hihonor.hianalytics.hnha.e0;
import com.hihonor.hianalytics.hnha.z;
import com.hihonor.hianalytics.util.SystemUtils;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    private final a f5076a;
    private final String b;

    @NonNull
    private z c;
    private long d = 0;
    private s3 e = null;

    public interface a {
        @NonNull
        z a();
    }

    public e0(@NonNull a aVar) {
        this.f5076a = aVar;
        this.c = aVar.a();
        this.b = this.c.a() + "-AutoClose";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        a(this.d);
    }

    public synchronized SQLiteDatabase a(boolean z) {
        try {
            a();
        } catch (Throwable th) {
            throw th;
        }
        return z ? this.c.getWritableDatabase() : this.c.getReadableDatabase();
    }

    public synchronized void b() {
        a();
        long i = g.i();
        if (i > 0) {
            this.d = com.hihonor.hianalytics.util.r.a(true);
            s3 s3Var = new s3(new Runnable() { // from class: wn1
                @Override // java.lang.Runnable
                public final void run() {
                    e0.this.c();
                }
            });
            this.e = s3Var;
            t3.a(s3Var, i);
        }
    }

    private void a() {
        s3 s3Var = this.e;
        if (s3Var != null) {
            t3.a(s3Var);
            this.e = null;
            this.d = 0L;
        }
    }

    private synchronized void a(long j) {
        if (j != this.d) {
            j2.g(this.b, "handleAutoCloseTask changeTaskId=" + j + ",nowId=" + this.d);
            return;
        }
        long a2 = com.hihonor.hianalytics.util.r.a(true) - j;
        final z zVar = this.c;
        try {
            zVar.close();
            j2.c(this.b, "handleAutoCloseTask taskId=" + j + ",interval=" + a2 + " close success");
        } catch (Throwable th) {
            this.c = this.f5076a.a();
            j2.c(this.b, "handleAutoCloseTask taskId=" + j + ",interval=" + a2 + " close failE=" + SystemUtils.getDesensitizedException(th));
            Objects.requireNonNull(zVar);
            t3.a(new s3(new Runnable() { // from class: vn1
                @Override // java.lang.Runnable
                public final void run() {
                    z.this.close();
                }
            }), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        }
    }
}
