package lab7.task6;

import io.reactivex.rxjava3.core.BackpressureStrategy;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.schedulers.Schedulers;

import java.util.concurrent.atomic.AtomicInteger;

public class Task6_2 {

    public static void main(String[] args) throws Exception {

        System.out.println("=== BUFFER ===");

        Observable<String> events = Observable.fromArray(
            "LOGIN:user1", "CLICK:btn_buy", "VIEW:product_42",
            "LOGIN:user2", "LOGOUT:user1", "CLICK:btn_cart",
            "VIEW:product_7", "LOGIN:user3", "CLICK:btn_pay",
            "LOGOUT:user2", "LOGIN:user4", "VIEW:product_1"
        );

        AtomicInteger batch = new AtomicInteger(1);
        AtomicInteger totalEvents = new AtomicInteger(0);

        events
            .buffer(5)
            .subscribe(list -> {
                totalEvents.addAndGet(list.size());
                System.out.println("[DB] Batch INSERT #" + batch.getAndIncrement() + ": " + list);
            }, Throwable::printStackTrace, () -> {
                System.out.println("(+) Збережено подій: " + totalEvents.get());
            });

        System.out.println("\n=== FLOWABLE DROP ===");

        AtomicInteger processed = new AtomicInteger();
        AtomicInteger dropped = new AtomicInteger();

        Flowable.create(emitter -> {
            for (int i = 1; i <= 1000; i++) {
                if (emitter.requested() > 0) {
                    emitter.onNext(i);
                } else {
                    dropped.incrementAndGet();
                }
            }
            emitter.onComplete();
        }, BackpressureStrategy.DROP)
        .observeOn(Schedulers.io())
        .subscribe(item -> {
            processed.incrementAndGet();
            Thread.sleep(10); // Повільна обробка
        });

        // Очікуємо завершення асинхронного потоку Flowable перед виведенням фінального звіту
        Thread.sleep(5000);

        System.out.println("\n=== ЗВІТ ПО FLOWABLE ===");
        System.out.println("[ЗВІТ] Оброблено: " + processed.get());
        System.out.println("[ЗВІТ] Відкинуто: " + dropped.get());
        System.out.println("(!) Стратегія DROP: частину елементів втрачено");
    }
}