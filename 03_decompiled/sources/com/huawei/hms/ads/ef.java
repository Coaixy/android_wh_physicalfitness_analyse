package com.huawei.hms.ads;

import android.opengl.GLES20;
import androidx.work.Data;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.nio.Buffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ef {
    private int C;
    private int D;
    private int F;
    private int L;
    private int S;

    /* renamed from: a, reason: collision with root package name */
    private int f5362a;
    private int b;
    private int c;
    private int d = 36197;
    private final float[] e = new float[9];
    private float[] f = {-0.00390625f, -0.00390625f, 0.0f, -0.00390625f, 0.00390625f, -0.00390625f, -0.00390625f, 0.0f, 0.0f, 0.0f, 0.00390625f, 0.0f, -0.00390625f, 0.00390625f, 0.0f, 0.00390625f, 0.00390625f, 0.00390625f};
    private float g;

    public ef() {
        int I = I();
        this.C = I;
        if (I == 0) {
            throw new IllegalStateException("fail to create program");
        }
        B();
        if (this.D >= 0) {
            Z();
            return;
        }
        this.D = -1;
        this.L = -1;
        this.f5362a = -1;
    }

    private void B() {
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.C, "positionLocation");
        this.b = glGetAttribLocation;
        Code(glGetAttribLocation, "positionLocation");
        int glGetAttribLocation2 = GLES20.glGetAttribLocation(this.C, "textureCoordLocation");
        this.c = glGetAttribLocation2;
        Code(glGetAttribLocation2, "textureCoordLocation");
        int glGetUniformLocation = GLES20.glGetUniformLocation(this.C, "matrixLocation");
        this.S = glGetUniformLocation;
        Code(glGetUniformLocation, "matrixLocation");
        int glGetUniformLocation2 = GLES20.glGetUniformLocation(this.C, "texMatrixLocation");
        this.F = glGetUniformLocation2;
        Code(glGetUniformLocation2, "texMatrixLocation");
        this.D = GLES20.glGetUniformLocation(this.C, "coreLocation");
    }

    private void C() {
        int i = this.D;
        if (i >= 0) {
            GLES20.glUniform1fv(i, 9, this.e, 0);
            GLES20.glUniform2fv(this.L, 9, this.f, 0);
            GLES20.glUniform1f(this.f5362a, this.g);
        }
    }

    private static int Code(int i, int i2) {
        int glCreateProgram = GLES20.glCreateProgram();
        Code("create program");
        if (glCreateProgram == 0) {
            fh.I("TexProgram", "fail not create program");
        }
        GLES20.glAttachShader(glCreateProgram, i);
        Code("attach shader");
        GLES20.glAttachShader(glCreateProgram, i2);
        Code("attach shader");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] == 1) {
            return glCreateProgram;
        }
        fh.I("TexProgram", "fail to link");
        GLES20.glDeleteProgram(glCreateProgram);
        return 0;
    }

    private static int I() {
        int V;
        int V2 = V(35633, "uniform mat4 matrixLocation; uniform mat4 texMatrixLocation; attribute vec4 positionLocation; attribute vec4 textureCoordLocation; varying vec2 textureCoordination; void main() { gl_Position = matrixLocation * positionLocation; textureCoordination = (texMatrixLocation * textureCoordLocation).xy;}");
        if (V2 == 0 || (V = V(35632, "#extension GL_OES_EGL_image_external : require\n precision mediump float; varying vec2 textureCoordination; uniform samplerExternalOES sTexture; void main() {gl_FragColor = texture2D(sTexture, textureCoordination);}")) == 0) {
            return 0;
        }
        return Code(V2, V);
    }

    private void Z() {
        int glGetUniformLocation = GLES20.glGetUniformLocation(this.C, "textureOffsetLocation");
        this.L = glGetUniformLocation;
        Code(glGetUniformLocation, "textureOffsetLocation");
        int glGetUniformLocation2 = GLES20.glGetUniformLocation(this.C, "colorAdjustLocation");
        this.f5362a = glGetUniformLocation2;
        Code(glGetUniformLocation2, "colorAdjustLocation");
        System.arraycopy(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f}, 0, this.e, 0, 9);
        this.g = 0.0f;
    }

    public int V() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        Code("fail to generate texture");
        int i = iArr[0];
        GLES20.glBindTexture(this.d, i);
        Code("fail to bind texture ");
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, Data.MAX_DATA_BYTES, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        Code("fail to create texture");
        return i;
    }

    private void I(eg egVar) {
        GLES20.glEnableVertexAttribArray(this.b);
        Code("rv - 1");
        GLES20.glVertexAttribPointer(this.b, egVar.B(), 5126, false, egVar.C(), (Buffer) egVar.V());
        Code("rv - 2");
        GLES20.glEnableVertexAttribArray(this.c);
        Code("rv - 3");
        GLES20.glVertexAttribPointer(this.c, 2, 5126, false, egVar.L(), (Buffer) egVar.F());
        Code("rv - 4");
    }

    private static int V(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        Code("create shader " + i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        fh.I("TexProgram", "fail to compile shader: " + i + PPSLabelView.Code + GLES20.glGetShaderInfoLog(glCreateShader));
        GLES20.glDeleteShader(glCreateShader);
        return 0;
    }

    private void Z(eg egVar) {
        GLES20.glDrawArrays(5, egVar.I(), egVar.Z());
        Code("pr4 - 1");
        GLES20.glDisableVertexAttribArray(this.b);
        GLES20.glDisableVertexAttribArray(this.c);
        GLES20.glBindTexture(this.d, 0);
        GLES20.glUseProgram(0);
    }

    public void Code() {
        try {
            GLES20.glDeleteProgram(this.C);
            this.C = -1;
        } catch (Throwable th) {
            fh.Code(5, "TexProgram", "release", th);
        }
    }

    public static void Code(int i, String str) {
        if (i >= 0) {
            return;
        }
        throw new IllegalStateException("program fail to find " + str);
    }

    private void V(eg egVar) {
        GLES20.glUseProgram(this.C);
        Code("rtm - 1");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.d, egVar.D());
        GLES20.glUniformMatrix4fv(this.S, 1, false, egVar.Code(), 0);
        Code("rtm - 2");
        GLES20.glUniformMatrix4fv(this.F, 1, false, egVar.S(), 0);
        Code("rtm - 3");
    }

    public void Code(eg egVar) {
        Code("render - 1");
        V(egVar);
        I(egVar);
        C();
        Z(egVar);
    }

    public static void Code(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return;
        }
        String str2 = str + " error: " + Integer.toHexString(glGetError);
        fh.I("TexProgram", str2);
        throw new IllegalStateException(str2);
    }
}
