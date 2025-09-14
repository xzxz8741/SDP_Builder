public class SandwichBuilder implements IBuilder {

    private Sandwich sandwich =  new Sandwich();

    @Override
    public void AddBread(String bread) {
      sandwich.setBread(bread);
        return ;
    }

    @Override
    public void AddMeat() {
      sandwich.setHasMeat(true);
        return ;
    }

    @Override
    public void AddCheese() {
       sandwich.setHasCheese(true);
        return ;
    }

    @Override
    public void AddTomato() {
      sandwich.setHasTomato(true);
        return ;
    }

    @Override
    public void AddKetchup() {
       sandwich.setHasKetchup(true);
        return ;
    }

    @Override
    public void AddMayonnaise() {
        sandwich.setHasMayonnaise(true);
        return ;
    }
    public Sandwich Build(){
        return sandwich;
    }
}
