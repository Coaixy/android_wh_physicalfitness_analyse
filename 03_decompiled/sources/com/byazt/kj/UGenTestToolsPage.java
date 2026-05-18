package com.byazt.kj;

import com.byazt.od.st;

@st(st = {0, 1, 1587, 2223})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class UGenTestToolsPage extends BaseToolPage {
    public boolean st;

    @Override // com.byazt.kj.BaseToolPage
    public String getPageTitle() {
        return "UGen调试";
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.st = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.st = false;
    }
}
