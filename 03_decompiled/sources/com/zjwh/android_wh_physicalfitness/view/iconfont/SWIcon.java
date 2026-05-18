package com.zjwh.android_wh_physicalfitness.view.iconfont;

import com.joanzapata.iconify.Icon;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public enum SWIcon implements Icon {
    edit_clear(59393);

    char character;

    SWIcon(char character) {
        this.character = character;
    }

    @Override // com.joanzapata.iconify.Icon
    public char character() {
        return this.character;
    }

    @Override // com.joanzapata.iconify.Icon
    public String key() {
        return name().replace('_', '-');
    }
}
