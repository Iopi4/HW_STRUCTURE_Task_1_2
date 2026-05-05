package ru.netology.service;

public class CustomsService {

   static final int DUTY_RATE = 100;

     public static int calculateCustoms(int price, int weight){
        double dutyPrice = (double) price/100; //Пошлина за цену равна 1 копейка за каждый рубль цены товара
        int dutyWeight = weight * DUTY_RATE; //пошлина за вес равна 100 рублей за каждый килограмм товара
        return (int)dutyPrice + dutyWeight;
    }
}
