package com.zjwh.android_wh_physicalfitness.entity.database;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.umeng.analytics.pro.f;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "my_location")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class MyLocation implements Parcelable {
    public static final Parcelable.Creator<MyLocation> CREATOR = new Parcelable.Creator<MyLocation>() { // from class: com.zjwh.android_wh_physicalfitness.entity.database.MyLocation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MyLocation createFromParcel(Parcel source) {
            return new MyLocation(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MyLocation[] newArray(int size) {
            return new MyLocation[size];
        }
    };

    @SerializedName(alternate = {"avgspeed"}, value = WebViewActivity.AVG_SPEED)
    @Column(name = WebViewActivity.AVG_SPEED)
    private double avgSpeed;

    @Column(name = "bdA")
    private double bdA;

    @Column(name = "bdD")
    private float bdD;

    @Column(name = "bdG")
    private int bdG;

    @Column(name = "bdS")
    private float bdS;

    @Column(name = "coorType")
    private String coorType;

    @Column(name = a.Q0)
    private int count;

    @Column(name = "dtr")
    private double dtr;

    @Column(name = "flag")
    private long flag;

    @Column(name = "gLat")
    private double gLat;

    @Column(name = "gLng")
    private double gLng;

    @SerializedName(alternate = {"gaintime"}, value = "gainTime")
    @Column(name = "gainTime")
    private String gainTime;

    @Column(autoGen = true, isId = true, name = "id")
    private int id;

    @Column(name = "im")
    private String im;

    @Column(name = f.C)
    private double lat;

    @Column(name = f.D)
    private double lng;

    @SerializedName(alternate = {"locationtype"}, value = "locType")
    @Column(name = "locType")
    private int locType;

    @Column(name = "locationId")
    private String locationId;

    @Column(name = "mp")
    private String mp;

    @Column(name = "queueNum")
    private int queueNum;

    @Column(name = "ra")
    private String ra;

    @Column(name = "radius")
    private float radius;

    @Column(name = "speed")
    private double speed;

    @Column(name = CommonConstant.ReqAccessTokenParam.STATE_LABEL)
    private int state;

    @Column(name = "stepDistance")
    private double stepDistance;

    @SerializedName(alternate = {"totaldis"}, value = "totalDis")
    @Column(name = "totalDis")
    private double totalDis;

    @SerializedName(alternate = {"totaltime"}, value = "totalTime")
    @Column(name = "totalTime")
    private long totalTime;

    @Column(name = "type")
    private int type;

    @Column(name = "validDis")
    private double validDis;

    @Column(name = "validTime")
    private long validTime;

    public MyLocation() {
        this.lng = -1.0d;
        this.lat = -1.0d;
        this.gLng = -1.0d;
        this.gLat = -1.0d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getAvgSpeed() {
        return this.avgSpeed;
    }

    public double getBdA() {
        return this.bdA;
    }

    public float getBdD() {
        return this.bdD;
    }

    public int getBdG() {
        return this.bdG;
    }

    public float getBdS() {
        return this.bdS;
    }

    public String getCoorType() {
        return this.coorType;
    }

    public int getCount() {
        return this.count;
    }

    public double getDtr() {
        return this.dtr;
    }

    public long getFlag() {
        return this.flag;
    }

    public String getGainTime() {
        return this.gainTime;
    }

    public int getId() {
        return this.id;
    }

    public String getIm() {
        return this.im;
    }

    public double getLat() {
        return this.lat;
    }

    public double getLng() {
        return this.lng;
    }

    public int getLocType() {
        return this.locType;
    }

    public String getLocationId() {
        return this.locationId;
    }

    public String getMp() {
        return this.mp;
    }

    public int getQueueNum() {
        return this.queueNum;
    }

    public String getRa() {
        return this.ra;
    }

    public float getRadius() {
        return this.radius;
    }

    public double getSpeed() {
        return this.speed;
    }

    public int getState() {
        return this.state;
    }

    public double getStepDistance() {
        return this.stepDistance;
    }

    public double getTotalDis() {
        return this.totalDis;
    }

    public long getTotalTime() {
        return this.totalTime;
    }

    public int getType() {
        return this.type;
    }

    public double getValidDis() {
        return this.validDis;
    }

    public long getValidTime() {
        return this.validTime;
    }

    public double getgLat() {
        return this.gLat;
    }

    public double getgLng() {
        return this.gLng;
    }

    public void setAvgSpeed(double avgSpeed) {
        this.avgSpeed = avgSpeed;
    }

    public void setBdA(double bdA) {
        this.bdA = bdA;
    }

    public void setBdD(float bdD) {
        this.bdD = bdD;
    }

    public void setBdG(int bdG) {
        this.bdG = bdG;
    }

    public void setBdS(float bdS) {
        this.bdS = bdS;
    }

    public void setCoorType(String coorType) {
        this.coorType = coorType;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public void setDtr(double dtr) {
        this.dtr = dtr;
    }

    public void setFlag(long flag) {
        this.flag = flag;
    }

    public void setGainTime(String gainTime) {
        this.gainTime = gainTime;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setIm(String im) {
        this.im = im;
    }

    public void setLat(double lat) {
        this.lat = lat;
    }

    public void setLng(double lng) {
        this.lng = lng;
    }

    public void setLocType(int locType) {
        this.locType = locType;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public void setMp(String mp) {
        this.mp = mp;
    }

    public void setQueueNum(int queueNum) {
        this.queueNum = queueNum;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public void setRadius(float radius) {
        this.radius = radius;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public void setState(int state) {
        this.state = state;
    }

    public void setStepDistance(double stepDistance) {
        this.stepDistance = stepDistance;
    }

    public void setTotalDis(double totalDis) {
        this.totalDis = totalDis;
    }

    public void setTotalTime(long totalTime) {
        this.totalTime = totalTime;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setValidDis(double validDis) {
        this.validDis = validDis;
    }

    public void setValidTime(long validTime) {
        this.validTime = validTime;
    }

    public void setgLat(double gLat) {
        this.gLat = gLat;
    }

    public void setgLng(double gLng) {
        this.gLng = gLng;
    }

    public String toString() {
        return "MyLocation{id=" + this.id + ", lng=" + this.lng + ", lat=" + this.lat + ", gainTime='" + this.gainTime + "', type=" + this.type + ", avgSpeed=" + this.avgSpeed + ", speed=" + this.speed + ", locType=" + this.locType + ", radius=" + this.radius + ", totalTime=" + this.totalTime + ", totalDis=" + this.totalDis + ", flag=" + this.flag + ", count=" + this.count + ", bdA=" + this.bdA + ", bdD=" + this.bdD + ", bdG=" + this.bdG + ", bdS=" + this.bdS + ", state=" + this.state + ", stepDistance=" + this.stepDistance + ", gLng=" + this.gLng + ", gLat=" + this.gLat + ", validTime=" + this.validTime + ", validDis=" + this.validDis + ", queueNum=" + this.queueNum + ", ra='" + this.ra + "', im='" + this.im + "', locationId='" + this.locationId + "', coorType='" + this.coorType + "', mp='" + this.mp + "', dtr=" + this.dtr + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.id);
        dest.writeDouble(this.lng);
        dest.writeDouble(this.lat);
        dest.writeString(this.gainTime);
        dest.writeInt(this.type);
        dest.writeDouble(this.avgSpeed);
        dest.writeDouble(this.speed);
        dest.writeInt(this.locType);
        dest.writeFloat(this.radius);
        dest.writeLong(this.totalTime);
        dest.writeDouble(this.totalDis);
        dest.writeLong(this.flag);
        dest.writeInt(this.count);
        dest.writeDouble(this.bdA);
        dest.writeFloat(this.bdD);
        dest.writeInt(this.bdG);
        dest.writeFloat(this.bdS);
        dest.writeInt(this.state);
        dest.writeDouble(this.stepDistance);
        dest.writeDouble(this.gLng);
        dest.writeDouble(this.gLat);
        dest.writeLong(this.validTime);
        dest.writeDouble(this.validDis);
        dest.writeInt(this.queueNum);
        dest.writeString(this.ra);
        dest.writeString(this.im);
        dest.writeString(this.locationId);
        dest.writeString(this.coorType);
        dest.writeString(this.mp);
        dest.writeDouble(this.dtr);
    }

    public MyLocation(double gLat, double gLng, String gainTime, int count, double bdA, float bdD, int bdG, float bdS, int state) {
        this.lng = -1.0d;
        this.lat = -1.0d;
        this.gLng = gLng;
        this.gLat = gLat;
        this.gainTime = gainTime;
        this.count = count;
        this.bdA = bdA;
        this.bdD = bdD;
        this.bdG = bdG;
        this.bdS = bdS;
        this.state = state;
    }

    public MyLocation(Parcel in) {
        this.lng = -1.0d;
        this.lat = -1.0d;
        this.gLng = -1.0d;
        this.gLat = -1.0d;
        this.id = in.readInt();
        this.lng = in.readDouble();
        this.lat = in.readDouble();
        this.gainTime = in.readString();
        this.type = in.readInt();
        this.avgSpeed = in.readDouble();
        this.speed = in.readDouble();
        this.locType = in.readInt();
        this.radius = in.readFloat();
        this.totalTime = in.readLong();
        this.totalDis = in.readDouble();
        this.flag = in.readLong();
        this.count = in.readInt();
        this.bdA = in.readDouble();
        this.bdD = in.readFloat();
        this.bdG = in.readInt();
        this.bdS = in.readFloat();
        this.state = in.readInt();
        this.stepDistance = in.readDouble();
        this.gLng = in.readDouble();
        this.gLat = in.readDouble();
        this.validTime = in.readLong();
        this.validDis = in.readDouble();
        this.queueNum = in.readInt();
        this.ra = in.readString();
        this.im = in.readString();
        this.locationId = in.readString();
        this.coorType = in.readString();
        this.mp = in.readString();
        this.dtr = in.readDouble();
    }
}
