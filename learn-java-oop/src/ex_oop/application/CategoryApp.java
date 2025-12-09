package ex_oop.application;

import ex_oop.data.Category;

import java.util.Locale;

public class CategoryApp {
    static void main() {
        Category category = new Category();
        category.setId("ID");
        category.setId(null);
        System.out.println(category.getId());
    }
}
