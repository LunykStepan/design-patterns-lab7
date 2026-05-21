package lab7.task3;

import io.reactivex.rxjava3.core.Observable;

import java.util.Arrays;
import java.util.List;

public class Task3_2 {

    record FoodOrder(String orderId, List<String> items) {}

    public static void main(String[] args) {

        List<FoodOrder> orders = Arrays.asList(
                new FoodOrder("ZAM-01",
                        Arrays.asList("Піца Маргарита", "Кола 0.5л")),

                new FoodOrder("ZAM-02",
                        Arrays.asList("Борщ", "Вареники", "Компот")),

                new FoodOrder("ZAM-03",
                        Arrays.asList("Суші-сет 20шт", "Місо-суп"))
        );

        Observable.fromIterable(orders)
                .flatMap(order ->
                        Observable.fromIterable(order.items()))
                .subscribe(item ->
                        System.out.println(">> " + item));
    }
}