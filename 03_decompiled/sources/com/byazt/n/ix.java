package com.byazt.n;

import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;

@com.byazt.od.st(st = {0, 1, 178, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public boolean st = false;
    public int ix = -1;
    public String l = null;
    public ValueSet k = null;

    @com.byazt.od.st(st = {0, 1, 178, 29})
    public static final class st implements Result {
        public final int ix;
        public final ValueSet k;
        public final String l;
        public final boolean st;

        @Override // com.bykv.vk.openvk.api.proto.Result
        public int code() {
            return this.ix;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public boolean isSuccess() {
            return this.st;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public String message() {
            return this.l;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public ValueSet values() {
            return this.k;
        }

        private st(boolean z, int i, String str, ValueSet valueSet) {
            this.st = z;
            this.ix = i;
            this.l = str;
            this.k = valueSet;
        }
    }

    private ix() {
    }

    public static final ix st() {
        return new ix();
    }

    public Result ix() {
        boolean z = this.st;
        int i = this.ix;
        String str = this.l;
        ValueSet valueSet = this.k;
        if (valueSet == null) {
            valueSet = l.st().ix();
        }
        return new st(z, i, str, valueSet);
    }

    public ix st(boolean z) {
        this.st = z;
        return this;
    }

    public ix st(int i) {
        this.ix = i;
        return this;
    }

    public ix st(String str) {
        this.l = str;
        return this;
    }

    public ix st(ValueSet valueSet) {
        this.k = valueSet;
        return this;
    }
}
