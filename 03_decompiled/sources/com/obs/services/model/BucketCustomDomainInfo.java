package com.obs.services.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class BucketCustomDomainInfo extends HeaderResponse {
    private List<Domains> domains;

    public static class Domains {
        private Date createTime;
        private String domainName;

        public Domains(String str, Date date) {
            this.domainName = str;
            this.createTime = date;
        }

        public Date getCreateTime() {
            return this.createTime;
        }

        public String getDomainName() {
            return this.domainName;
        }

        public void setCreateTime(Date date) {
            this.createTime = date;
        }

        public void setDomainName(String str) {
            this.domainName = str;
        }

        public String toString() {
            return "Domains [domainName=" + this.domainName + ", createTime=" + this.createTime + "]";
        }
    }

    public Domains addDomain(String str, Date date) {
        Domains domains = new Domains(str, date);
        getDomains().add(domains);
        return domains;
    }

    public List<Domains> getDomains() {
        if (this.domains == null) {
            this.domains = new ArrayList();
        }
        return this.domains;
    }

    @Override // com.obs.services.model.HeaderResponse
    public String toString() {
        return "BucketCustomDomainInfo [domains=" + Arrays.toString(getDomains().toArray()) + "]";
    }
}
