package com.tianmu.ad.bean;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MaterialInfo {

    /* renamed from: a, reason: collision with root package name */
    private Image f10318a;
    private List<Image> b;
    private Video c;

    public MaterialInfo(Image image, List<Image> list, Video video) {
        this.f10318a = image;
        this.b = list;
        this.c = video;
    }

    public Image getImage() {
        return this.f10318a;
    }

    public List<Image> getImageList() {
        return this.b;
    }

    public Video getVideo() {
        return this.c;
    }
}
