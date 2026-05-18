package com.zjwh.android_wh_physicalfitness.entity.sport;

import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class GeoFencesBean implements Comparable<GeoFencesBean> {
    private double distance;
    private int id;
    private String name;
    private List<GeoFencesPointBean> points;

    public double getDistance() {
        return this.distance;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public List<GeoFencesPointBean> getPoints() {
        return this.points;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPoints(List<GeoFencesPointBean> points) {
        this.points = points;
    }

    public String toString() {
        return "GeoFencesBean{id='" + this.id + "'name='" + this.name + "', points=" + this.points + ", distance=" + this.distance + '}';
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull GeoFencesBean o) {
        return (int) (getDistance() - o.getDistance());
    }
}
