package com.life.humanaction.staisport.utils;

import android.opengl.Matrix;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0007J0\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004J8\u0010\u001a\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004J2\u0010\u001c\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004H\u0007J\u0016\u0010\u001d\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001fJ\u001e\u0010 \u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\u0002\u001a\u0004\b\f\u0010\r¨\u0006!"}, d2 = {"Lcom/life/humanaction/staisport/utils/MatrixUtils;", "", "()V", "TYPE_CENTERCROP", "", "TYPE_CENTERINSIDE", "TYPE_FITEND", "TYPE_FITSTART", "TYPE_FITXY", "originalMatrix", "", "getOriginalMatrix$annotations", "getOriginalMatrix", "()[F", "flip", "m", "x", "", "y", "getCenterInsideMatrix", "", "matrix", "imgWidth", "imgHeight", "viewWidth", "viewHeight", "getMatrix", "type", "getShowMatrix", "rotate", "angle", "", "scale", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class MatrixUtils {

    @NotNull
    public static final MatrixUtils INSTANCE = new MatrixUtils();
    private static final int TYPE_CENTERCROP = 1;
    private static final int TYPE_CENTERINSIDE = 2;
    private static final int TYPE_FITEND = 4;
    private static final int TYPE_FITSTART = 3;
    private static final int TYPE_FITXY = 0;

    private MatrixUtils() {
    }

    @JvmStatic
    @NotNull
    public static final float[] flip(@NotNull float[] m, boolean x, boolean y) {
        Intrinsics.checkNotNullParameter(m, "m");
        if (x || y) {
            Matrix.scaleM(m, 0, ((Float) (x ? -1 : Float.valueOf(1.0f))).floatValue(), ((Float) (y ? -1 : Float.valueOf(1.0f))).floatValue(), 1.0f);
        }
        return m;
    }

    @NotNull
    public static final float[] getOriginalMatrix() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    @JvmStatic
    public static /* synthetic */ void getOriginalMatrix$annotations() {
    }

    @JvmStatic
    public static final void getShowMatrix(@Nullable float[] matrix, int imgWidth, int imgHeight, int viewWidth, int viewHeight) {
        if (imgHeight <= 0 || imgWidth <= 0 || viewWidth <= 0 || viewHeight <= 0) {
            return;
        }
        float f = viewWidth / viewHeight;
        float f2 = imgWidth / imgHeight;
        float[] fArr = new float[16];
        float[] fArr2 = new float[16];
        if (f2 > f) {
            Matrix.orthoM(fArr, 0, (-f) / f2, f / f2, -1.0f, 1.0f, 1.0f, 3.0f);
        } else {
            Matrix.orthoM(fArr, 0, -1.0f, 1.0f, (-f2) / f, f2 / f, 1.0f, 3.0f);
        }
        Matrix.setLookAtM(fArr2, 0, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.multiplyMM(matrix, 0, fArr, 0, fArr2, 0);
    }

    public final void getCenterInsideMatrix(@Nullable float[] matrix, int imgWidth, int imgHeight, int viewWidth, int viewHeight) {
        if (imgHeight <= 0 || imgWidth <= 0 || viewWidth <= 0 || viewHeight <= 0) {
            return;
        }
        float f = viewWidth / viewHeight;
        float f2 = imgWidth / imgHeight;
        float[] fArr = new float[16];
        float[] fArr2 = new float[16];
        if (f2 > f) {
            Matrix.orthoM(fArr, 0, -1.0f, 1.0f, (-f2) / f, f2 / f, 1.0f, 3.0f);
        } else {
            Matrix.orthoM(fArr, 0, (-f) / f2, f / f2, -1.0f, 1.0f, 1.0f, 3.0f);
        }
        Matrix.setLookAtM(fArr2, 0, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.multiplyMM(matrix, 0, fArr, 0, fArr2, 0);
    }

    public final void getMatrix(@Nullable float[] matrix, int type, int imgWidth, int imgHeight, int viewWidth, int viewHeight) {
        if (imgHeight <= 0 || imgWidth <= 0 || viewWidth <= 0 || viewHeight <= 0) {
            return;
        }
        float[] fArr = new float[16];
        float[] fArr2 = new float[16];
        if (type == 0) {
            Matrix.orthoM(fArr, 0, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 3.0f);
            Matrix.setLookAtM(fArr2, 0, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
            Matrix.multiplyMM(matrix, 0, fArr, 0, fArr2, 0);
        }
        float f = viewWidth / viewHeight;
        float f2 = imgWidth / imgHeight;
        if (f2 > f) {
            if (type == 1) {
                Matrix.orthoM(fArr, 0, (-f) / f2, f / f2, -1.0f, 1.0f, 1.0f, 3.0f);
            } else if (type == 2) {
                Matrix.orthoM(fArr, 0, -1.0f, 1.0f, (-f2) / f, f2 / f, 1.0f, 3.0f);
            } else if (type == 3) {
                Matrix.orthoM(fArr, 0, -1.0f, 1.0f, 1 - ((2 * f2) / f), 1.0f, 1.0f, 3.0f);
            } else if (type == 4) {
                Matrix.orthoM(fArr, 0, -1.0f, 1.0f, -1.0f, ((2 * f2) / f) - 1, 1.0f, 3.0f);
            }
        } else if (type == 1) {
            Matrix.orthoM(fArr, 0, -1.0f, 1.0f, (-f2) / f, f2 / f, 1.0f, 3.0f);
        } else if (type == 2) {
            Matrix.orthoM(fArr, 0, (-f) / f2, f / f2, -1.0f, 1.0f, 1.0f, 3.0f);
        } else if (type == 3) {
            Matrix.orthoM(fArr, 0, -1.0f, ((2 * f) / f2) - 1, -1.0f, 1.0f, 1.0f, 3.0f);
        } else if (type == 4) {
            Matrix.orthoM(fArr, 0, 1 - ((2 * f) / f2), 1.0f, -1.0f, 1.0f, 1.0f, 3.0f);
        }
        Matrix.setLookAtM(fArr2, 0, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        Matrix.multiplyMM(matrix, 0, fArr, 0, fArr2, 0);
    }

    @NotNull
    public final float[] rotate(@NotNull float[] m, float angle) {
        Intrinsics.checkNotNullParameter(m, "m");
        Matrix.rotateM(m, 0, angle, 0.0f, 0.0f, 1.0f);
        return m;
    }

    @NotNull
    public final float[] scale(@NotNull float[] m, float x, float y) {
        Intrinsics.checkNotNullParameter(m, "m");
        Matrix.scaleM(m, 0, x, y, 1.0f);
        return m;
    }
}
