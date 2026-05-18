package com.bytedance.msdk.adapter.baidu.base.config;

import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.msdk.adapter.baidu.base.proto.AdnAdapterValueSetBuilder;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AdapterResultBuilder {

    /* renamed from: a, reason: collision with root package name */
    private boolean f3907a = false;
    private int b = -1;
    private String c = null;
    private ValueSet d = null;

    public static final class ResultImpl implements Result {

        /* renamed from: a, reason: collision with root package name */
        private final boolean f3908a;
        private final int b;
        private final String c;
        private final ValueSet d;

        private ResultImpl(boolean z, int i, String str, ValueSet valueSet) {
            this.f3908a = z;
            this.b = i;
            this.c = str;
            this.d = valueSet;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public int code() {
            return this.b;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public boolean isSuccess() {
            return this.f3908a;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public String message() {
            return this.c;
        }

        @Override // com.bykv.vk.openvk.api.proto.Result
        public ValueSet values() {
            return this.d;
        }
    }

    private AdapterResultBuilder() {
    }

    public static final AdapterResultBuilder create() {
        return new AdapterResultBuilder();
    }

    public Result build() {
        boolean z = this.f3907a;
        int i = this.b;
        String str = this.c;
        ValueSet valueSet = this.d;
        if (valueSet == null) {
            valueSet = AdnAdapterValueSetBuilder.EMPTY;
        }
        return new ResultImpl(z, i, str, valueSet);
    }

    public AdapterResultBuilder setCode(int i) {
        this.b = i;
        return this;
    }

    public AdapterResultBuilder setMessage(String str) {
        this.c = str;
        return this;
    }

    public AdapterResultBuilder setSuccess(boolean z) {
        this.f3907a = z;
        return this;
    }

    public AdapterResultBuilder setValues(ValueSet valueSet) {
        this.d = valueSet;
        return this;
    }
}
