package com.xiaomi.push;

import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class fj extends Exception {

    /* renamed from: a, reason: collision with root package name */
    private fs f12207a;

    /* renamed from: a, reason: collision with other field name */
    private ft f491a;

    /* renamed from: a, reason: collision with other field name */
    private Throwable f492a;

    public fj() {
        this.f12207a = null;
        this.f491a = null;
        this.f492a = null;
    }

    public Throwable a() {
        return this.f492a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        fs fsVar;
        ft ftVar;
        String message = super.getMessage();
        return (message != null || (ftVar = this.f491a) == null) ? (message != null || (fsVar = this.f12207a) == null) ? message : fsVar.toString() : ftVar.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = new StringBuilder();
        String message = super.getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(": ");
        }
        ft ftVar = this.f491a;
        if (ftVar != null) {
            sb.append(ftVar);
        }
        fs fsVar = this.f12207a;
        if (fsVar != null) {
            sb.append(fsVar);
        }
        if (this.f492a != null) {
            sb.append("\n  -- caused by: ");
            sb.append(this.f492a);
        }
        return sb.toString();
    }

    public fj(fs fsVar) {
        this.f491a = null;
        this.f492a = null;
        this.f12207a = fsVar;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        if (this.f492a != null) {
            printStream.println("Nested Exception: ");
            this.f492a.printStackTrace(printStream);
        }
    }

    public fj(String str) {
        super(str);
        this.f12207a = null;
        this.f491a = null;
        this.f492a = null;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        if (this.f492a != null) {
            printWriter.println("Nested Exception: ");
            this.f492a.printStackTrace(printWriter);
        }
    }

    public fj(String str, Throwable th) {
        super(str);
        this.f12207a = null;
        this.f491a = null;
        this.f492a = th;
    }

    public fj(Throwable th) {
        this.f12207a = null;
        this.f491a = null;
        this.f492a = th;
    }
}
