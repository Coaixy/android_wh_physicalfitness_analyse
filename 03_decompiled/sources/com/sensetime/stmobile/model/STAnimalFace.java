package com.sensetime.stmobile.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class STAnimalFace {
    int id;
    int key_points_count;
    STPoint[] p_key_points;
    STRect rect;
    float score;

    public int getId() {
        return this.id;
    }

    public int getKey_points_count() {
        return this.key_points_count;
    }

    public STPoint[] getP_key_points() {
        return this.p_key_points;
    }

    public STRect getRect() {
        return this.rect;
    }

    public float getScore() {
        return this.score;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setKey_points_count(int i) {
        this.key_points_count = i;
    }

    public void setP_key_points(STPoint[] sTPointArr) {
        this.p_key_points = sTPointArr;
    }

    public void setRect(STRect sTRect) {
        this.rect = sTRect;
    }

    public void setScore(float f) {
        this.score = f;
    }
}
