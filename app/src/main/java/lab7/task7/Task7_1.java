package lab7.task7;

import io.reactivex.rxjava3.core.Observable;

public class Task7_1 {

    public static void main(String[] args) {

        Observable<String> currencyService =
                Observable.create(emitter -> {

                    emitter.onNext("USD -> UAH: 41.50");
                    emitter.onNext("EUR -> UAH: 44.20");

                    emitter.onError(
                            new RuntimeException(
                                    "Сервіс тимчасово недоступний"
                            )
                    );
                });

        currencyService
                .onErrorReturn(error ->
                        "Використовується кешований курс: USD -> UAH: 41.00"
                )
                .subscribe(System.out::println);
    }
}