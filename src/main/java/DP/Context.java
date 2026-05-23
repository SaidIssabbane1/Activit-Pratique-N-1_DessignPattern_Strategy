package DP;

public class Context {

    private Strategy strategy=new DefaultStrategyImpl();
    public void effectuerOperation(){
        System.out.println("**********");
        strategy.effectuerOperation();


}

public void setStrategy(Strategy strategy){
        this.strategy = strategy;
}
}