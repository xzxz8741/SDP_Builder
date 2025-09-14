public class Sandwich {
    private String bread;
    private Boolean hasMeat;
    private Boolean hasCheese;
    private Boolean hasTomato;
    private Boolean hasKetchup;
    private Boolean hasMayonnaise;

    public String getBread() {
        return bread;
    }
    //вот   
    public void setBread(String bread) {
        this.bread = bread;
    }

    public Boolean getHasMeat() {
        return hasMeat;
    }

    public void setHasMeat(Boolean hasMeat) {
        this.hasMeat = hasMeat;
    }

    public Boolean getHasCheese() {
        return hasCheese;
    }

    public void setHasCheese(Boolean hasCheese) {
        this.hasCheese = hasCheese;
    }

    public Boolean getHasTomato() {
        return hasTomato;
    }

    public void setHasTomato(Boolean hasTomato) {
        this.hasTomato = hasTomato;
    }

    public Boolean getHasKetchup() {
        return hasKetchup;
    }

    public void setHasKetchup(Boolean hasKetchup) {
        this.hasKetchup = hasKetchup;
    }

    public Boolean getHasMayonnaise() {
        return hasMayonnaise;
    }

    public void setHasMayonnaise(Boolean hasMayonnaise) {
        this.hasMayonnaise = hasMayonnaise;
    }

    public String getInfo(){
        return "Bread: " + bread + "\n"+
                "Meat: " + hasMeat + "\n"+
                "Cheese: " + hasCheese + "\n"+
                "Ketchup: " + hasKetchup + "\n"+
                "Mayonnaise: " + hasMayonnaise + "\n";
    }
}
