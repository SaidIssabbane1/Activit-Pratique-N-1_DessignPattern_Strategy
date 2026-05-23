package DP;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        Context context = new Context();
        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.println("saisir votre strategie :");
            String strategieClassName = scanner.nextLine();
            Strategy strategy =(Strategy) Class.forName(strategieClassName).newInstance();
            context.setStrategy(strategy);
            context.effectuerOperation();
        }


    }
}