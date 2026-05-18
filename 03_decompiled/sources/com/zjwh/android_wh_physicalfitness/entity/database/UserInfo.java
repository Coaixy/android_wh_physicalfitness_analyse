package com.zjwh.android_wh_physicalfitness.entity.database;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.baidu.mobads.sdk.api.ArticleInfo;
import com.baidu.mobads.sdk.internal.ay;
import com.google.gson.annotations.SerializedName;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.zjwh.android_wh_physicalfitness.R;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "user_info")
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class UserInfo {

    @Column(name = "accountBinding")
    private Integer accountBinding;

    @Column(name = "activateEmail")
    private boolean activateEmail;

    @Column(name = PushConstants.SUB_ALIAS_STATUS_NAME)
    private String alias;

    @SerializedName(alternate = {"bicon"}, value = "bIcon")
    @Column(name = "bIcon")
    private String bIcon;

    @Column(name = "bindingQQ")
    private boolean bindingQQ;

    @Column(name = "bingingWechat")
    private boolean bindingWechat;

    @Column(name = "campusId")
    private String campusId;

    @Column(name = "campusName")
    private String campusName;

    @Column(name = "canUploadVideo")
    private boolean canUploadVideo;

    @Column(name = "classId")
    private int classId;

    @Column(name = "completeType")
    private int completeType;

    @Column(name = "depart")
    private String depart;

    @Column(name = "departmentId")
    private int departmentId;

    @Column(name = "departmentSecret")
    private int departmentSecret;

    @Column(name = "email")
    private String email;
    private long endTime;

    @Column(name = "enrollmentYear")
    private int enrollmentYear;
    private boolean given;

    @Column(name = "grade")
    private String grade;

    @Column(name = "gradeClass")
    private String gradeClass;

    @Column(name = "hasEnum")
    private boolean hasEnum;

    @Nullable
    private String headPendantUrl;

    @Column(name = "height")
    private float height;

    @Nullable
    private String homePicture;

    @Column(name = "icon")
    private String icon;

    @Column(name = "infoComplete")
    private boolean infoComplete;

    @Column(name = ay.b)
    private boolean logout;

    @Column(name = "name")
    private String name;

    @Column(name = "nameSecret")
    private int nameSecret;

    @Column(name = "nick")
    private String nick;

    @Column(name = "nickname")
    private String nickname;
    private boolean privilegeUser;

    @Column(name = "psign")
    private String psign;

    @Column(name = "psw")
    private String psw;

    @Column(name = "registed")
    private boolean registed;

    @Column(name = "role")
    private int role;
    private String roleName;

    @Column(name = "showClassEnum")
    private boolean showClassEnum;

    @Nullable
    private Boolean specialUser;
    private long startTime;

    @Column(name = "talent")
    private boolean talent;

    @Column(name = "timestamp")
    private long timestamp;

    @Column(name = "token")
    private String token;

    @Column(autoGen = false, isId = true, name = "uid")
    private int uid;

    @Column(name = "unid")
    private int unid;

    @Column(name = "userTag")
    private String userTag;

    @Column(name = "username")
    private String username;

    @Column(name = "yearSecret")
    private int yearSecret;

    @Column(name = ArticleInfo.USER_SEX)
    private int sex = -1;

    @Column(name = "weight")
    private float weight = 0.0f;

    @Column(name = "adVisible")
    private boolean adVisible = false;

    @Column(name = "recommendEnable")
    private boolean recommendEnable = false;
    private boolean creationEnable = false;
    private boolean isDialogShowEnable = false;

    public Integer getAccountBinding() {
        Integer num = this.accountBinding;
        return Integer.valueOf(num == null ? 2 : num.intValue());
    }

    public String getAlias() {
        return this.alias;
    }

    public String getCampusId() {
        return this.campusId;
    }

    public String getCampusName() {
        return this.campusName;
    }

    public int getClassId() {
        return this.classId;
    }

    public int getCompleteType() {
        return this.completeType;
    }

    public String getDepart() {
        return this.depart;
    }

    public int getDepartmentId() {
        return this.departmentId;
    }

    public int getDepartmentSecret() {
        return this.departmentSecret;
    }

    public String getEmail() {
        return this.email;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public int getEnrollmentYear() {
        return this.enrollmentYear;
    }

    public String getGrade() {
        return this.grade;
    }

    public String getGradeClass() {
        return this.gradeClass;
    }

    @Nullable
    public String getHeadPendantUrl() {
        return this.headPendantUrl;
    }

    public float getHeight() {
        return this.height;
    }

    @Nullable
    public String getHomePicture() {
        return this.homePicture;
    }

    public String getIcon() {
        return userIcon();
    }

    public String getName() {
        return this.name;
    }

    public int getNameSecret() {
        return this.nameSecret;
    }

    public String getNick() {
        String str = this.nick;
        return str == null ? "" : str;
    }

    public String getNickname() {
        String str = this.nickname;
        return str == null ? "" : str;
    }

    public String getPsign() {
        return this.psign;
    }

    public String getPsw() {
        return this.psw;
    }

    public int getRole() {
        return this.role;
    }

    public String getRoleName() {
        return this.roleName;
    }

    public int getSex() {
        return this.sex;
    }

    @Nullable
    public Boolean getSpecialUser() {
        return this.specialUser;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public String getToken() {
        return this.token;
    }

    public int getUid() {
        return this.uid;
    }

    public int getUnid() {
        return this.unid;
    }

    public String getUserTag() {
        return this.userTag;
    }

    public String getUsername() {
        String str = this.username;
        return str == null ? "" : str;
    }

    public float getWeight() {
        return this.weight;
    }

    public int getYearSecret() {
        return this.yearSecret;
    }

    public String getbIcon() {
        return this.bIcon;
    }

    public boolean isActivateEmail() {
        return this.activateEmail;
    }

    public boolean isAdVisible() {
        return this.adVisible;
    }

    public boolean isBindingQQ() {
        return this.bindingQQ;
    }

    public boolean isBindingWechat() {
        return this.bindingWechat;
    }

    public boolean isCanUploadVideo() {
        return this.canUploadVideo;
    }

    public boolean isCreationEnable() {
        return this.creationEnable;
    }

    public boolean isDialogShowEnable() {
        return this.isDialogShowEnable;
    }

    public boolean isGiven() {
        return this.given;
    }

    public boolean isHasEnum() {
        return this.hasEnum;
    }

    public boolean isHasGrade() {
        String str = this.grade;
        return (str == null || str.equals("") || this.grade.equals("-1") || this.grade.equals("0")) ? false : true;
    }

    public boolean isInfoComplete() {
        return this.infoComplete;
    }

    public boolean isLogout() {
        return this.logout;
    }

    public boolean isPrivilegeUser() {
        return this.privilegeUser;
    }

    public boolean isRecommendEnable() {
        return this.recommendEnable;
    }

    public boolean isRegisted() {
        return this.registed;
    }

    public boolean isShowClassEnum() {
        return this.showClassEnum;
    }

    public boolean isTalent() {
        return this.talent;
    }

    public Object obtainHeader() {
        return TextUtils.isEmpty(this.icon) ? this.sex == 1 ? Integer.valueOf(R.drawable.avatar_male_3) : Integer.valueOf(R.drawable.avatar_male_2) : this.icon;
    }

    public void setAccountBinding(Integer accountBinding) {
        this.accountBinding = accountBinding;
    }

    public void setActivateEmail(boolean activateEmail) {
        this.activateEmail = activateEmail;
    }

    public void setAdVisible(boolean adVisible) {
        this.adVisible = adVisible;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public void setBindingQQ(boolean bindingQQ) {
        this.bindingQQ = bindingQQ;
    }

    public void setBindingWechat(boolean bindingWechat) {
        this.bindingWechat = bindingWechat;
    }

    public void setCampusId(String campusId) {
        this.campusId = campusId;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public void setCanUploadVideo(boolean canUploadVideo) {
        this.canUploadVideo = canUploadVideo;
    }

    public void setClassId(int classId) {
        this.classId = classId;
    }

    public void setCompleteType(int completeType) {
        this.completeType = completeType;
    }

    public void setCreationEnable(boolean creationEnable) {
        this.creationEnable = creationEnable;
    }

    public void setDepart(String depart) {
        this.depart = depart;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public void setDepartmentSecret(int departmentSecret) {
        this.departmentSecret = departmentSecret;
    }

    public void setDialogShowEnable(boolean dialogShowEnable) {
        this.isDialogShowEnable = dialogShowEnable;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public void setEnrollmentYear(int enrollmentYear) {
        this.enrollmentYear = enrollmentYear;
    }

    public void setGiven(boolean given) {
        this.given = given;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public void setGradeClass(String gradeClass) {
        this.gradeClass = gradeClass;
    }

    public void setHasEnum(boolean hasEnum) {
        this.hasEnum = hasEnum;
    }

    public void setHeadPendantUrl(@Nullable String headPendantUrl) {
        this.headPendantUrl = headPendantUrl;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public void setHomePicture(@Nullable String homePicture) {
        this.homePicture = homePicture;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setInfoComplete(boolean infoComplete) {
        this.infoComplete = infoComplete;
    }

    public void setLogout(boolean logout) {
        this.logout = logout;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNameSecret(int nameSecret) {
        this.nameSecret = nameSecret;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setPrivilegeUser(boolean privilegeUser) {
        this.privilegeUser = privilegeUser;
    }

    public void setPsign(String psign) {
        this.psign = psign;
    }

    public void setPsw(String psw) {
        this.psw = psw;
    }

    public void setRecommendEnable(boolean recommendEnable) {
        this.recommendEnable = recommendEnable;
    }

    public void setRegisted(boolean registed) {
        this.registed = registed;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public void setShowClassEnum(boolean showClassEnum) {
        this.showClassEnum = showClassEnum;
    }

    public void setSpecialUser(Boolean specialUser) {
        this.specialUser = specialUser;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setTalent(boolean talent) {
        this.talent = talent;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUnid(int unid) {
        this.unid = unid;
    }

    public void setUserTag(String userTag) {
        this.userTag = userTag;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public void setYearSecret(int yearSecret) {
        this.yearSecret = yearSecret;
    }

    public void setbIcon(String bIcon) {
        this.bIcon = bIcon;
    }

    public String toString() {
        return "UserInfo{campusId='" + this.campusId + "', depart='" + this.depart + "', icon='" + this.icon + "', name='" + this.name + "', nick='" + this.nick + "', nickname='" + this.nickname + "', psign='" + this.psign + "', sex=" + this.sex + ", uid=" + this.uid + ", unid=" + this.unid + ", username='" + this.username + "', timestamp=" + this.timestamp + ", token='" + this.token + "', psw='" + this.psw + "', logout=" + this.logout + ", registed=" + this.registed + ", role=" + this.role + ", enrollmentYear=" + this.enrollmentYear + ", alias='" + this.alias + "', userTag='" + this.userTag + "', nameSecret=" + this.nameSecret + ", departmentSecret=" + this.departmentSecret + ", yearSecret=" + this.yearSecret + ", campusName='" + this.campusName + "', bIcon='" + this.bIcon + "', infoComplete=" + this.infoComplete + ", completeType=" + this.completeType + ", departmentId=" + this.departmentId + ", hasEnum=" + this.hasEnum + ", height=" + this.height + ", weight=" + this.weight + ", gradeClass='" + this.gradeClass + "', classId=" + this.classId + ", showClassEnum=" + this.showClassEnum + ", talent=" + this.talent + ", canUploadVideo=" + this.canUploadVideo + ", bindingWechat=" + this.bindingWechat + ", bindingQQ=" + this.bindingQQ + ", activateEmail=" + this.activateEmail + ", email='" + this.email + "', grade='" + this.grade + "', adVisible=" + this.adVisible + ", recommendEnable=" + this.recommendEnable + ", accountBinding=" + this.accountBinding + ", specialUser=" + this.specialUser + ", roleName='" + this.roleName + "', creationEnable=" + this.creationEnable + ", isDialogShowEnable=" + this.isDialogShowEnable + ", homePicture='" + this.homePicture + "', privilegeUser=" + this.privilegeUser + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", headPendantUrl='" + this.headPendantUrl + "', given=" + this.given + '}';
    }

    public String userIcon() {
        return this.icon.replace("gxapp-vedio.oss-cn-qingdao.aliyuncs.com", "gxapp-vedio.iydsj.com").replace("gxapp-vedio.obs.cn-east-3.myhuaweicloud.com", "gxapp-vedio.iydsj.com");
    }
}
