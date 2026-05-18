package com.kwad.library.solder.lib.ext;

import android.os.Build;
import androidx.annotation.NonNull;
import java.util.concurrent.ExecutorService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private final String aEA;
    private final String aEB;
    private final boolean aEC;
    private final boolean aED;
    private final boolean aEE;
    private ExecutorService aEF;
    private String aEG;
    private byte[] aEH;
    private boolean aEI;
    private int aEJ;
    private final int aEh;
    private final String aEv;
    private final String aEw;
    private final String aEx;
    private final String aEy;
    private final String aEz;

    public static class a {
        private static final String aEK;
        private String aEB;
        private boolean aEE;
        private ExecutorService aEF;
        private String aEG;
        private byte[] aEH;
        private boolean aEI;
        private int aEL;
        private int aEh = 3;
        private String aEv = "sodler";
        private String aEw = "code-cache";
        private String aEx = "lib";
        private String aEy = "temp";
        private String aEA = aEK;
        private String aEz = ".tmp";
        private boolean aED = false;
        private boolean aEC = false;

        static {
            aEK = Eu() ? "base-1_apk" : "base-1.apk";
        }

        private static boolean Eu() {
            int i = Build.VERSION.SDK_INT;
            return i == 30 || i == 31 || i == 32;
        }

        public final c Ev() {
            return new c(this.aEC, this.aED, this.aEB, this.aEv, this.aEw, this.aEx, this.aEy, this.aEz, this.aEA, this.aEh, this.aEG, this.aEH, this.aEI, this.aEE, this.aEF, this.aEL, (byte) 0);
        }

        public final a a(ExecutorService executorService) {
            this.aEF = executorService;
            return this;
        }

        public final a bA(boolean z) {
            this.aEE = z;
            return this;
        }

        public final a bz(boolean z) {
            this.aEI = false;
            return this;
        }

        public final a cG(@NonNull String str) {
            this.aEv = str;
            return this;
        }

        public final a cY(int i) {
            if (i > 0) {
                this.aEh = i;
            }
            return this;
        }

        public final a cZ(int i) {
            this.aEL = i;
            return this;
        }
    }

    public /* synthetic */ c(boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, byte[] bArr, boolean z3, boolean z4, ExecutorService executorService, int i2, byte b) {
        this(z, z2, str, str2, str3, str4, str5, str6, str7, i, str8, bArr, z3, z4, executorService, i2);
    }

    public final int Ek() {
        return this.aEJ;
    }

    public final String El() {
        return this.aEv;
    }

    public final String Em() {
        return this.aEw;
    }

    public final String En() {
        return this.aEx;
    }

    public final String Eo() {
        return this.aEy;
    }

    public final String Ep() {
        return this.aEz;
    }

    public final String Eq() {
        return this.aEA;
    }

    public final boolean Er() {
        return this.aED;
    }

    public final boolean Es() {
        return this.aEE;
    }

    public final ExecutorService Et() {
        return this.aEF;
    }

    public final int getRetryCount() {
        return this.aEh;
    }

    private c(boolean z, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, byte[] bArr, boolean z3, boolean z4, ExecutorService executorService, int i2) {
        this.aEh = i;
        this.aEv = str2;
        this.aEw = str3;
        this.aEx = str4;
        this.aEy = str5;
        this.aEz = str6;
        this.aEA = str7;
        this.aEB = str;
        this.aEC = z;
        this.aED = z2;
        this.aEG = str8;
        this.aEH = bArr;
        this.aEI = z3;
        this.aEE = z4;
        this.aEF = executorService;
        this.aEJ = i2;
    }
}
