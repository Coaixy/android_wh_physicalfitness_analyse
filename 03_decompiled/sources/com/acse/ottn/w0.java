package com.acse.ottn;

import java.io.ObjectStreamException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class w0 {

    /* renamed from: a, reason: collision with root package name */
    public static w0 f2250a;

    public static w0 a() {
        if (f2250a == null) {
            synchronized (w0.class) {
                try {
                    if (f2250a == null) {
                        f2250a = new w0();
                    }
                } finally {
                }
            }
        }
        return f2250a;
    }

    public final Object b() throws ObjectStreamException {
        return f2250a;
    }
}
