public class Client
{
    public void MakeSandwich(SandwichBuilder sandwichBuilder)
    {
        sandwichBuilder.AddBread("Bread");
        sandwichBuilder.AddMeat();
        sandwichBuilder.AddCheese();
        sandwichBuilder.AddTomato();
        sandwichBuilder.AddKetchup();

        Sandwich sandwich = sandwichBuilder.Build();

        System.out.println(sandwich.getInfo());}
}
