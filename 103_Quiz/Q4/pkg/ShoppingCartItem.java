package pkg;
import java.util.*;

public class ShoppingCartItem {
private String food;
private double cost;
private int num;
public ShoppingCartItem(){
     food = "nothing";
     cost = 0.0;
     num = 0;
}
public ShoppingCartItem(String a, double b, int c){
    food = a;
    cost = b;
    num = c;
}
public void cartToString(){
        System.out.println("You have " + num + " of " + food + " for " + cost + " each.");
}
public String getItemName(){
       return food;
}
public int getQuantity(){
       return num;
}
public double getTotalCost(){
       return num*cost;
}
public double getTotalWithTax(){
    return ((num*cost)*0.12)+(num*cost);
}
public double quantityToCostCalculator(int a){
    return a*cost;
}
public boolean compareItemCost(totalcost(a)){
    if(cost < totalcost(a)){
        return true;
    }
    else{
        return false;
    }
}
}

