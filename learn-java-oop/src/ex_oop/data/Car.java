package ex_oop.data;

public interface Car extends GetBrand, IsMaintenance{
    void drive();

    int getTier();

   default boolean isBig(){
       return false;
   }
}
