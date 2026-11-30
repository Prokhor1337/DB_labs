package ua.duikt.workshop.model;

public class DeviceType {
    private int typeId;
    private String typeName;
    private String description;

    public DeviceType() {}

    public DeviceType(int typeId, String typeName, String description) {
        this.typeId = typeId;
        this.typeName = typeName;
        this.description = description;
    }

    public DeviceType(String typeName, String description) {
        this.typeName = typeName;
        this.description = description;
    }

    public int getTypeId() { return typeId; }
    public void setTypeId(int typeId) { this.typeId = typeId; }

    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return String.format("ID: %-3d | Тип: %-15s | Опис: %s",
                typeId, typeName, (description != null ? description : "-"));
    }
}
