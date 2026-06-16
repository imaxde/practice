# BENCHMARK_ENV

Зафиксированное окружение для воспроизводимости замеров.

## Аппаратура

| Параметр | Значение |
|---|---|
| CPU | AMD Ryzen (Honor MagicBook) |
| Ядра | см. `nproc` |
| Governor | `performance` (рекомендуется) |
| Turbo Boost | отключён (рекомендуется) |
| Привязка JMH | `taskset -c 0` |

## Программное обеспечение

| Компонент | Версия | Команда проверки |
|---|---|---|
| OS | EndeavourOS, Linux 7.0 | `uname -a` |
| OpenJDK (Temurin) | 21.0.6 | `$JAVA_HOME/bin/java -version` |
| GraalVM CE | 24.0.2 | `$GRAALVM_HOME/bin/java -version` (vmVersion: 24.0.2+11-jvmci-b01) |
| Kotlin | 2.0.21 | `kotlinc -version` |
| Gradle | 8.14.3 | `./gradlew --version` |
| JMH | 1.37 | см. `build.gradle.kts` |

## Флаги JVM (фиксированы для всех прогонов)

```
-Xmx2g -Xms2g
-XX:+UseG1GC
-XX:-TieredCompilation
```

Tiered compilation отключён, чтобы код сразу попадал в C2/Graal без промежуточной C1-фазы.

## Параметры JMH

```kotlin
@Fork(3)
@Warmup(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
```

Зафиксировано в `build.gradle.kts` (`jmh { }` блок). Привязка JMH-процесса к одному ядру через `taskset -c 0`.

## Методика

1. Перед каждым прогоном — `sync && echo 3 > /proc/sys/vm/drop_caches` (если возможно).
2. Запуск под `taskset -c 0` для исключения миграции между ядрами.
3. Прогон 5 форков по 5 warmup + 5 measurement итераций по 1 секунде.
4. Агрегация: mean, median, std-dev, 99.9% доверительный интервал.
5. Сравнение C2 vs Graal: критерий Манна-Уитни, Cohen's d.

## Контрольные запуски

| Дата | Commit | OpenJDK | GraalVM | Примечание |
|---|---|---|---|---|
|  |  |  |  | первый прогон |
