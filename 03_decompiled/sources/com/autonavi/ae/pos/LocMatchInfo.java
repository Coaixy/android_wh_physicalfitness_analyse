package com.autonavi.ae.pos;

import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class LocMatchInfo implements Serializable {
    public float course;
    public float course3D;
    public float elevation;
    public byte formWay;
    public int is3DValid;
    public int isOnGuideRoad;
    public int linkCur;
    public byte linkType;
    public long pathId;
    public int posCur;
    public byte roadClass;
    public float roadCourse;
    public int segmCur;
    public LocMapPoint st3DPos;
    public LocMapPoint stPos;
    public int weight;
}
