package com.igexin.c.a.b;

import com.fasterxml.jackson.core.JsonPointer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class f extends com.igexin.c.a.d.f {
    protected static final int e = -2048;
    public String b;
    public d c;
    public Object d;

    private f(int i, d dVar) {
        this(i, null, dVar);
    }

    private static String a(String str) {
        String[] a2 = g.a(str);
        StringBuilder sb = new StringBuilder();
        if (!a2[0].equals("")) {
            sb.append(a2[0]);
            sb.append("://");
        }
        if (!a2[1].equals("")) {
            sb.append(a2[1]);
        }
        if (!a2[2].equals("")) {
            sb.append(':');
            sb.append(a2[2]);
        }
        if (!a2[3].equals("")) {
            sb.append(a2[3]);
            if (!a2[3].equals("/")) {
                sb.append(JsonPointer.SEPARATOR);
            }
        }
        if (!a2[4].equals("")) {
            sb.append(a2[4]);
        }
        if (!a2[5].equals("")) {
            sb.append('?');
            sb.append(a2[5]);
        }
        return sb.toString();
    }

    public f(int i, String str, d dVar) {
        super(i);
        if (str != null) {
            String[] a2 = g.a(str);
            StringBuilder sb = new StringBuilder();
            if (!a2[0].equals("")) {
                sb.append(a2[0]);
                sb.append("://");
            }
            if (!a2[1].equals("")) {
                sb.append(a2[1]);
            }
            if (!a2[2].equals("")) {
                sb.append(':');
                sb.append(a2[2]);
            }
            if (!a2[3].equals("")) {
                sb.append(a2[3]);
                if (!a2[3].equals("/")) {
                    sb.append(JsonPointer.SEPARATOR);
                }
            }
            if (!a2[4].equals("")) {
                sb.append(a2[4]);
            }
            if (!a2[5].equals("")) {
                sb.append('?');
                sb.append(a2[5]);
            }
            this.b = sb.toString();
        }
        this.c = dVar;
    }

    @Override // com.igexin.c.a.d.f, com.igexin.c.a.d.a.a
    public void a() {
        d dVar = this.c;
        if (dVar != null) {
            dVar.b();
        }
        super.a();
    }

    public f(String str, d dVar) {
        this(0, str, dVar);
    }

    private void a(f fVar) {
        super.a((com.igexin.c.a.d.f) fVar);
        this.b = fVar.b;
        this.c = fVar.c;
    }
}
