# BENCHMARK_ENV

Зафиксированное окружение для воспроизводимости замеров.

## Аппаратура

| Параметр | Значение |
|---|---|
| CPU | 12th Gen Intel(R) Core(TM) i5-12450H |
| Ядра | 12 |
| Governor | `performance` (перед прогоном: `sudo cpupower frequency-set -g performance`) |
| Turbo Boost | оставлен включённым (отключение требует root и `MSR` записи) |
| Привязка JMH | `taskset -c 0` |

## Программное обеспечение

| Компонент | Версия | Команда проверки |
|---|---|---|
| OS | Arch Linux, kernel 7.0.11-arch1-1 | `uname -a` |
| OpenJDK (Temurin) | 21.0.6 | `$JAVA_HOME/bin/java -version` |
| GraalVM CE | 24.0.2 (JVMCI 24.0.2+11-jvmci-b01) | `$GRAALVM_HOME/bin/java -version` |
| Kotlin | 2.0.21 | `kotlinc -version` |
| Gradle | 8.14.3 | `./gradlew --version` |
| JMH | 1.37 | см. `build.gradle.kts` |

## Флаги JVM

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

Зафиксировано в `build.gradle.kts` (`jmh { }` блок).

## Методика

1. Перед каждым прогоном: `sudo cpupower frequency-set -g performance`.
2. Запуск под `taskset -c 0` для исключения миграции между ядрами.
3. Прогон 3 форка × 5 warmup + 5 measurement × 1 с.
4. Агрегация: mean, 99.9% доверительный интервал (JMH выдаёт автоматически).
5. Сравнение C2 vs Graal: доверительные интервалы (если не перекрываются — разница статистически значима).

## Контрольные запуски

| Дата | Commit | OpenJDK | GraalVM | Примечание |
|---|---|---|---|---|
| 16.06.2026 | 0e0d895 | 21.0.6 | 24.0.2 | size-scaling, финальный прогон |
