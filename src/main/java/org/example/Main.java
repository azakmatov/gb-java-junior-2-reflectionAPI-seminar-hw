package org.example;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Получаем объект класса String
            Class<?> stringClass = String.class;

            // Получаем все методы класса String
            List<Method> methods = List.of(stringClass.getDeclaredMethods());
            List<String> distinctMethods = new ArrayList<>();

            // Выводим имя каждого метода
            System.out.println("Методы класса String:");
            int i = 0;
            for (Method method : methods) {
                if(!distinctMethods.contains(method.getName())) {
                    distinctMethods.add(method.getName());
                    i++;
                    System.out.println(i + ". " + method.getName());
                }
            }
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }
}