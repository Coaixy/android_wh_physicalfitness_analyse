package com.miui.zeus.mimo.sdk.view.guide;

import androidx.annotation.IntRange;
import com.google.common.base.Ascii;
import com.miui.zeus.mimo.sdk.h8;
import com.miui.zeus.mimo.sdk.i8;
import com.miui.zeus.mimo.sdk.j8;
import ijiami_1011.s.s.s;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class GuideBuilder {
    public a c;
    public boolean d;
    public List<i8> b = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public j8 f6971a = new j8();

    public enum SlideState {
        UP,
        DOWN
    }

    public interface a {
        void a();

        void b();
    }

    public GuideBuilder a(@IntRange(from = 0, to = 255) int i) {
        if (this.d) {
            throw new GuideBuildException(s.d(new byte[]{116, 14, 68, 87, 87, 1, Ascii.CAN, 69, 81, 66, 82, 7, 65, 7, 82, Ascii.FS, Ascii.SYN, Ascii.ETB, 4, 7, 71, 89, 91, 2, Ascii.NAK, 3, Ascii.SYN, 92, 83, Ascii.DC2, 65, 10, 92, 85, Ascii.EM}, "5b626e"));
        }
        if (i < 0 || i > 255) {
            i = 0;
        }
        this.f6971a.h = i;
        return this;
    }

    public GuideBuilder b(int i) {
        if (this.d) {
            throw new GuideBuildException(s.d(new byte[]{121, 94, Ascii.DC4, 92, 81, 93, Ascii.CAN, 69, 81, 66, 82, 7, 76, 87, 2, Ascii.ETB, 16, 75, 4, 7, 71, 89, 91, 2, Ascii.CAN, 83, 70, 87, 85, 78, 65, 10, 92, 85, Ascii.EM}, "82f909"));
        }
        if (i < 0) {
            this.f6971a.b = 0;
        }
        this.f6971a.b = i;
        return this;
    }

    public h8 a() {
        h8 h8Var = new h8();
        h8Var.c = (i8[]) this.b.toArray(new i8[this.b.size()]);
        h8Var.f6733a = this.f6971a;
        h8Var.d = this.c;
        this.b = null;
        this.f6971a = null;
        this.c = null;
        this.d = true;
        return h8Var;
    }
}
