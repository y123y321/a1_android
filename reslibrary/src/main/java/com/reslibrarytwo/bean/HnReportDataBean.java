package com.reslibrarytwo.bean;

/**
 */

public class HnReportDataBean {
    private String typeId;
    private String typeName;
    private boolean isSelect;

    public HnReportDataBean(String typeName, boolean isSelect) {
        this.typeName = typeName;
        this.isSelect = isSelect;
    }

    public HnReportDataBean(String typeId, String typeName, boolean isSelect) {
        this.typeId = typeId;
        this.typeName = typeName;
        this.isSelect = isSelect;
    }

    public String getTypeId() {
        return typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public boolean isSelect() {
        return isSelect;
    }

    public void setSelect(boolean select) {
        isSelect = select;
    }
}
