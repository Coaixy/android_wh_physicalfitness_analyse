package com.zjwh.android_wh_physicalfitness.entity;

import android.text.TextUtils;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class Folder {
    public ImageEntity cover;
    public List<ImageEntity> images;
    public String name;
    public String path;

    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        try {
            return TextUtils.equals(((Folder) o).path, this.path);
        } catch (ClassCastException e) {
            e.printStackTrace();
            return super.equals(o);
        }
    }
}
