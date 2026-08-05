package com.company.crtracker.model;

public class ReportCount {

    private String label;
    private String group1;
    private String group2;
    private int count;

    public ReportCount() {}

    public ReportCount(String label, int count) {
        this.label = label;
        this.count = count;
    }

    public ReportCount(String group1, String group2, String label, int count) {
        this.group1 = group1;
        this.group2 = group2;
        this.label = label;
        this.count = count;
    }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public String getGroup1() { return group1; }
    public void setGroup1(String group1) { this.group1 = group1; }

    public String getGroup2() { return group2; }
    public void setGroup2(String group2) { this.group2 = group2; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }
}
