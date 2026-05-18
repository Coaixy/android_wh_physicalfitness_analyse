package com.kwad.sdk.utils.a;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class a {

    /* renamed from: com.kwad.sdk.utils.a.a$a, reason: collision with other inner class name */
    public static class C0813a extends j {
        public C0813a(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }

        @Override // com.kwad.sdk.utils.a.a.b
        public final byte WZ() {
            return (byte) 7;
        }
    }

    public static abstract class b {
        int offset;

        public abstract byte WZ();
    }

    public static class c extends b {
        boolean value;

        public c(int i, boolean z) {
            this.offset = i;
            this.value = z;
        }

        @Override // com.kwad.sdk.utils.a.a.b
        public final byte WZ() {
            return (byte) 1;
        }
    }

    public static class d extends b {
        double value;

        public d(int i, double d) {
            this.offset = i;
            this.value = d;
        }

        @Override // com.kwad.sdk.utils.a.a.b
        public final byte WZ() {
            return (byte) 5;
        }
    }

    public static class e extends b {
        float value;

        public e(int i, float f) {
            this.offset = i;
            this.value = f;
        }

        @Override // com.kwad.sdk.utils.a.a.b
        public final byte WZ() {
            return (byte) 3;
        }
    }

    public static class f extends b {
        int value;

        public f(int i, int i2) {
            this.offset = i;
            this.value = i2;
        }

        @Override // com.kwad.sdk.utils.a.a.b
        public final byte WZ() {
            return (byte) 2;
        }
    }

    public static class g extends b {
        long value;

        public g(int i, long j) {
            this.offset = i;
            this.value = j;
        }

        @Override // com.kwad.sdk.utils.a.a.b
        public final byte WZ() {
            return (byte) 4;
        }
    }

    public static class h extends j {
        public h(int i, int i2, Object obj, int i3, boolean z) {
            super(i, i2, obj, i3, z);
        }

        @Override // com.kwad.sdk.utils.a.a.b
        public final byte WZ() {
            return (byte) 8;
        }
    }

    public static class i extends j {
        public i(int i, int i2, String str, int i3, boolean z) {
            super(i, i2, str, i3, z);
        }

        @Override // com.kwad.sdk.utils.a.a.b
        public final byte WZ() {
            return (byte) 6;
        }
    }

    public static abstract class j extends b {
        int bqK;
        boolean bqL;
        int start;
        Object value;

        public j(int i, int i2, Object obj, int i3, boolean z) {
            this.start = i;
            this.offset = i2;
            this.value = obj;
            this.bqK = i3;
            this.bqL = z;
        }
    }
}
