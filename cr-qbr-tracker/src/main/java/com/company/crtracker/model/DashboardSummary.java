package com.company.crtracker.model;

public class DashboardSummary {

    private int totalCrs;
    private int crsInDesign;
    private int crsInDevelopment;
    private int crsInSit;
    private int crsInUat;
    private int crsCompletedOrLive;
    private int crsOnHold;

    public int getTotalCrs() { return totalCrs; }
    public void setTotalCrs(int totalCrs) { this.totalCrs = totalCrs; }

    public int getCrsInDesign() { return crsInDesign; }
    public void setCrsInDesign(int crsInDesign) { this.crsInDesign = crsInDesign; }

    public int getCrsInDevelopment() { return crsInDevelopment; }
    public void setCrsInDevelopment(int crsInDevelopment) { this.crsInDevelopment = crsInDevelopment; }

    public int getCrsInSit() { return crsInSit; }
    public void setCrsInSit(int crsInSit) { this.crsInSit = crsInSit; }

    public int getCrsInUat() { return crsInUat; }
    public void setCrsInUat(int crsInUat) { this.crsInUat = crsInUat; }

    public int getCrsCompletedOrLive() { return crsCompletedOrLive; }
    public void setCrsCompletedOrLive(int crsCompletedOrLive) { this.crsCompletedOrLive = crsCompletedOrLive; }

    public int getCrsOnHold() { return crsOnHold; }
    public void setCrsOnHold(int crsOnHold) { this.crsOnHold = crsOnHold; }
}
