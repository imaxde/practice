# practice

Учебная практика: сравнение и анализ оптимизаций компилятора Kotlin 2.x на уровне IR-lowering и их взаимодействия с JIT-компиляторами JVM.

## Содержание

- [`src/main/kotlin/`](src/main/kotlin/) — четыре типовые идиоматические конструкции Kotlin (`data class`, `value class`, `sealed class`, `suspend fun`) и их наивные аналоги.
- [`src/jmh/kotlin/`](src/jmh/kotlin/) — JMH-бенчмарки на каждую конструкцию.
- [`tools/`](tools/) — скрипты снятия IR- и байткод-дампов и запуска JMH.
- [`results/`](results/) — таблицы и графики по результатам замеров.
- [`BENCHMARK_ENV.md`](BENCHMARK_ENV.md) — зафиксированное окружение для воспроизведения.
- [`report.tex`](report.tex) — отчёт по практике (LaTeX, шаблон кафедры системного программирования СПбГУ).

## Используемые версии

| Компонент | Версия |
|---|---|
| Kotlin | 2.0.21 |
| OpenJDK (Temurin) | 21.0.6 |
| GraalVM CE | 24.0.2 |
| JMH | 1.37 |

## Сборка и запуск

### Требования

- OpenJDK 21 или GraalVM CE 21+
- Kotlin 2.0.21 (поставляется через `gradle` wrapper — компилируется из исходников)
- Gradle 8.14.3 (через `./gradlew`)

### Сборка проекта

```bash
./gradlew build
```

### Снятие IR- и байткод-дампов

Перед запуском скриптов укажите путь к `kotlinc` и `JAVA_HOME` через переменные окружения:

```bash
export KOTLINC=/path/to/kotlinc
export JAVA_HOME=/path/to/jdk-21
./tools/dump_ir.sh
./tools/dump_bytecode.sh
```

Результаты сохраняются в `results/dumps/ir/` и `results/dumps/bytecode/`.

### Запуск JMH-бенчмарков

```bash
# под C2 (OpenJDK 21)
export JAVA_HOME=/path/to/jdk-21
./gradlew jmh

# под Graal
export JAVA_HOME=/path/to/graalvm
./gradlew jmh
```

Результаты в JSON сохраняются в `build/results/jmh/results.json`. После прогона скопируйте:

```bash
cp build/results/jmh/results.json results/jmh/c2.json   # для OpenJDK
cp build/results/jmh/results.json results/jmh/graal.json # для Graal
```

## Воспроизводимость

Все версии и флаги зафиксированы в [`BENCHMARK_ENV.md`](BENCHMARK_ENV.md). JMH-параметры: `@Fork(3) @Warmup(iterations=5,time=1s) @Measurement(iterations=5,time=1s)`. JVM-флаги: `-Xmx2g -Xms2g -XX:+UseG1GC`. Привязка к одному ядру: `taskset -c 0`.

## Структура отчёта

Отчёт оформлен в `report.tex` по [шаблону кафедры системного программирования СПбГУ](https://github.com/spbu-se/practice-templates/blob/main/1st-course-report/1st-course-report-template.tex). Компилируется XeLaTeX:

```bash
xelatex report.tex
xelatex report.tex
```

(Двукратная компиляция для разрешения перекрёстных ссылок; BibTeX не требуется — список литературы встроен в `thebibliography`.)

## Лицензия

MIT — см. [`LICENSE`](LICENSE).
