package com.opos.cmn.biz.ststrategy;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class UpdateParams {
    public final String pkgName;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private String f7351a;

        public UpdateParams build() {
            if (TextUtils.isEmpty(this.f7351a)) {
                throw new NullPointerException("update params can not be null!");
            }
            return new UpdateParams(this);
        }

        public Builder setPkgName(String str) {
            this.f7351a = str;
            return this;
        }
    }

    private UpdateParams(Builder builder) {
        this.pkgName = builder.f7351a;
    }

    public String toString() {
        return "UpdateParams{pkgName='" + this.pkgName + "'}";
    }
}
