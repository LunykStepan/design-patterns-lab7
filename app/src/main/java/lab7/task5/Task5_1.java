package lab7.task5;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.schedulers.Schedulers;

public class Task5_1 {

    public static void main(String[] args) throws Exception {

        Observable<String> images = Observable.just(
                "photo_1.jpg",
                "photo_2.jpg",
                "photo_3.jpg"
        );

        images
                .subscribeOn(Schedulers.io())

                .map(image -> {
                    System.out.println(
                            "[" + Thread.currentThread().getName() +
                                    "] [ЗАВАНТ] " + image
                    );

                    Thread.sleep(1000);

                    return image;
                })

                .observeOn(Schedulers.computation())

                .map(image -> {

                    System.out.println(
                            "[" + Thread.currentThread().getName() +
                                    "] [СТИСК] " + image
                    );

                    Thread.sleep(500);

                    return image;
                })

                .observeOn(Schedulers.trampoline())

                .subscribe(image ->
                        System.out.println(
                                "[" + Thread.currentThread().getName() +
                                        "] [ФОТО] " + image
                        ));

        Thread.sleep(10000);
    }
}