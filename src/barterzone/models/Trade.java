package barterzone.models;

import java.sql.Timestamp;

public class Trade {
    private int tradeId;
    private int offerTraderId;
    private int targetTraderId;
    private int offerItemId;
    private int targetItemId;
    private String status;
    private Timestamp dateRequested;
    
    public Trade() {}
    
    public Trade(int tradeId, int offerTraderId, int targetTraderId, 
                 int offerItemId, int targetItemId, String status, Timestamp dateRequested) {
        this.tradeId = tradeId;
        this.offerTraderId = offerTraderId;
        this.targetTraderId = targetTraderId;
        this.offerItemId = offerItemId;
        this.targetItemId = targetItemId;
        this.status = status;
        this.dateRequested = dateRequested;
    }
    
    // Getters and setters
    public int getTradeId() { return tradeId; }
    public void setTradeId(int tradeId) { this.tradeId = tradeId; }
    
    public int getOfferTraderId() { return offerTraderId; }
    public void setOfferTraderId(int offerTraderId) { this.offerTraderId = offerTraderId; }
    
    public int getTargetTraderId() { return targetTraderId; }
    public void setTargetTraderId(int targetTraderId) { this.targetTraderId = targetTraderId; }
    
    public int getOfferItemId() { return offerItemId; }
    public void setOfferItemId(int offerItemId) { this.offerItemId = offerItemId; }
    
    public int getTargetItemId() { return targetItemId; }
    public void setTargetItemId(int targetItemId) { this.targetItemId = targetItemId; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public Timestamp getDateRequested() { return dateRequested; }
    public void setDateRequested(Timestamp dateRequested) { this.dateRequested = dateRequested; }
}