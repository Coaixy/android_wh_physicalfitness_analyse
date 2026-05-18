package com.zjwh.android_wh_physicalfitness.entity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ImageEntity {
    public String name;
    public String path;
    public String realPath;
    public long time;

    public ImageEntity() {
    }

    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        try {
            return this.path.equalsIgnoreCase(((ImageEntity) o).path);
        } catch (ClassCastException e) {
            e.printStackTrace();
            return super.equals(o);
        }
    }

    public ImageEntity(String path, String realPath, String name, long time) {
        this.path = path;
        this.realPath = realPath;
        this.name = name;
        this.time = time;
    }
}
