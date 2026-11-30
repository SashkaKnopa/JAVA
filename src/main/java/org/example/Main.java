package org.example;

public class Main {

    public static void main(String[] args) {
        double pricePerUnit = 100.36; // цена одной единицы товара
        double weightPerUnit = 6.3;  // вес одной единицы в килограммах
        int quantity = 2;            // количество единиц
        boolean hasDiscount = true;   // есть ли льгота на пошлину

        double goodsPrice = calcGoodsPrice (pricePerUnit,quantity);
        double totalWeightKg = calcTotalWeightKg (weightPerUnit,quantity);
        double discount = calcDiscount (goodsPrice,hasDiscount);
        double dutyPrice = calcDuty (goodsPrice,hasDiscount);
        double deliveryPrice = calcDelivery (totalWeightKg);
        double totalPrice = calcTotalPrice (goodsPrice, discount, dutyPrice, deliveryPrice);

        System.out.println("Goods cost: " + goodsPrice);
        System.out.println("Customs duty: " + dutyPrice);
        System.out.println("Discount: " + discount); //String.format(Locale.US, "%.2f", discount), чтобы обрезать +импорт класса
        System.out.println("Delivery cost: " + deliveryPrice);
        System.out.println("Total to pay: " + totalPrice);
    }

    static double  calcGoodsPrice (double pricePerUnit, int quantity) {
            return pricePerUnit * quantity;
        }

    static double  calcTotalWeightKg (double weightPerUnit, int quantity) {
        return weightPerUnit * quantity;
    }

    static double  calcDiscount (double goodsPrice, boolean hasDiscount) {
        if (hasDiscount && goodsPrice > 50) {
            return goodsPrice * 0.1;
        }
        return 0;
    }

    static double  calcDuty (double goodsPrice, boolean hasDiscount) {
         if (!hasDiscount && goodsPrice > 100) {
            return goodsPrice * 0.1;
        }
            return 0;
    }

    static double  calcDelivery (double totalWeightKg) {
        if (totalWeightKg > 0 && totalWeightKg <= 2) {
            return 5;
        } else if (totalWeightKg > 2) {
            return 12;
        }
            return 0;
    }

    static double  calcTotalPrice (double goodsPrice, double discount, double dutyPrice, double deliveryPrice ) {
         return goodsPrice + dutyPrice + deliveryPrice - discount;
    }
}

