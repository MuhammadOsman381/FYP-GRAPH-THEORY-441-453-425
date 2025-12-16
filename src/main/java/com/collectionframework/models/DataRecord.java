package com.collectionframework.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single record from a CSV file with multiple fields.
 */
public class DataRecord {
    private List<String> fields;
    
    public DataRecord() {
        this.fields = new ArrayList<>();
    }
    
    public DataRecord(List<String> fields) {
        this.fields = new ArrayList<>(fields);
    }
    
    public void addField(String field) {
        fields.add(field);
    }
    
    public String getField(int index) {
        if (index >= 0 && index < fields.size()) {
            return fields.get(index);
        }
        return null;
    }
    
    public List<String> getFields() {
        return new ArrayList<>(fields);
    }
    
    public int getFieldCount() {
        return fields.size();
    }
    
    public String getFirstField() {
        return fields.isEmpty() ? null : fields.get(0);
    }
    
    public String getLastField() {
        return fields.isEmpty() ? null : fields.get(fields.size() - 1);
    }
    
    @Override
    public String toString() {
        return String.join(", ", fields);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DataRecord that = (DataRecord) obj;
        return fields.equals(that.fields);
    }
    
    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}

