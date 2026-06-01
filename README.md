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
| OpenJDK | 21.0.2 |
| GraalVM CE | 21.0.2 |
| JMH | 1.37 |

## Сборка и запуск

### Требования

- OpenJDK 21 (`java -version` должен выводить `21.x`)
- GraalVM CE 21 для прогона под Graal (`JAVA_HOME=/path/to/graalvm`)
- Kotlin 2.0.21 (`kotlinc -version`)

### Сборка проекта

```bash
./gradlew build
```

### Снятие IR- и байткод-дампов

```bash
./tools/dump_ir.sh
./tools/dump_bytecode.sh
```

Результаты сохраняются в `results/dumps/`.

### Запуск JMH-бенчмарков

```bash
# под C2 (OpenJDK 21)
./tools/run_benchmarks.sh c2

# под Graal
./tools/run_benchmarks.sh graal
```

Результаты в JSON сохраняются в `results/jmh/`, агрегированные таблицы — в `results/tables/`.

## Воспроизводимость

Все версии и флаги зафиксированы в [`BENCHMARK_ENV.md`](BENCHMARK_ENV.md). Для точного воспроизведения результатов используйте те же версии JDK, GraalVM, Kotlin и те же флаги JVM:

```
-Xmx2g -Xms2g -XX:+UseG1GC -XX:-TieredCompilation
```

JMH-параметры: `@Fork(5)`, `@Warmup(iterations = 5, time = 1s)`, `@Measurement(iterations = 5, time = 1s)`.

## Структура отчёта

Отчёт оформлен в `report.tex` по [шаблону кафедры системного программирования СПбГУ](https://github.com/spbu-se/practice-templates/blob/main/1st-course-report/1st-course-report-template.tex). Компилируется XeLaTeX:

```bash
xelatex report.tex
bibtex report
xelatex report.tex
xelatex report.tex
```

## Лицензия

MIT — см. [`LICENSE`](LICENSE).
