package lab7.task2;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.observables.ConnectableObservable;

import java.util.concurrent.TimeUnit;

public class Task2_2 {

    public static void main(String[] args) throws Exception {

        System.out.println("=== ХОЛОДНИЙ OBSERVABLE ===");

        Observable<String> cold = Observable.just(
                "Динамо 2:1 Шахтар",
                "Шахтар 3:0 Металіст",
                "Дніпро 1:1 Карпати",
                "Зоря 2:0 Ворскла",
                "Чорноморець 0:1 Полісся"
        );

        cold.subscribe(match ->
                System.out.println("[Fan 1] " + match));

        System.out.println();

        cold.subscribe(match ->
                System.out.println("[Fan 2] " + match));

        System.out.println("\n=== ГАРЯЧИЙ OBSERVABLE ===");

        ConnectableObservable<Long> hot =
                Observable.interval(1, TimeUnit.SECONDS)
                        .take(5)
                        .publish();

        hot.subscribe(i ->
                System.out.println("[Fan 1] Матч #" + (i + 1)));

        hot.connect();

        Thread.sleep(2000);

        hot.subscribe(i ->
                System.out.println("[Fan 2] Матч #" + (i + 1)));

        Thread.sleep(7000);
    }
}