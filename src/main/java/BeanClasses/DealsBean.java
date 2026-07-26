package BeanClasses;

public class DealsBean {
    String did,pid,sname,smob,bname,bmob,famt,dealDate,registryDate,commission,status;

    public DealsBean(String did, String pid, String sname, String smob, String bname, String bmob, String famt, String dealDate, String registryDate, String commission, String status) {
        this.did = did;
        this.pid = pid;
        this.sname = sname;
        this.smob = smob;
        this.bname = bname;
        this.bmob = bmob;
        this.famt = famt;
        this.dealDate = dealDate;
        this.registryDate = registryDate;
        this.commission = commission;
        this.status = status;
    }

    public String getDid() {
        return did;
    }

    public void setDid(String did) {
        this.did = did;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public String getSmob() {
        return smob;
    }

    public void setSmob(String smob) {
        this.smob = smob;
    }

    public String getBname() {
        return bname;
    }

    public void setBname(String bname) {
        this.bname = bname;
    }

    public String getBmob() {
        return bmob;
    }

    public void setBmob(String bmob) {
        this.bmob = bmob;
    }

    public String getFamt() {
        return famt;
    }

    public void setFamt(String famt) {
        this.famt = famt;
    }

    public String getDealDate() {
        return dealDate;
    }

    public void setDealDate(String dealDate) {
        this.dealDate = dealDate;
    }

    public String getRegistryDate() {
        return registryDate;
    }

    public void setRegistryDate(String registryDate) {
        this.registryDate = registryDate;
    }

    public String getCommission() {
        return commission;
    }

    public void setCommission(String commission) {
        this.commission = commission;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
