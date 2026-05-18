package com.kwad.components.core.video;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class VideoAdapters {

    /* renamed from: com.kwad.components.core.video.VideoAdapters$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ane;

        static {
            int[] iArr = new int[AdaptType.values().length];
            ane = iArr;
            try {
                iArr[AdaptType.PORTRAIT_VERTICAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ane[AdaptType.LANDSCAPE_HORIZONTAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ane[AdaptType.PORTRAIT_HORIZONTAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ane[AdaptType.LANDSCAPE_VERTICAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum AdaptType {
        PORTRAIT_VERTICAL,
        PORTRAIT_HORIZONTAL,
        LANDSCAPE_VERTICAL,
        LANDSCAPE_HORIZONTAL
    }

    public static abstract class a implements com.kwad.components.core.video.c {
        private static boolean G(View view) {
            return view.isInLayout() || view.isLayoutRequested();
        }

        private static boolean b(View view, View view2, int i, int i2) {
            if (view == null || i == 0 || i2 == 0 || view2 == null) {
                return false;
            }
            return (view2.getWidth() == 0 || view2.getHeight() == 0) ? false : true;
        }

        @Override // com.kwad.components.core.video.c
        public final void a(final View view, View view2, int i, int i2) {
            if (!b(view, view2, i, i2)) {
                com.kwad.sdk.core.d.c.d("AbstractVideoViewAdapter", "adaptVideo checkArguments invalid");
                return;
            }
            d dVar = new d(view2.getWidth(), view2.getHeight());
            d dVar2 = new d(i, i2);
            boolean z = dVar2.getRatio() >= 1.0f;
            boolean z2 = dVar.getRatio() >= 1.0f;
            AdaptType adaptType = (z2 && z) ? AdaptType.PORTRAIT_VERTICAL : z2 ? AdaptType.PORTRAIT_HORIZONTAL : z ? AdaptType.LANDSCAPE_VERTICAL : AdaptType.LANDSCAPE_HORIZONTAL;
            final ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            a(adaptType, layoutParams, dVar, dVar2);
            if (G(view)) {
                view.post(new Runnable() { // from class: com.kwad.components.core.video.VideoAdapters.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        view.setLayoutParams(layoutParams);
                    }
                });
            } else {
                view.setLayoutParams(layoutParams);
            }
        }

        public abstract void a(@NonNull AdaptType adaptType, @NonNull ViewGroup.LayoutParams layoutParams, @NonNull d dVar, @NonNull d dVar2);
    }

    public static class b extends a {
        private float anh = 0.8f;
        private float ani = 0.9375f;
        private float anj = 1.1046f;

        @Override // com.kwad.components.core.video.VideoAdapters.a
        public final void a(@NonNull AdaptType adaptType, @NonNull ViewGroup.LayoutParams layoutParams, @NonNull d dVar, @NonNull d dVar2) {
            float xN;
            float f;
            float xO = dVar.xO();
            float xO2 = dVar2.xO();
            float xN2 = dVar.xN();
            float xM = dVar.xM();
            com.kwad.sdk.core.d.c.d("FullHeightAdapter", "onAdaptVideo containerSize: " + xM + ", " + xN2);
            int i = AnonymousClass1.ane[adaptType.ordinal()];
            if (i == 1 || i == 2) {
                if (xO > xO2) {
                    float xM2 = dVar.xM();
                    float f2 = xM2 / xO2;
                    float f3 = xN2 / f2;
                    float f4 = this.anh;
                    if (f3 >= f4) {
                        f = xM2;
                        xN = f2;
                    } else {
                        xN = xN2 / f4;
                        f = xN * xO2;
                    }
                } else {
                    xN = dVar.xN();
                    f = xO2 * xN;
                    float f5 = xM / f;
                    float f6 = this.ani;
                    if (f5 < f6) {
                        f = xM / f6;
                        xN = f / xO2;
                    }
                }
            } else if (i == 3 || i == 4) {
                f = xN2 * this.anj;
                xN = f / xO2;
            } else {
                xN = -2.1474836E9f;
                f = -2.1474836E9f;
            }
            com.kwad.sdk.core.d.c.d("FullHeightAdapter", "onAdaptVideo result: " + f + ", " + xN);
            if (f == -2.1474836E9f || xN == -2.1474836E9f) {
                return;
            }
            if (dVar2.getHeight() >= dVar2.getWidth()) {
                layoutParams.width = (int) xN;
                layoutParams.height = (int) f;
            } else {
                layoutParams.height = (int) xN;
                layoutParams.width = (int) f;
            }
        }
    }

    public static class c extends a {
        @Override // com.kwad.components.core.video.VideoAdapters.a
        public final void a(@NonNull AdaptType adaptType, @NonNull ViewGroup.LayoutParams layoutParams, @NonNull d dVar, @NonNull d dVar2) {
            float xM;
            float xN;
            float xO = dVar.xO();
            float xO2 = dVar2.xO();
            int i = AnonymousClass1.ane[adaptType.ordinal()];
            if (i == 1 || i == 2) {
                if (xO >= xO2) {
                    xN = dVar.xN();
                    xM = xN * xO2;
                } else {
                    xM = dVar.xM();
                    xN = xM / xO2;
                }
            } else if (i == 3 || i == 4) {
                xM = dVar.xN();
                xN = xM / xO2;
            } else {
                xM = 0.0f;
                xN = -2.1474836E9f;
            }
            if (xN == -2.1474836E9f || xM == -2.1474836E9f) {
                return;
            }
            if (dVar2.getHeight() > dVar2.getWidth()) {
                layoutParams.width = (int) xN;
                layoutParams.height = (int) xM;
            } else {
                layoutParams.height = (int) xN;
                layoutParams.width = (int) xM;
            }
        }
    }

    public static class d {
        float ank;
        float height;
        float width;

        public d(float f, float f2) {
            this.ank = -1.0f;
            this.width = f;
            this.height = f2;
            if (f <= 0.0f || f2 <= 0.0f) {
                return;
            }
            this.ank = f2 / f;
        }

        private boolean isValid() {
            return this.width > 0.0f && this.height > 0.0f;
        }

        public final float getHeight() {
            return this.height;
        }

        public final float getRatio() {
            return this.ank;
        }

        public final float getWidth() {
            return this.width;
        }

        public final String toString() {
            return "ViewSize{width=" + this.width + ", height=" + this.height + ", ratio=" + this.ank + '}';
        }

        public final float xM() {
            if (isValid()) {
                return Math.max(this.width, this.height);
            }
            return -1.0f;
        }

        public final float xN() {
            if (isValid()) {
                return Math.min(this.width, this.height);
            }
            return -1.0f;
        }

        public final float xO() {
            if (!isValid()) {
                return -1.0f;
            }
            float f = this.height;
            float f2 = this.width;
            return f > f2 ? f / f2 : f2 / f;
        }
    }
}
