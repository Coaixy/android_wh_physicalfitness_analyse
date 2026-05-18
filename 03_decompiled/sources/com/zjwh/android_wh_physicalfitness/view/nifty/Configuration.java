package com.zjwh.android_wh_physicalfitness.view.nifty;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class Configuration {
    public static final int ANIM_DISPLAY_DURATION = 1500;
    public static final int ANIM_DURATION = 700;
    final long animDuration;
    final String backgroundColor;
    final long dispalyDuration;
    final String iconBackgroundColor;
    final String textColor;
    final int textGravity;
    final int textLines;
    final int textPadding;
    final int viewHeight;

    private Configuration(final Builder builder) {
        this.animDuration = builder.animDuration;
        this.textColor = builder.textColor;
        this.dispalyDuration = builder.dispalyDuration;
        this.backgroundColor = builder.backgroundColor;
        this.textPadding = builder.textPadding;
        this.viewHeight = builder.viewHeight;
        this.iconBackgroundColor = builder.iconBackgroundColor;
        this.textGravity = builder.textGravity;
        this.textLines = builder.textLines;
    }

    public static class Builder {
        private long animDuration;
        private String backgroundColor;
        private long dispalyDuration;
        private String iconBackgroundColor;
        private String textColor;
        private int textGravity;
        private int textLines;
        private int textPadding;
        private int viewHeight;

        public Builder() {
            this.animDuration = 700L;
            this.dispalyDuration = 1500L;
            this.textColor = "#FF444444";
            this.backgroundColor = "#FFBDC3C7";
            this.textPadding = 5;
            this.viewHeight = 48;
            this.iconBackgroundColor = "#FFFFFFFF";
            this.textGravity = 17;
            this.textLines = 2;
        }

        public Configuration build() {
            return new Configuration(this);
        }

        public Builder setAnimDuration(long animDuration) {
            this.animDuration = animDuration;
            return this;
        }

        public Builder setBackgroundColor(String backgroundColor) {
            this.backgroundColor = backgroundColor;
            return this;
        }

        public Builder setDispalyDuration(long dispalyDuration) {
            this.dispalyDuration = dispalyDuration;
            return this;
        }

        public Builder setIconBackgroundColor(String iconBackgroundColor) {
            this.iconBackgroundColor = iconBackgroundColor;
            return this;
        }

        public Builder setTextColor(String textColor) {
            this.textColor = textColor;
            return this;
        }

        public Builder setTextGravity(int textGravity) {
            this.textGravity = textGravity;
            return this;
        }

        public Builder setTextLines(int textLines) {
            this.textLines = textLines;
            return this;
        }

        public Builder setTextPadding(int textPadding) {
            this.textPadding = textPadding;
            return this;
        }

        public Builder setViewHeight(int viewHeight) {
            this.viewHeight = viewHeight;
            return this;
        }

        public Builder(final Configuration baseStyle) {
            this.animDuration = baseStyle.animDuration;
            this.textColor = baseStyle.textColor;
            this.backgroundColor = baseStyle.backgroundColor;
            this.textPadding = baseStyle.textPadding;
            this.viewHeight = baseStyle.viewHeight;
            this.iconBackgroundColor = baseStyle.iconBackgroundColor;
            this.textGravity = baseStyle.textGravity;
            this.textLines = baseStyle.textLines;
        }
    }
}
