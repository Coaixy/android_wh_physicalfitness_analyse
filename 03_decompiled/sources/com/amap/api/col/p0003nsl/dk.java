package com.amap.api.col.p0003nsl;

import com.autonavi.base.amap.api.mapcore.IGLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class dk {

    public static class a extends di {
        private static int g = 4;

        /* renamed from: a, reason: collision with root package name */
        protected int f2537a;
        protected int b;
        protected int c;
        private int[] h = new int[1];
        protected int d = 0;
        protected int e = 16;
        protected int f = 8;

        public a(int i, int i2, int i3) {
            this.f2537a = i;
            this.b = i2;
            this.c = i3;
        }

        private int[] a(boolean z) {
            return new int[]{12324, this.f2537a, 12323, this.b, 12322, this.c, 12321, this.d, 12325, this.e, 12326, this.f, 12338, z ? 1 : 0, 12352, g, 12344};
        }

        @Override // com.amap.api.col.p0003nsl.di, android.opengl.GLSurfaceView.EGLConfigChooser, com.amap.api.col.3nsl.z.e
        public final EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr;
            int[] iArr2;
            c a2 = a(egl10, eGLDisplay);
            if (a2 == null || (iArr = a2.f2538a) == null) {
                return null;
            }
            int[] iArr3 = a2.b;
            int i = iArr3[0];
            EGLConfig[] eGLConfigArr = new EGLConfig[i];
            egl10.eglChooseConfig(eGLDisplay, iArr, eGLConfigArr, i, iArr3);
            EGLConfig a3 = a(egl10, eGLDisplay, eGLConfigArr);
            if (a3 != null) {
                return a3;
            }
            this.f2537a = 8;
            this.b = 8;
            this.c = 8;
            c a4 = a(egl10, eGLDisplay);
            if (a4 == null || (iArr2 = a4.f2538a) == null) {
                return a3;
            }
            int[] iArr4 = a4.b;
            int i2 = iArr4[0];
            EGLConfig[] eGLConfigArr2 = new EGLConfig[i2];
            egl10.eglChooseConfig(eGLDisplay, iArr2, eGLConfigArr2, i2, iArr4);
            return a(egl10, eGLDisplay, eGLConfigArr2);
        }

        private c a(EGL10 egl10, EGLDisplay eGLDisplay) {
            c cVar = new c((byte) 0);
            int[] a2 = a(true);
            cVar.f2538a = a2;
            egl10.eglChooseConfig(eGLDisplay, a2, null, 0, cVar.b);
            if (cVar.b[0] <= 0) {
                int[] a3 = a(false);
                cVar.f2538a = a3;
                egl10.eglChooseConfig(eGLDisplay, a3, null, 0, cVar.b);
                if (cVar.b[0] <= 0) {
                    return null;
                }
            }
            return cVar;
        }

        private EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int a2 = a(egl10, eGLDisplay, eGLConfig, 12325);
                int a3 = a(egl10, eGLDisplay, eGLConfig, 12326);
                if (a2 >= this.e && a3 >= this.f) {
                    int a4 = a(egl10, eGLDisplay, eGLConfig, 12324);
                    int a5 = a(egl10, eGLDisplay, eGLConfig, 12323);
                    int a6 = a(egl10, eGLDisplay, eGLConfig, 12322);
                    int a7 = a(egl10, eGLDisplay, eGLConfig, 12321);
                    if (a4 == this.f2537a && a5 == this.b && a6 == this.c && a7 == this.d) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        private int a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i) {
            if (egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i, this.h)) {
                return this.h[0];
            }
            return 0;
        }
    }

    public static class b extends dj {
        @Override // com.amap.api.col.p0003nsl.dj, android.opengl.GLSurfaceView.EGLContextFactory, com.amap.api.col.3nsl.z.f
        public final EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            try {
                return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }

        @Override // com.amap.api.col.p0003nsl.dj, android.opengl.GLSurfaceView.EGLContextFactory, com.amap.api.col.3nsl.z.f
        public final void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
        }
    }

    public static void a(IGLSurfaceView iGLSurfaceView, int i, int i2, int i3) {
        iGLSurfaceView.setEGLContextFactory(new b());
        iGLSurfaceView.setEGLConfigChooser(new a(i, i2, i3));
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public int[] f2538a;
        public int[] b;

        private c() {
            this.f2538a = null;
            this.b = new int[1];
        }

        public /* synthetic */ c(byte b) {
            this();
        }
    }
}
