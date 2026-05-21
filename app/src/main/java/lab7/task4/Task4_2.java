package lab7.task4;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;

public class Task4_2 {

    // ===== MAYBE =====

    public static Maybe<String> findInCache(String key) {

        switch (key) {

            case "user:1":
                return Maybe.just("{'name':'Леся','age':28}");

            case "user:2":
                return Maybe.empty();

            case "user:error":
                return Maybe.error(
                        new RuntimeException("Redis недоступний")
                );

            default:
                return Maybe.empty();
        }
    }

    // ===== COMPLETABLE =====

    public static Completable validateInput() {

        return Completable.fromAction(() -> {
            System.out.println("[ПОШУК] Перевірка даних...");
            System.out.println("(+) Дані валідні");
        });
    }

    public static Completable saveToDatabase(boolean fail) {

        return Completable.fromAction(() -> {

            System.out.println("[DB] Збереження в БД...");

            if (fail) {
                throw new RuntimeException("Помилка БД");
            }

            System.out.println("(+) Збережено");
        });
    }

    public static Single<String> generateToken() {

        return Single.just(
                "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.demo"
        );
    }

    public static void main(String[] args) {

        // ===== MAYBE =====

        findInCache("user:1")
                .subscribe(
                        value -> System.out.println("[КЕШ (+)] " + value),
                        error -> System.out.println("[КЕШ (!)] " + error.getMessage()),
                        () -> System.out.println("Порожньо")
                );

        findInCache("user:2")
                .defaultIfEmpty("Завантажено з БД")
                .subscribe(value ->
                        System.out.println("[КЕШ (-)] " + value));

        findInCache("user:error")
                .subscribe(
                        value -> System.out.println(value),
                        error -> System.out.println("[КЕШ (!)] " + error.getMessage())
                );

        System.out.println("\n=== COMPLETABLE ===");

        validateInput()
                .andThen(saveToDatabase(false))
                .andThen(generateToken())
                .subscribe(
                        token -> {
                            System.out.println("[ТОКЕН] " + token);
                            System.out.println("(+) Реєстрацію завершено успішно!");
                        },
                        error -> System.out.println(error.getMessage())
                );
    }
}