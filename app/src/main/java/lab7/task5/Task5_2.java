package lab7.task5;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.schedulers.Schedulers;

import java.util.Arrays;
import java.util.List;

public class Task5_2 {

    record ServiceCall(String serviceName, int delayMs) {}

    public static void main(String[] args) throws Exception {

        List<ServiceCall> services = Arrays.asList(
                new ServiceCall("UserService", 800),
                new ServiceCall("OrderService", 1200),
                new ServiceCall("RecommendationService", 600)
        );

        System.out.println("=== ПОСЛІДОВНО ===");

        long start1 = System.currentTimeMillis();

        Observable.fromIterable(services)
                .concatMap(service ->

                        Observable.just(service)
                                .delay(service.delayMs(),
                                        java.util.concurrent.TimeUnit.MILLISECONDS)

                                .doOnNext(s ->
                                        System.out.println(
                                                "(+) " + s.serviceName()
                                                        + " відповів за "
                                                        + s.delayMs() + " мс"
                                        )
                                )
                )
                .blockingSubscribe();

        long end1 = System.currentTimeMillis();

        System.out.println(
                "Загальний час: "
                        + (end1 - start1) + " мс"
        );

        System.out.println("\n=== ПАРАЛЕЛЬНО ===");

        long start2 = System.currentTimeMillis();

        Observable.fromIterable(services)

                .flatMap(service ->

                        Observable.just(service)

                                .subscribeOn(Schedulers.io())

                                .delay(service.delayMs(),
                                        java.util.concurrent.TimeUnit.MILLISECONDS)

                                .doOnNext(s ->
                                        System.out.println(
                                                "[" + Thread.currentThread().getName() + "] "
                                                        + s.serviceName()
                                                        + " відповів за "
                                                        + s.delayMs() + " мс"
                                        )
                                )
                )
                .blockingSubscribe();

        long end2 = System.currentTimeMillis();

        System.out.println(
                "Загальний час (паралельно): "
                        + (end2 - start2) + " мс"
        );
    }
}