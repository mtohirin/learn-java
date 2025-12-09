package ex_oop.data;

import java.util.Objects;

public class Produck {
    public String name;
    public int price;

    public Produck (String name, int price){
         this.name = name;
         this.price = price;
     }
     public String toString(){
         return "Product name : " + name + ", Price :" + price;
     }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Produck produck = (Produck) o;
        return price == produck.price && Objects.equals(name, produck.name);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(name);
        result = 31 * result + price;
        return result;
    }
}
