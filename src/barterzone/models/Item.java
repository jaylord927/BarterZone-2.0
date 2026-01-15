package barterzone.models;

public class Item {
    private int itemId;
    private String name;
    private String brand;
    private String condition;
    private String dateBought;
    private String description;
    private int traderId;
    
    public Item() {}
    
    public Item(int itemId, String name, String brand, String condition, 
                String dateBought, String description, int traderId) {
        this.itemId = itemId;
        this.name = name;
        this.brand = brand;
        this.condition = condition;
        this.dateBought = dateBought;
        this.description = description;
        this.traderId = traderId;
    }
    
    // Getters and setters
    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    
    public String getDateBought() { return dateBought; }
    public void setDateBought(String dateBought) { this.dateBought = dateBought; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public int getTraderId() { return traderId; }
    public void setTraderId(int traderId) { this.traderId = traderId; }
}