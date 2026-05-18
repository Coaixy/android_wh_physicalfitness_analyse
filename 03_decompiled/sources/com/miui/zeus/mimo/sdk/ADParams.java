package com.miui.zeus.mimo.sdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ADParams {
    private String height;
    private String upId;
    private String width;

    public static class Builder {
        private String height;
        private String upId;
        private String width;

        public ADParams build() {
            return new ADParams(this.upId, this.width, this.height);
        }

        public Builder setAdSize(int i, int i2) {
            this.width = String.valueOf(i);
            this.height = String.valueOf(i2);
            return this;
        }

        public Builder setUpId(String str) {
            this.upId = str;
            return this;
        }
    }

    private ADParams() {
    }

    public String getHeight() {
        return this.height;
    }

    public String getUpId() {
        return this.upId;
    }

    public String getWidth() {
        return this.width;
    }

    private ADParams(String str, String str2, String str3) {
        this.upId = str;
        this.width = str2;
        this.height = str3;
    }
}
