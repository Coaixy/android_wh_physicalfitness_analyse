package com.byazt.xe;

import android.annotation.TargetApi;
import android.os.Debug;

@com.byazt.od.st(st = {0, 1, 292, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static final st st = new C0309ix();

    @com.byazt.od.st(st = {0, 1, 292, 293})
    @TargetApi(19)
    /* renamed from: com.byazt.xe.ix$ix, reason: collision with other inner class name */
    public static class C0309ix extends st {
        private C0309ix() {
            super();
        }

        @Override // com.byazt.xe.ix.st
        public int ix(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSharedClean();
        }

        @Override // com.byazt.xe.ix.st
        public int l(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalSwappablePss();
        }

        @Override // com.byazt.xe.ix.st
        public int st(Debug.MemoryInfo memoryInfo) {
            return memoryInfo.getTotalPrivateClean();
        }
    }

    @com.byazt.od.st(st = {0, 1, 292, 29})
    public static class st {
        private st() {
        }

        public int ix(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        public int l(Debug.MemoryInfo memoryInfo) {
            return -1;
        }

        public int st(Debug.MemoryInfo memoryInfo) {
            return -1;
        }
    }

    public static int ix(Debug.MemoryInfo memoryInfo) {
        return st.ix(memoryInfo);
    }

    public static int l(Debug.MemoryInfo memoryInfo) {
        return st.l(memoryInfo);
    }

    public static int st(Debug.MemoryInfo memoryInfo) {
        return st.st(memoryInfo);
    }
}
