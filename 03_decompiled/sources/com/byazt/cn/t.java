package com.byazt.cn;

import java.io.IOException;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface t {
    public static final t st = new t() { // from class: com.byazt.cn.t.1
        @Override // com.byazt.cn.t
        public boolean st(int i, List<l> list) {
            return true;
        }

        @Override // com.byazt.cn.t
        public boolean st(int i, List<l> list, boolean z) {
            return true;
        }

        @Override // com.byazt.cn.t
        public boolean st(int i, com.byazt.iq.eb ebVar, int i2, boolean z) throws IOException {
            ebVar.dm(i2);
            return true;
        }
    };

    boolean st(int i, com.byazt.iq.eb ebVar, int i2, boolean z) throws IOException;

    boolean st(int i, List<l> list);

    boolean st(int i, List<l> list, boolean z);
}
