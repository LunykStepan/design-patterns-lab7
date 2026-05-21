package lab7.task6;

import io.reactivex.rxjava3.core.Observable;

import java.util.concurrent.TimeUnit;

public class Task6_1 {

    public static void main(String[] args) throws Exception {

        Observable<String> keystrokes =
                Observable.create(emitter -> {

                    String[] inputs = {
                            "К",
                            "Ки",
                            "Киї",
                            "Київ",
                            "Київ ",
                            "Київ К",
                            "Київ Ки"
                    };

                    long[] delays = {
                            50, 80, 120, 100, 400, 60, 350
                    };

                    for (int i = 0; i < inputs.length; i++) {

                        Thread.sleep(delays[i]);

                        emitter.onNext(inputs[i]);
                    }

                    emitter.onComplete();
                });

        keystrokes
                .debounce(300, TimeUnit.MILLISECONDS)
                .subscribe(value ->
                        System.out.println(
                                "[ПОШУК] Запит до API: \"" + value + "\""
                        ));

        Thread.sleep(3000);
    }
}